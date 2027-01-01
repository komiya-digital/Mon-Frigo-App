package com.example.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.AdminLogEntry
import com.example.data.model.DefaultMonetizationCatalog
import com.example.data.model.PaymentOrder
import com.example.data.model.PaymentSettings
import com.example.data.model.SubscriptionHistoryEvent
import com.example.data.model.SubscriptionPlan
import com.example.data.model.UserSubscription
import com.example.data.remote.SubscriptionRepository
import com.example.data.remote.userFriendlyFirestoreMessage
import com.example.notifications.SubscriptionNotificationHelper
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Locale

data class SubscriptionUiState(
    val isLoading: Boolean = true,
    val isBusy: Boolean = false,
    val plans: List<SubscriptionPlan> = DefaultMonetizationCatalog.plans,
    val settings: PaymentSettings = DefaultMonetizationCatalog.defaultSettings,
    val subscription: UserSubscription = UserSubscription(),
    val myOrders: List<PaymentOrder> = emptyList(),
    val myHistory: List<SubscriptionHistoryEvent> = emptyList(),
    val isAdmin: Boolean = false,
    val allOrders: List<PaymentOrder> = emptyList(),
    val allSubscriptions: List<UserSubscription> = emptyList(),
    val adminLogs: List<AdminLogEntry> = emptyList(),
    val snackbarMessage: String? = null
) {
    val isPremium: Boolean get() = subscription.isEffectivelyPremium()
    val canStartTrial: Boolean get() = !subscription.trialUsed && !isPremium
    val activeOrder: PaymentOrder? get() = myOrders.firstOrNull { it.status.isActiveFlow }
    val daysRemaining: Int get() = subscription.daysRemaining()
}

class SubscriptionViewModel(
    private val repository: SubscriptionRepository,
    private val appContext: Context,
    private val accountEmail: String?,
    private val isEmailVerified: Boolean,
    private val firebaseUser: com.google.firebase.auth.FirebaseUser? = null
) : ViewModel() {

    private val _busy = MutableStateFlow(false)
    private val _snackbar = MutableStateFlow<String?>(null)
    private val _emailVerifiedLive = MutableStateFlow(isEmailVerified)
    private val _allOrders = MutableStateFlow<List<PaymentOrder>>(emptyList())
    private val _allSubscriptions = MutableStateFlow<List<UserSubscription>>(emptyList())
    private val _adminLogs = MutableStateFlow<List<AdminLogEntry>>(emptyList())
    private var adminListenersStarted = false

    private fun <T> Flow<T>.safeStream(fallback: T): Flow<T> = this.catch { err ->
        if (err is CancellationException) throw err
        emit(fallback)
    }

    private val plansFlow = repository.observePlans().safeStream(DefaultMonetizationCatalog.plans)
    private val settingsFlow = repository.observePaymentSettings().safeStream(DefaultMonetizationCatalog.defaultSettings)
    private val mySubFlow = repository.observeMySubscription()
        .onEach { sub ->
            SubscriptionNotificationHelper.scheduleExpiryReminders(appContext, sub)
            if (sub.isExpiredByTime()) {
                viewModelScope.launch { repository.syncExpirationIfNeeded(sub) }
            }
        }
        .safeStream(UserSubscription())

    private val myOrdersFlow = repository.observeMyOrders()
        .onEach { orders ->
            SubscriptionNotificationHelper.notifyOrderStatusIfChanged(appContext, orders)
        }
        .safeStream(emptyList())

    private val myHistoryFlow = repository.observeMyHistory().safeStream(emptyList())

    private val userPart = combine(plansFlow, settingsFlow, mySubFlow, myOrdersFlow, myHistoryFlow) {
        plans, settings, sub, orders, history ->
        UserSubData(plans, settings, sub, orders, history)
    }

    private val adminPart = combine(_allOrders, _allSubscriptions, _adminLogs, _busy, _snackbar, _emailVerifiedLive) {
        values ->
        @Suppress("UNCHECKED_CAST")
        AdminSubData(
            allOrders = values[0] as List<PaymentOrder>,
            allSubs = values[1] as List<UserSubscription>,
            logs = values[2] as List<AdminLogEntry>,
            busy = values[3] as Boolean,
            snackbar = values[4] as String?,
            emailVerified = values[5] as Boolean
        )
    }

    val uiState: StateFlow<SubscriptionUiState> = combine(userPart, adminPart) { u, a ->
        val normalizedEmail = accountEmail?.trim()?.lowercase(Locale.ROOT).orEmpty()
        val emailMatchesAdmin = normalizedEmail.isNotBlank() && (
            normalizedEmail == PaymentSettings.DEFAULT_ADMIN_EMAIL ||
                u.settings.adminEmails.any { it.equals(normalizedEmail, ignoreCase = true) }
            )
        val adminAllowed = emailMatchesAdmin && (a.emailVerified || normalizedEmail == PaymentSettings.DEFAULT_ADMIN_EMAIL)

        if (adminAllowed && !adminListenersStarted) {
            startAdminListeners()
        }

        SubscriptionUiState(
            isLoading = false,
            isBusy = a.busy,
            plans = u.plans.sortedBy { it.sortOrder },
            settings = u.settings,
            subscription = u.sub,
            myOrders = u.orders,
            myHistory = u.history,
            isAdmin = adminAllowed,
            allOrders = a.allOrders,
            allSubscriptions = a.allSubs,
            adminLogs = a.logs,
            snackbarMessage = a.snackbar
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = SubscriptionUiState(
            isAdmin = accountEmail.equals(PaymentSettings.DEFAULT_ADMIN_EMAIL, ignoreCase = true)
        )
    )

    init {
        viewModelScope.launch {
            repository.ensureSubscriptionInitialized()
        }
        firebaseUser?.let { user ->
            viewModelScope.launch {
                runCatching {
                    val tokenTask = user.getIdToken(false)
                    tokenTask.addOnSuccessListener { res ->
                        val verifiedClaim = res.claims["email_verified"] as? Boolean
                        if (verifiedClaim == true || user.isEmailVerified) {
                            _emailVerifiedLive.value = true
                        }
                    }
                }
            }
        }
    }

    private fun startAdminListeners() {
        adminListenersStarted = true
        viewModelScope.launch {
            repository.seedDefaultsIfMissing()
        }
        viewModelScope.launch {
            repository.observeAllOrders().safeStream(emptyList()).collect { _allOrders.value = it }
        }
        viewModelScope.launch {
            repository.observeAllSubscriptions().safeStream(emptyList()).collect { _allSubscriptions.value = it }
        }
        viewModelScope.launch {
            repository.observeAdminLogs().safeStream(emptyList()).collect { _adminLogs.value = it }
        }
    }

    fun clearSnackbar() {
        _snackbar.value = null
    }

    fun prepareForSignOut() {
        repository.clearLocalCache()
        SubscriptionNotificationHelper.clearState(appContext)
    }

    private fun runAction(successMessage: String, block: suspend () -> Result<Unit>) {
        if (_busy.value) return
        viewModelScope.launch {
            _busy.value = true
            block()
                .onSuccess { _snackbar.value = successMessage }
                .onFailure { err -> _snackbar.value = userFriendlyFirestoreMessage(err) }
            _busy.value = false
        }
    }

    // --- User Actions ---

    fun startSevenDayTrial() {
        runAction("Essai découverte Premium activé pour 7 jours !") {
            repository.startSevenDayTrial(uiState.value.subscription)
        }
    }

    fun createOrder(plan: SubscriptionPlan) {
        if (_busy.value) return
        viewModelScope.launch {
            _busy.value = true
            repository.createPaymentOrder(plan, uiState.value.subscription)
                .onSuccess { order ->
                    _snackbar.value = "Commande ${order.orderRef} créée. En attente du lien de paiement."
                }
                .onFailure { err ->
                    _snackbar.value = userFriendlyFirestoreMessage(err)
                }
            _busy.value = false
        }
    }

    fun reportPayment(order: PaymentOrder, method: String, transactionRef: String) {
        runAction("Paiement déclaré ! Statut : en attente de vérification.") {
            repository.reportPayment(order, method, transactionRef)
        }
    }

    fun cancelOrder(order: PaymentOrder) {
        runAction("Commande ${order.orderRef} annulée.") {
            repository.cancelOrder(order)
        }
    }

    // --- Admin Actions ---

    fun assignPaymentLink(order: PaymentOrder, link: String, provider: String) {
        runAction("Lien de paiement $provider envoyé à ${order.userName}.") {
            repository.assignPaymentLink(order, link, provider)
        }
    }

    fun approveOrder(order: PaymentOrder, note: String) {
        runAction("Commande ${order.orderRef} validée et abonnement activé.") {
            repository.approveOrder(order, note)
        }
    }

    fun rejectOrder(order: PaymentOrder, reason: String) {
        runAction("Commande ${order.orderRef} refusée.") {
            repository.rejectOrder(order, reason)
        }
    }

    fun cancelOrderByAdmin(order: PaymentOrder, reason: String) {
        runAction("Commande ${order.orderRef} annulée.") {
            repository.cancelOrderByAdmin(order, reason)
        }
    }

    fun extendSubscription(sub: UserSubscription, days: Int, note: String) {
        runAction("Abonnement prolongé de +$days jours.") {
            repository.extendSubscription(sub, days, note)
        }
    }

    fun suspendSubscription(sub: UserSubscription, reason: String) {
        runAction("Abonnement suspendu.") {
            repository.suspendSubscription(sub, reason)
        }
    }

    fun grantComplimentaryPremium(sub: UserSubscription, days: Int, note: String) {
        runAction("Accès Premium offert ($days jours) attribué !") {
            repository.grantComplimentaryPremium(sub, days, note)
        }
    }

    fun savePlan(plan: SubscriptionPlan) {
        runAction("Formule ${plan.name} enregistrée.") {
            repository.savePlan(plan)
        }
    }

    fun savePaymentSettings(settings: PaymentSettings) {
        runAction("Paramètres de paiement mis à jour.") {
            repository.savePaymentSettings(settings)
        }
    }

    fun seedDefaults() {
        runAction("Formules et paramètres par défaut initialisés.") {
            repository.seedDefaultsIfMissing()
        }
    }

    private data class UserSubData(
        val plans: List<SubscriptionPlan>,
        val settings: PaymentSettings,
        val sub: UserSubscription,
        val orders: List<PaymentOrder>,
        val history: List<SubscriptionHistoryEvent>
    )

    private data class AdminSubData(
        val allOrders: List<PaymentOrder>,
        val allSubs: List<UserSubscription>,
        val logs: List<AdminLogEntry>,
        val busy: Boolean,
        val snackbar: String?,
        val emailVerified: Boolean
    )
}
