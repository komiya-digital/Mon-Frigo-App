package com.example.data.remote

import android.content.Context
import com.example.data.model.AdminLogEntry
import com.example.data.model.DefaultMonetizationCatalog
import com.example.data.model.MonetizationFormat
import com.example.data.model.OrderStatus
import com.example.data.model.PaymentOrder
import com.example.data.model.PaymentSettings
import com.example.data.model.PlanType
import com.example.data.model.SubscriptionEventType
import com.example.data.model.SubscriptionHistoryEvent
import com.example.data.model.SubscriptionPlan
import com.example.data.model.SubscriptionStatus
import com.example.data.model.UserSubscription
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class SubscriptionRepository(
    private val firestore: FirebaseFirestore,
    private val context: Context,
    private val userId: String,
    private val userEmail: String?,
    private val userName: String?
) {
    private val plansCol get() = firestore.collection(COL_PLANS)
    private val settingsDoc get() = firestore.collection(COL_SETTINGS).document(DOC_SETTINGS_GLOBAL)
    private val ordersCol get() = firestore.collection(COL_ORDERS)
    private val subsCol get() = firestore.collection(COL_SUBSCRIPTIONS)
    private val mySubDoc get() = subsCol.document(userId)
    private val myHistoryCol get() = mySubDoc.collection(SUB_HISTORY)
    private val logsCol get() = firestore.collection(COL_ADMIN_LOGS)

    private val cachePrefs by lazy {
        context.getSharedPreferences(CACHE_PREFS, Context.MODE_PRIVATE)
    }

    private fun cleanEmail(): String = userEmail?.trim()?.lowercase(Locale.ROOT).orEmpty()
    private fun cleanName(): String = userName?.trim()?.takeIf { it.isNotBlank() }?.take(80) ?: "Chef"

    // --- Read Streams ---

    fun observePlans(): Flow<List<SubscriptionPlan>> = callbackFlow {
        val reg = plansCol
            .orderBy("sortOrder", Query.Direction.ASCENDING)
            .addSnapshotListener { snap, error ->
                if (error != null) {
                    trySend(DefaultMonetizationCatalog.plans)
                    return@addSnapshotListener
                }
                val docs = snap?.documents.orEmpty().mapNotNull(::parsePlan)
                trySend(if (docs.isEmpty()) DefaultMonetizationCatalog.plans else docs)
            }
        awaitClose { reg.remove() }
    }

    fun observePaymentSettings(): Flow<PaymentSettings> = callbackFlow {
        val reg = settingsDoc.addSnapshotListener { snap, error ->
            if (error != null || snap == null || !snap.exists()) {
                trySend(DefaultMonetizationCatalog.defaultSettings)
                return@addSnapshotListener
            }
            trySend(parseSettings(snap))
        }
        awaitClose { reg.remove() }
    }

    fun observeMySubscription(): Flow<UserSubscription> = callbackFlow {
        val cached = readCachedSubscription()
        if (cached != null) trySend(cached)

        val reg = mySubDoc.addSnapshotListener { snap, error ->
            if (error != null) {
                trySend(readCachedSubscription() ?: defaultFreeSub())
                return@addSnapshotListener
            }
            val sub = if (snap != null && snap.exists()) parseSubscription(snap) else defaultFreeSub()
            cacheSubscription(sub)
            trySend(sub)
        }
        awaitClose { reg.remove() }
    }

    fun observeMyOrders(): Flow<List<PaymentOrder>> = callbackFlow {
        val reg = ordersCol
            .whereEqualTo("userId", userId)
            .addSnapshotListener { snap, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snap?.documents.orEmpty()
                    .mapNotNull(::parseOrder)
                    .sortedByDescending { it.createdAtMs }
                trySend(list)
            }
        awaitClose { reg.remove() }
    }

    fun observeMyHistory(): Flow<List<SubscriptionHistoryEvent>> = callbackFlow {
        val reg = myHistoryCol
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(40)
            .addSnapshotListener { snap, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                trySend(snap?.documents.orEmpty().mapNotNull(::parseHistoryEvent))
            }
        awaitClose { reg.remove() }
    }

    // --- Admin Read Streams (only attach for verified admin accounts) ---

    fun observeAllOrders(): Flow<List<PaymentOrder>> = callbackFlow {
        val reg = ordersCol
            .limit(200)
            .addSnapshotListener { snap, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snap?.documents.orEmpty()
                    .mapNotNull(::parseOrder)
                    .sortedByDescending { it.createdAtMs }
                trySend(list)
            }
        awaitClose { reg.remove() }
    }

    fun observeAllSubscriptions(): Flow<List<UserSubscription>> = callbackFlow {
        val reg = subsCol
            .limit(250)
            .addSnapshotListener { snap, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snap?.documents.orEmpty()
                    .map(::parseSubscription)
                    .sortedByDescending { it.updatedAtMs }
                trySend(list)
            }
        awaitClose { reg.remove() }
    }

    fun observeAdminLogs(): Flow<List<AdminLogEntry>> = callbackFlow {
        val reg = logsCol
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(120)
            .addSnapshotListener { snap, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                trySend(snap?.documents.orEmpty().mapNotNull(::parseAdminLog))
            }
        awaitClose { reg.remove() }
    }

    // --- User Actions ---

    suspend fun ensureSubscriptionInitialized(): Result<Unit> = runSafe {
        val snap = mySubDoc.get().await()
        if (!snap.exists()) {
            val payload = hashMapOf<String, Any>(
                "userId" to userId,
                "userEmail" to cleanEmail(),
                "userName" to cleanName(),
                "status" to SubscriptionStatus.INACTIVE.raw,
                "planId" to DefaultMonetizationCatalog.PLAN_FREE_ID,
                "planName" to "Gratuit",
                "isTrial" to false,
                "trialUsed" to false,
                "renewalCount" to 0L,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            mySubDoc.set(payload).await()
        }
    }

    suspend fun syncExpirationIfNeeded(sub: UserSubscription): Result<Boolean> = runSafe {
        if (!sub.isExpiredByTime()) return@runSafe false
        val batch = firestore.batch()
        batch.update(
            mySubDoc,
            mapOf(
                "status" to SubscriptionStatus.EXPIRED.raw,
                "updatedAt" to FieldValue.serverTimestamp()
            )
        )
        val evtId = newId("exp")
        batch.set(
            myHistoryCol.document(evtId),
            hashMapOf(
                "userId" to userId,
                "eventType" to SubscriptionEventType.EXPIRED.name,
                "planId" to sub.planId,
                "planName" to sub.planName,
                "durationDays" to 0L,
                "note" to "Fin automatique de la période : retour au compte gratuit.",
                "actorEmail" to cleanEmail(),
                "createdAt" to FieldValue.serverTimestamp()
            )
        )
        batch.commit().await()
        true
    }

    suspend fun startSevenDayTrial(existingSub: UserSubscription): Result<Unit> = runSafe {
        if (existingSub.trialUsed) {
            throw IllegalStateException("L'essai découverte de 7 jours a déjà été utilisé sur ce compte.")
        }
        val expiresMs = System.currentTimeMillis() + 7L * UserSubscription.MILLIS_PER_DAY - 60_000L
        val expiresTs = Timestamp(Date(expiresMs))
        val snap = mySubDoc.get().await()
        val batch = firestore.batch()

        if (!snap.exists()) {
            batch.set(
                mySubDoc,
                hashMapOf(
                    "userId" to userId,
                    "userEmail" to cleanEmail(),
                    "userName" to cleanName(),
                    "status" to SubscriptionStatus.ACTIVE.raw,
                    "planId" to DefaultMonetizationCatalog.PLAN_TRIAL_ID,
                    "planName" to "Essai découverte 7 jours",
                    "isTrial" to true,
                    "trialUsed" to true,
                    "startedAt" to FieldValue.serverTimestamp(),
                    "expiresAt" to expiresTs,
                    "renewalCount" to 0L,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
        } else {
            batch.update(
                mySubDoc,
                mapOf(
                    "userEmail" to cleanEmail(),
                    "userName" to cleanName(),
                    "status" to SubscriptionStatus.ACTIVE.raw,
                    "planId" to DefaultMonetizationCatalog.PLAN_TRIAL_ID,
                    "planName" to "Essai découverte 7 jours",
                    "isTrial" to true,
                    "trialUsed" to true,
                    "startedAt" to FieldValue.serverTimestamp(),
                    "expiresAt" to expiresTs,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
        }

        val evtId = newId("trial")
        batch.set(
            myHistoryCol.document(evtId),
            hashMapOf(
                "userId" to userId,
                "eventType" to SubscriptionEventType.TRIAL_STARTED.name,
                "planId" to DefaultMonetizationCatalog.PLAN_TRIAL_ID,
                "planName" to "Essai découverte 7 jours",
                "durationDays" to 7L,
                "note" to "Essai découverte activé manuellement par l'utilisateur.",
                "actorEmail" to cleanEmail(),
                "newExpiresAt" to expiresTs,
                "createdAt" to FieldValue.serverTimestamp()
            )
        )
        batch.commit().await()
    }

    suspend fun createPaymentOrder(plan: SubscriptionPlan, currentSub: UserSubscription): Result<PaymentOrder> = runSafe {
        require(plan.planType == PlanType.PAID && plan.active && plan.priceFcfa > 0) {
            "Cette formule n'est pas disponible à la commande."
        }
        val orderId = newId("ord")
        val dayStamp = SimpleDateFormat("yyyyMMdd", Locale.US).format(Date())
        val suffix = UUID.randomUUID().toString().replace("-", "").take(4).uppercase(Locale.US)
        val orderRef = "MF-$dayStamp-$suffix"

        val batch = firestore.batch()
        val payload = hashMapOf<String, Any>(
            "userId" to userId,
            "userEmail" to cleanEmail(),
            "userName" to cleanName(),
            "orderRef" to orderRef,
            "planId" to plan.id,
            "planName" to plan.name,
            "amountFcfa" to plan.priceFcfa.toLong(),
            "durationDays" to plan.durationDays.toLong(),
            "status" to OrderStatus.PENDING_LINK.raw,
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
        batch.set(ordersCol.document(orderId), payload)

        // Reflect pending state on subscription only when not currently active
        val subSnap = mySubDoc.get().await()
        if (!subSnap.exists()) {
            batch.set(
                mySubDoc,
                hashMapOf(
                    "userId" to userId,
                    "userEmail" to cleanEmail(),
                    "userName" to cleanName(),
                    "status" to SubscriptionStatus.INACTIVE.raw,
                    "planId" to DefaultMonetizationCatalog.PLAN_FREE_ID,
                    "planName" to "Gratuit",
                    "isTrial" to false,
                    "trialUsed" to false,
                    "renewalCount" to 0L,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
        } else if (currentSub.status in listOf(SubscriptionStatus.INACTIVE, SubscriptionStatus.EXPIRED, SubscriptionStatus.PENDING)) {
            batch.update(
                mySubDoc,
                mapOf(
                    "userEmail" to cleanEmail(),
                    "userName" to cleanName(),
                    "status" to SubscriptionStatus.PENDING.raw,
                    "lastOrderId" to orderId,
                    "lastOrderRef" to orderRef,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
        }

        batch.commit().await()

        PaymentOrder(
            id = orderId,
            userId = userId,
            userEmail = cleanEmail(),
            userName = cleanName(),
            orderRef = orderRef,
            planId = plan.id,
            planName = plan.name,
            amountFcfa = plan.priceFcfa,
            durationDays = plan.durationDays,
            status = OrderStatus.PENDING_LINK,
            createdAtMs = System.currentTimeMillis(),
            updatedAtMs = System.currentTimeMillis()
        )
    }

    suspend fun reportPayment(order: PaymentOrder, method: String, transactionRef: String): Result<Unit> = runSafe {
        val cleanRef = transactionRef.trim()
        require(cleanRef.length in 3..120) { "Saisissez une référence de transaction valide (min. 3 caractères)." }
        val cleanMethod = method.trim().ifBlank { "Wave" }.take(40)
        ordersCol.document(order.id).update(
            mapOf(
                "status" to OrderStatus.PAYMENT_REPORTED.raw,
                "reportedMethod" to cleanMethod,
                "transactionRef" to cleanRef,
                "reportedAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
        ).await()
    }

    suspend fun cancelOrder(order: PaymentOrder): Result<Unit> = runSafe {
        ordersCol.document(order.id).update(
            mapOf(
                "status" to OrderStatus.CANCELLED.raw,
                "updatedAt" to FieldValue.serverTimestamp()
            )
        ).await()
    }

    // --- Admin Actions ---

    suspend fun seedDefaultsIfMissing(): Result<Unit> = runSafe {
        val batch = firestore.batch()
        var anyWrite = false

        val settingsSnap = settingsDoc.get().await()
        if (!settingsSnap.exists()) {
            val s = DefaultMonetizationCatalog.defaultSettings
            batch.set(
                settingsDoc,
                hashMapOf(
                    "waveInstructions" to s.waveInstructions,
                    "orangeMoneyInstructions" to s.orangeMoneyInstructions,
                    "otherInstructions" to s.otherInstructions,
                    "supportContact" to s.supportContact,
                    "paymentNotice" to s.paymentNotice,
                    "trialDurationDays" to s.trialDurationDays.toLong(),
                    "adminEmails" to s.adminEmails.map { it.lowercase(Locale.ROOT) },
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
            anyWrite = true
        }

        val existingPlans = plansCol.get().await().documents.map { it.id }.toSet()
        DefaultMonetizationCatalog.plans.forEach { plan ->
            if (plan.id !in existingPlans) {
                batch.set(plansCol.document(plan.id), planToMap(plan))
                anyWrite = true
            }
        }

        if (anyWrite) {
            batch.commit().await()
        }
    }

    suspend fun assignPaymentLink(order: PaymentOrder, link: String, provider: String): Result<Unit> = runSafe {
        val trimmed = link.trim()
        require(MonetizationFormat.isValidHttpsPaymentLink(trimmed)) {
            "Le lien doit commencer obligatoirement par https:// et ne contenir aucun espace."
        }
        val cleanProvider = provider.trim().ifBlank { "Wave" }.take(40)
        val batch = firestore.batch()
        batch.update(
            ordersCol.document(order.id),
            mapOf(
                "status" to OrderStatus.AWAITING_PAYMENT.raw,
                "paymentLink" to trimmed,
                "paymentProvider" to cleanProvider,
                "linkAssignedAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
        )
        addAdminLog(
            batch = batch,
            action = "ASSIGN_PAYMENT_LINK",
            targetType = "ORDER",
            targetId = order.id,
            summary = "Lien $cleanProvider associé à la commande ${order.orderRef} (${order.userEmail})"
        )
        batch.commit().await()
    }

    suspend fun approveOrder(order: PaymentOrder, adminNote: String): Result<Unit> = runSafe {
        val subRef = subsCol.document(order.userId)
        val subSnap = subRef.get().await()
        val existingSub = if (subSnap.exists()) parseSubscription(subSnap) else null
        val nowMs = System.currentTimeMillis()
        val isRenewal = existingSub != null && existingSub.isEffectivelyPremium(nowMs)
        val newExpiresMs = MonetizationFormat.computeCumulativeExpiryMillis(
            currentExpiresAtMs = existingSub?.expiresAtMs,
            currentStatus = existingSub?.status ?: SubscriptionStatus.INACTIVE,
            durationDays = order.durationDays,
            nowMs = nowMs
        )
        val newExpiresTs = Timestamp(Date(newExpiresMs))
        val renewalCount = (existingSub?.renewalCount ?: 0) + if (isRenewal) 1 else 0
        val cleanNote = adminNote.trim().take(300)

        val batch = firestore.batch()

        val orderUpdates = mutableMapOf<String, Any>(
            "status" to OrderStatus.APPROVED.raw,
            "reviewedBy" to cleanEmail(),
            "reviewedAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
        if (cleanNote.isNotBlank()) orderUpdates["adminNote"] = cleanNote
        batch.update(ordersCol.document(order.id), orderUpdates)

        val subPayload = hashMapOf<String, Any>(
            "userId" to order.userId,
            "userEmail" to order.userEmail,
            "userName" to order.userName,
            "status" to SubscriptionStatus.ACTIVE.raw,
            "planId" to order.planId,
            "planName" to order.planName,
            "isTrial" to false,
            "trialUsed" to (existingSub?.trialUsed ?: false),
            "startedAt" to if (isRenewal && existingSub?.startedAtMs != null) {
                Timestamp(Date(existingSub.startedAtMs))
            } else {
                FieldValue.serverTimestamp()
            },
            "expiresAt" to newExpiresTs,
            "lastOrderId" to order.id,
            "lastOrderRef" to order.orderRef,
            "renewalCount" to renewalCount.toLong(),
            "updatedBy" to cleanEmail(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
        if (!subSnap.exists()) {
            subPayload["createdAt"] = FieldValue.serverTimestamp()
            batch.set(subRef, subPayload)
        } else {
            subPayload["createdAt"] = subSnap.getTimestamp("createdAt") ?: Timestamp.now()
            batch.set(subRef, subPayload)
        }

        val eventType = if (isRenewal) SubscriptionEventType.RENEWED else SubscriptionEventType.ACTIVATED
        batch.set(
            subRef.collection(SUB_HISTORY).document(newId("evt")),
            hashMapOf(
                "userId" to order.userId,
                "eventType" to eventType.name,
                "planId" to order.planId,
                "planName" to order.planName,
                "durationDays" to order.durationDays.toLong(),
                "orderId" to order.id,
                "orderRef" to order.orderRef,
                "note" to cleanNote.ifBlank {
                    "Validé après vérification réelle (${order.reportedMethod ?: "Mobile Money"} · ${order.transactionRef ?: "—"})"
                },
                "actorEmail" to cleanEmail(),
                "newExpiresAt" to newExpiresTs,
                "createdAt" to FieldValue.serverTimestamp()
            )
        )

        addAdminLog(
            batch = batch,
            action = if (isRenewal) "APPROVE_RENEWAL" else "APPROVE_ORDER",
            targetType = "ORDER",
            targetId = order.id,
            summary = "Validation ${order.orderRef} (${MonetizationFormat.formatFcfa(order.amountFcfa)}) → ${order.planName} jusqu'au ${MonetizationFormat.formatDate(newExpiresMs)}"
        )
        batch.commit().await()
    }

    suspend fun rejectOrder(order: PaymentOrder, reason: String): Result<Unit> = runSafe {
        val cleanReason = reason.trim().take(300)
        require(cleanReason.length >= 3) { "Indiquez un motif de refus clair (min. 3 caractères)." }

        val batch = firestore.batch()
        batch.update(
            ordersCol.document(order.id),
            mapOf(
                "status" to OrderStatus.REJECTED.raw,
                "rejectionReason" to cleanReason,
                "reviewedBy" to cleanEmail(),
                "reviewedAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
        )
        batch.set(
            subsCol.document(order.userId).collection(SUB_HISTORY).document(newId("rej")),
            hashMapOf(
                "userId" to order.userId,
                "eventType" to SubscriptionEventType.ORDER_REJECTED.name,
                "planId" to order.planId,
                "planName" to order.planName,
                "durationDays" to 0L,
                "orderId" to order.id,
                "orderRef" to order.orderRef,
                "note" to cleanReason,
                "actorEmail" to cleanEmail(),
                "createdAt" to FieldValue.serverTimestamp()
            )
        )
        addAdminLog(
            batch = batch,
            action = "REJECT_ORDER",
            targetType = "ORDER",
            targetId = order.id,
            summary = "Refus ${order.orderRef} (${order.userEmail}) : $cleanReason"
        )
        batch.commit().await()
    }

    suspend fun cancelOrderByAdmin(order: PaymentOrder, reason: String): Result<Unit> = runSafe {
        val cleanReason = reason.trim().take(300)
        val batch = firestore.batch()
        val updates = mutableMapOf<String, Any>(
            "status" to OrderStatus.CANCELLED.raw,
            "reviewedBy" to cleanEmail(),
            "reviewedAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
        if (cleanReason.isNotBlank()) updates["adminNote"] = cleanReason
        batch.update(ordersCol.document(order.id), updates)
        addAdminLog(
            batch = batch,
            action = "CANCEL_ORDER",
            targetType = "ORDER",
            targetId = order.id,
            summary = "Annulation admin de ${order.orderRef}${if (cleanReason.isNotBlank()) " : $cleanReason" else ""}"
        )
        batch.commit().await()
    }

    suspend fun extendSubscription(sub: UserSubscription, extraDays: Int, note: String): Result<Unit> = runSafe {
        require(extraDays in 1..3650) { "Durée invalide." }
        val newExpiresMs = MonetizationFormat.computeCumulativeExpiryMillis(
            currentExpiresAtMs = sub.expiresAtMs,
            currentStatus = sub.status,
            durationDays = extraDays
        )
        val newExpiresTs = Timestamp(Date(newExpiresMs))
        val subRef = subsCol.document(sub.userId)
        val batch = firestore.batch()
        batch.update(
            subRef,
            mapOf(
                "status" to SubscriptionStatus.ACTIVE.raw,
                "expiresAt" to newExpiresTs,
                "renewalCount" to (sub.renewalCount + 1).toLong(),
                "updatedBy" to cleanEmail(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
        )
        batch.set(
            subRef.collection(SUB_HISTORY).document(newId("ext")),
            hashMapOf(
                "userId" to sub.userId,
                "eventType" to SubscriptionEventType.RENEWED.name,
                "planId" to sub.planId,
                "planName" to sub.planName,
                "durationDays" to extraDays.toLong(),
                "note" to note.trim().ifBlank { "Prolongation manuelle de $extraDays jours." }.take(300),
                "actorEmail" to cleanEmail(),
                "newExpiresAt" to newExpiresTs,
                "createdAt" to FieldValue.serverTimestamp()
            )
        )
        addAdminLog(
            batch = batch,
            action = "EXTEND_SUBSCRIPTION",
            targetType = "SUBSCRIPTION",
            targetId = sub.userId,
            summary = "Prolongation de +$extraDays jours pour ${sub.userEmail.ifBlank { sub.userId }}"
        )
        batch.commit().await()
    }

    suspend fun suspendSubscription(sub: UserSubscription, reason: String): Result<Unit> = runSafe {
        val cleanReason = reason.trim().ifBlank { "Suspendu par l'administrateur." }.take(300)
        val subRef = subsCol.document(sub.userId)
        val batch = firestore.batch()
        batch.update(
            subRef,
            mapOf(
                "status" to SubscriptionStatus.SUSPENDED.raw,
                "suspendedAt" to FieldValue.serverTimestamp(),
                "suspensionReason" to cleanReason,
                "updatedBy" to cleanEmail(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
        )
        batch.set(
            subRef.collection(SUB_HISTORY).document(newId("sus")),
            hashMapOf(
                "userId" to sub.userId,
                "eventType" to SubscriptionEventType.SUSPENDED.name,
                "planId" to sub.planId,
                "planName" to sub.planName,
                "durationDays" to 0L,
                "note" to cleanReason,
                "actorEmail" to cleanEmail(),
                "createdAt" to FieldValue.serverTimestamp()
            )
        )
        addAdminLog(
            batch = batch,
            action = "SUSPEND_SUBSCRIPTION",
            targetType = "SUBSCRIPTION",
            targetId = sub.userId,
            summary = "Suspension de ${sub.userEmail.ifBlank { sub.userId }} : $cleanReason"
        )
        batch.commit().await()
    }

    suspend fun grantComplimentaryPremium(sub: UserSubscription, durationDays: Int, note: String): Result<Unit> = runSafe {
        require(durationDays in 1..3650) { "Durée invalide." }
        val newExpiresMs = MonetizationFormat.computeCumulativeExpiryMillis(
            currentExpiresAtMs = sub.expiresAtMs,
            currentStatus = sub.status,
            durationDays = durationDays
        )
        val newExpiresTs = Timestamp(Date(newExpiresMs))
        val subRef = subsCol.document(sub.userId)
        val cleanNote = note.trim().ifBlank { "Accès Premium offert par l'administration." }.take(300)
        val batch = firestore.batch()
        val snap = subRef.get().await()
        val payload = hashMapOf<String, Any>(
            "userId" to sub.userId,
            "userEmail" to sub.userEmail,
            "userName" to sub.userName.ifBlank { "Membre" },
            "status" to SubscriptionStatus.ACTIVE.raw,
            "planId" to "gift_${durationDays}d",
            "planName" to "Premium offert ($durationDays j)",
            "isTrial" to false,
            "trialUsed" to sub.trialUsed,
            "startedAt" to FieldValue.serverTimestamp(),
            "expiresAt" to newExpiresTs,
            "renewalCount" to sub.renewalCount.toLong(),
            "updatedBy" to cleanEmail(),
            "createdAt" to (snap.getTimestamp("createdAt") ?: Timestamp.now()),
            "updatedAt" to FieldValue.serverTimestamp()
        )
        batch.set(subRef, payload)
        batch.set(
            subRef.collection(SUB_HISTORY).document(newId("gift")),
            hashMapOf(
                "userId" to sub.userId,
                "eventType" to SubscriptionEventType.GRANTED.name,
                "planId" to "gift_${durationDays}d",
                "planName" to "Premium offert ($durationDays j)",
                "durationDays" to durationDays.toLong(),
                "note" to cleanNote,
                "actorEmail" to cleanEmail(),
                "newExpiresAt" to newExpiresTs,
                "createdAt" to FieldValue.serverTimestamp()
            )
        )
        addAdminLog(
            batch = batch,
            action = "GRANT_FREE_PREMIUM",
            targetType = "SUBSCRIPTION",
            targetId = sub.userId,
            summary = "Premium offert ($durationDays j) à ${sub.userEmail.ifBlank { sub.userId }}"
        )
        batch.commit().await()
    }

    suspend fun savePlan(plan: SubscriptionPlan): Result<Unit> = runSafe {
        val batch = firestore.batch()
        batch.set(plansCol.document(plan.id), planToMap(plan))
        addAdminLog(
            batch = batch,
            action = "UPDATE_PLAN",
            targetType = "PLAN",
            targetId = plan.id,
            summary = "Formule ${plan.name} mise à jour : ${MonetizationFormat.formatFcfa(plan.priceFcfa)} / ${plan.durationDays} j (${if (plan.active) "active" else "inactive"})"
        )
        batch.commit().await()
    }

    suspend fun savePaymentSettings(settings: PaymentSettings): Result<Unit> = runSafe {
        val normalizedEmails = settings.adminEmails
            .map { it.trim().lowercase(Locale.ROOT) }
            .filter { it.contains("@") && it.length in 5..254 }
            .distinct()
            .ifEmpty { listOf(PaymentSettings.DEFAULT_ADMIN_EMAIL) }
            .take(10)

        val batch = firestore.batch()
        batch.set(
            settingsDoc,
            hashMapOf(
                "waveInstructions" to settings.waveInstructions.trim().take(600),
                "orangeMoneyInstructions" to settings.orangeMoneyInstructions.trim().take(600),
                "otherInstructions" to settings.otherInstructions.trim().take(600),
                "supportContact" to settings.supportContact.trim().take(120),
                "paymentNotice" to settings.paymentNotice.trim().take(400),
                "trialDurationDays" to settings.trialDurationDays.coerceIn(1, 30).toLong(),
                "adminEmails" to normalizedEmails,
                "updatedAt" to FieldValue.serverTimestamp()
            )
        )
        addAdminLog(
            batch = batch,
            action = "UPDATE_PAYMENT_SETTINGS",
            targetType = "SETTINGS",
            targetId = DOC_SETTINGS_GLOBAL,
            summary = "Paramètres de paiement et administrateurs (${normalizedEmails.joinToString(", ")}) mis à jour"
        )
        batch.commit().await()
    }

    // --- Cache ---

    fun clearLocalCache() {
        cachePrefs.edit().clear().apply()
    }

    private fun cacheSubscription(sub: UserSubscription) {
        cachePrefs.edit()
            .putString("status", sub.status.raw)
            .putString("planId", sub.planId)
            .putString("planName", sub.planName)
            .putBoolean("isTrial", sub.isTrial)
            .putBoolean("trialUsed", sub.trialUsed)
            .putLong("expiresAtMs", sub.expiresAtMs ?: 0L)
            .apply()
    }

    private fun readCachedSubscription(): UserSubscription? {
        val statusRaw = cachePrefs.getString("status", null) ?: return null
        val exp = cachePrefs.getLong("expiresAtMs", 0L).takeIf { it > 0L }
        return UserSubscription(
            userId = userId,
            userEmail = cleanEmail(),
            userName = cleanName(),
            status = SubscriptionStatus.fromRaw(statusRaw),
            planId = cachePrefs.getString("planId", DefaultMonetizationCatalog.PLAN_FREE_ID).orEmpty(),
            planName = cachePrefs.getString("planName", "Gratuit").orEmpty(),
            isTrial = cachePrefs.getBoolean("isTrial", false),
            trialUsed = cachePrefs.getBoolean("trialUsed", false),
            expiresAtMs = exp
        )
    }

    private fun defaultFreeSub() = UserSubscription(
        userId = userId,
        userEmail = cleanEmail(),
        userName = cleanName(),
        status = SubscriptionStatus.INACTIVE,
        planId = DefaultMonetizationCatalog.PLAN_FREE_ID,
        planName = "Gratuit"
    )

    // --- Mapping Helpers ---

    private fun planToMap(plan: SubscriptionPlan): HashMap<String, Any> {
        val map = hashMapOf<String, Any>(
            "code" to plan.code,
            "name" to plan.name.trim().take(60),
            "description" to plan.description.trim().take(240),
            "priceFcfa" to plan.priceFcfa.coerceIn(0, 1_000_000).toLong(),
            "durationDays" to plan.durationDays.coerceIn(0, 3650).toLong(),
            "planType" to plan.planType.name,
            "active" to plan.active,
            "sortOrder" to plan.sortOrder.coerceIn(0, 100).toLong(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
        plan.badge?.trim()?.takeIf { it.isNotBlank() }?.let { map["badge"] = it.take(40) }
        return map
    }

    private fun addAdminLog(
        batch: com.google.firebase.firestore.WriteBatch,
        action: String,
        targetType: String,
        targetId: String,
        summary: String
    ) {
        batch.set(
            logsCol.document(newId("log")),
            hashMapOf(
                "actorUid" to userId,
                "actorEmail" to cleanEmail().ifBlank { PaymentSettings.DEFAULT_ADMIN_EMAIL },
                "action" to action.take(80),
                "targetType" to targetType,
                "targetId" to targetId.take(128),
                "summary" to summary.take(400),
                "createdAt" to FieldValue.serverTimestamp()
            )
        )
    }

    private fun parsePlan(doc: DocumentSnapshot): SubscriptionPlan? {
        val name = doc.getString("name") ?: return null
        val code = doc.getString("code") ?: doc.id
        return SubscriptionPlan(
            id = doc.id,
            code = code,
            name = name,
            description = doc.getString("description").orEmpty(),
            priceFcfa = (doc.getLong("priceFcfa") ?: 0L).toInt(),
            durationDays = (doc.getLong("durationDays") ?: 0L).toInt(),
            planType = safeEnum(doc.getString("planType").orEmpty(), PlanType.PAID),
            active = doc.getBoolean("active") ?: true,
            badge = doc.getString("badge"),
            sortOrder = (doc.getLong("sortOrder") ?: 0L).toInt()
        )
    }

    private fun parseSettings(doc: DocumentSnapshot): PaymentSettings {
        val d = DefaultMonetizationCatalog.defaultSettings
        val rawAdmins = (doc.get("adminEmails") as? List<*>)
            ?.mapNotNull { it as? String }
            ?.map { it.lowercase(Locale.ROOT) }
            ?.filter { it.isNotBlank() }
            .orEmpty()
        return PaymentSettings(
            waveInstructions = doc.getString("waveInstructions") ?: d.waveInstructions,
            orangeMoneyInstructions = doc.getString("orangeMoneyInstructions") ?: d.orangeMoneyInstructions,
            otherInstructions = doc.getString("otherInstructions") ?: d.otherInstructions,
            supportContact = doc.getString("supportContact") ?: d.supportContact,
            paymentNotice = doc.getString("paymentNotice") ?: d.paymentNotice,
            trialDurationDays = (doc.getLong("trialDurationDays") ?: 7L).toInt().coerceIn(1, 30),
            adminEmails = rawAdmins.ifEmpty { d.adminEmails }
        )
    }

    private fun parseOrder(doc: DocumentSnapshot): PaymentOrder? {
        val ownerId = doc.getString("userId") ?: return null
        return PaymentOrder(
            id = doc.id,
            userId = ownerId,
            userEmail = doc.getString("userEmail").orEmpty(),
            userName = doc.getString("userName") ?: "Membre",
            orderRef = doc.getString("orderRef") ?: doc.id,
            planId = doc.getString("planId") ?: DefaultMonetizationCatalog.PLAN_MONTHLY_ID,
            planName = doc.getString("planName") ?: "Mensuel",
            amountFcfa = (doc.getLong("amountFcfa") ?: 0L).toInt(),
            durationDays = (doc.getLong("durationDays") ?: 0L).toInt(),
            status = OrderStatus.fromRaw(doc.getString("status")),
            paymentLink = doc.getString("paymentLink"),
            paymentProvider = doc.getString("paymentProvider"),
            reportedMethod = doc.getString("reportedMethod"),
            transactionRef = doc.getString("transactionRef"),
            rejectionReason = doc.getString("rejectionReason"),
            adminNote = doc.getString("adminNote"),
            reviewedBy = doc.getString("reviewedBy"),
            linkAssignedAtMs = doc.getTimestamp("linkAssignedAt")?.toDate()?.time,
            reportedAtMs = doc.getTimestamp("reportedAt")?.toDate()?.time,
            reviewedAtMs = doc.getTimestamp("reviewedAt")?.toDate()?.time,
            createdAtMs = doc.getTimestamp("createdAt")?.toDate()?.time ?: 0L,
            updatedAtMs = doc.getTimestamp("updatedAt")?.toDate()?.time ?: 0L
        )
    }

    private fun parseSubscription(doc: DocumentSnapshot): UserSubscription = UserSubscription(
        userId = doc.getString("userId") ?: doc.id,
        userEmail = doc.getString("userEmail").orEmpty(),
        userName = doc.getString("userName").orEmpty(),
        status = SubscriptionStatus.fromRaw(doc.getString("status")),
        planId = doc.getString("planId") ?: DefaultMonetizationCatalog.PLAN_FREE_ID,
        planName = doc.getString("planName") ?: "Gratuit",
        isTrial = doc.getBoolean("isTrial") ?: false,
        trialUsed = doc.getBoolean("trialUsed") ?: false,
        startedAtMs = doc.getTimestamp("startedAt")?.toDate()?.time,
        expiresAtMs = doc.getTimestamp("expiresAt")?.toDate()?.time,
        suspendedAtMs = doc.getTimestamp("suspendedAt")?.toDate()?.time,
        suspensionReason = doc.getString("suspensionReason"),
        lastOrderId = doc.getString("lastOrderId"),
        lastOrderRef = doc.getString("lastOrderRef"),
        renewalCount = (doc.getLong("renewalCount") ?: 0L).toInt(),
        updatedBy = doc.getString("updatedBy"),
        createdAtMs = doc.getTimestamp("createdAt")?.toDate()?.time ?: 0L,
        updatedAtMs = doc.getTimestamp("updatedAt")?.toDate()?.time ?: 0L
    )

    private fun parseHistoryEvent(doc: DocumentSnapshot): SubscriptionHistoryEvent? {
        val uid = doc.getString("userId") ?: return null
        return SubscriptionHistoryEvent(
            id = doc.id,
            userId = uid,
            eventType = SubscriptionEventType.fromRaw(doc.getString("eventType")),
            planId = doc.getString("planId") ?: "",
            planName = doc.getString("planName") ?: "",
            durationDays = (doc.getLong("durationDays") ?: 0L).toInt(),
            orderId = doc.getString("orderId"),
            orderRef = doc.getString("orderRef"),
            note = doc.getString("note"),
            actorEmail = doc.getString("actorEmail").orEmpty(),
            newExpiresAtMs = doc.getTimestamp("newExpiresAt")?.toDate()?.time,
            createdAtMs = doc.getTimestamp("createdAt")?.toDate()?.time ?: 0L
        )
    }

    private fun parseAdminLog(doc: DocumentSnapshot): AdminLogEntry? {
        val action = doc.getString("action") ?: return null
        return AdminLogEntry(
            id = doc.id,
            actorUid = doc.getString("actorUid").orEmpty(),
            actorEmail = doc.getString("actorEmail").orEmpty(),
            action = action,
            targetType = doc.getString("targetType").orEmpty(),
            targetId = doc.getString("targetId").orEmpty(),
            summary = doc.getString("summary").orEmpty(),
            createdAtMs = doc.getTimestamp("createdAt")?.toDate()?.time ?: 0L
        )
    }

    private fun newId(prefix: String): String =
        "${prefix}_${UUID.randomUUID().toString().replace("-", "").take(16)}"

    private suspend fun <T> runSafe(block: suspend () -> T): Result<T> = try {
        Result.success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Throwable) {
        Result.failure(e)
    }

    companion object {
        const val COL_PLANS = "subscription_plans"
        const val COL_SETTINGS = "payment_settings"
        const val DOC_SETTINGS_GLOBAL = "global"
        const val COL_ORDERS = "payment_orders"
        const val COL_SUBSCRIPTIONS = "subscriptions"
        const val SUB_HISTORY = "history"
        const val COL_ADMIN_LOGS = "admin_logs"
        private const val CACHE_PREFS = "mon_frigo_sub_cache"
    }
}
