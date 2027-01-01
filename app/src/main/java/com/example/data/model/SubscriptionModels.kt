package com.example.data.model

import androidx.annotation.Keep
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class PlanType(val label: String) {
    FREE("Gratuit"),
    TRIAL("Essai"),
    PAID("Payant")
}

enum class OrderStatus(val raw: String, val label: String) {
    PENDING_LINK("pending_link", "En attente du lien"),
    AWAITING_PAYMENT("awaiting_payment", "Lien prêt à payer"),
    PAYMENT_REPORTED("payment_reported", "Paiement en attente de vérification"),
    APPROVED("approved", "Validée"),
    REJECTED("rejected", "Refusée"),
    CANCELLED("cancelled", "Annulée");

    val isTerminal: Boolean get() = this == APPROVED || this == REJECTED || this == CANCELLED
    val isActiveFlow: Boolean get() = !isTerminal

    companion object {
        fun fromRaw(raw: String?): OrderStatus =
            entries.firstOrNull { it.raw == raw } ?: PENDING_LINK
    }
}

enum class SubscriptionStatus(val raw: String, val label: String) {
    INACTIVE("inactive", "Gratuit"),
    PENDING("pending", "Commande en cours"),
    ACTIVE("active", "Premium actif"),
    EXPIRED("expired", "Expiré (retour Gratuit)"),
    SUSPENDED("suspended", "Suspendu"),
    CANCELLED("cancelled", "Annulé");

    companion object {
        fun fromRaw(raw: String?): SubscriptionStatus =
            entries.firstOrNull { it.raw == raw } ?: INACTIVE
    }
}

enum class SubscriptionEventType(val label: String) {
    TRIAL_STARTED("Essai 7 jours activé"),
    ACTIVATED("Abonnement activé"),
    RENEWED("Renouvellement validé"),
    EXPIRED("Abonnement expiré"),
    SUSPENDED("Abonnement suspendu"),
    REACTIVATED("Abonnement réactivé"),
    CANCELLED("Abonnement annulé"),
    GRANTED("Accès Premium offert"),
    ORDER_REJECTED("Paiement refusé");

    companion object {
        fun fromRaw(raw: String?): SubscriptionEventType =
            entries.firstOrNull { it.name == raw } ?: ACTIVATED
    }
}

@Keep
data class SubscriptionPlan(
    val id: String,
    val code: String,
    val name: String,
    val description: String,
    val priceFcfa: Int,
    val durationDays: Int,
    val planType: PlanType,
    val active: Boolean = true,
    val badge: String? = null,
    val sortOrder: Int = 0
)

@Keep
data class PaymentSettings(
    val waveInstructions: String = "Ouvrez le lien Wave reçu, validez le montant exact puis copiez l'ID de transaction.",
    val orangeMoneyInstructions: String = "Ouvrez le lien Orange Money reçu, confirmez le transfert puis saisissez la référence reçue par SMS.",
    val otherInstructions: String = "Suivez les instructions fournies sur votre lien de paiement et conservez la preuve de transfert.",
    val supportContact: String = "ivoircenter@gmail.com",
    val paymentNotice: String = "Votre accès Premium est activé uniquement après vérification réelle de l'encaissement par l'administrateur.",
    val trialDurationDays: Int = 7,
    val adminEmails: List<String> = listOf(DEFAULT_ADMIN_EMAIL)
) {
    companion object {
        const val DEFAULT_ADMIN_EMAIL = "ivoircenter@gmail.com"
    }
}

@Keep
data class PaymentOrder(
    val id: String,
    val userId: String,
    val userEmail: String,
    val userName: String,
    val orderRef: String,
    val planId: String,
    val planName: String,
    val amountFcfa: Int,
    val durationDays: Int,
    val status: OrderStatus,
    val paymentLink: String? = null,
    val paymentProvider: String? = null,
    val reportedMethod: String? = null,
    val transactionRef: String? = null,
    val rejectionReason: String? = null,
    val adminNote: String? = null,
    val reviewedBy: String? = null,
    val linkAssignedAtMs: Long? = null,
    val reportedAtMs: Long? = null,
    val reviewedAtMs: Long? = null,
    val createdAtMs: Long = 0L,
    val updatedAtMs: Long = 0L
)

@Keep
data class UserSubscription(
    val userId: String = "",
    val userEmail: String = "",
    val userName: String = "",
    val status: SubscriptionStatus = SubscriptionStatus.INACTIVE,
    val planId: String = DefaultMonetizationCatalog.PLAN_FREE_ID,
    val planName: String = "Gratuit",
    val isTrial: Boolean = false,
    val trialUsed: Boolean = false,
    val startedAtMs: Long? = null,
    val expiresAtMs: Long? = null,
    val suspendedAtMs: Long? = null,
    val suspensionReason: String? = null,
    val lastOrderId: String? = null,
    val lastOrderRef: String? = null,
    val renewalCount: Int = 0,
    val updatedBy: String? = null,
    val createdAtMs: Long = 0L,
    val updatedAtMs: Long = 0L
) {
    fun isExpiredByTime(nowMs: Long = System.currentTimeMillis()): Boolean {
        val exp = expiresAtMs ?: return false
        return status == SubscriptionStatus.ACTIVE && exp <= nowMs
    }

    fun isEffectivelyPremium(nowMs: Long = System.currentTimeMillis()): Boolean {
        if (status != SubscriptionStatus.ACTIVE) return false
        val exp = expiresAtMs ?: return false
        return exp > nowMs
    }

    fun effectiveDisplayStatus(nowMs: Long = System.currentTimeMillis()): SubscriptionStatus {
        return if (isExpiredByTime(nowMs)) SubscriptionStatus.EXPIRED else status
    }

    fun daysRemaining(nowMs: Long = System.currentTimeMillis()): Int {
        val exp = expiresAtMs ?: return 0
        val diff = exp - nowMs
        if (diff <= 0L) return 0
        return ((diff + MILLIS_PER_DAY - 1) / MILLIS_PER_DAY).toInt()
    }

    companion object {
        const val MILLIS_PER_DAY = 86_400_000L
    }
}

@Keep
data class SubscriptionHistoryEvent(
    val id: String,
    val userId: String,
    val eventType: SubscriptionEventType,
    val planId: String,
    val planName: String,
    val durationDays: Int,
    val orderId: String? = null,
    val orderRef: String? = null,
    val note: String? = null,
    val actorEmail: String = "",
    val newExpiresAtMs: Long? = null,
    val createdAtMs: Long = 0L
)

@Keep
data class AdminLogEntry(
    val id: String,
    val actorUid: String,
    val actorEmail: String,
    val action: String,
    val targetType: String,
    val targetId: String,
    val summary: String,
    val createdAtMs: Long = 0L
)

object DefaultMonetizationCatalog {
    const val PLAN_FREE_ID = "free"
    const val PLAN_TRIAL_ID = "trial_7d"
    const val PLAN_WEEKLY_ID = "weekly"
    const val PLAN_MONTHLY_ID = "monthly"
    const val PLAN_QUARTERLY_ID = "quarterly"
    const val PLAN_ANNUAL_ID = "annual"

    val plans: List<SubscriptionPlan> = listOf(
        SubscriptionPlan(
            id = PLAN_FREE_ID,
            code = PLAN_FREE_ID,
            name = "Gratuit",
            description = "Stock alimentaire illimité, alertes péremption, courses et recettes de base.",
            priceFcfa = 0,
            durationDays = 0,
            planType = PlanType.FREE,
            active = true,
            badge = "Permanent",
            sortOrder = 0
        ),
        SubscriptionPlan(
            id = PLAN_TRIAL_ID,
            code = PLAN_TRIAL_ID,
            name = "Essai découverte",
            description = "Testez le planning hebdo automatique et les macros détaillées pendant 7 jours.",
            priceFcfa = 0,
            durationDays = 7,
            planType = PlanType.TRIAL,
            active = true,
            badge = "1x / compte",
            sortOrder = 1
        ),
        SubscriptionPlan(
            id = PLAN_WEEKLY_ID,
            code = PLAN_WEEKLY_ID,
            name = "Hebdomadaire",
            description = "Idéal pour les petits budgets : 7 jours de Premium complet.",
            priceFcfa = 500,
            durationDays = 7,
            planType = PlanType.PAID,
            active = true,
            badge = null,
            sortOrder = 2
        ),
        SubscriptionPlan(
            id = PLAN_MONTHLY_ID,
            code = PLAN_MONTHLY_ID,
            name = "Mensuel",
            description = "Parfait pour une routine nutrition régulière toute l'année.",
            priceFcfa = 1500,
            durationDays = 30,
            planType = PlanType.PAID,
            active = true,
            badge = "Populaire",
            sortOrder = 3
        ),
        SubscriptionPlan(
            id = PLAN_QUARTERLY_ID,
            code = PLAN_QUARTERLY_ID,
            name = "Trimestriel",
            description = "3 mois de suivi nutritionnel et plannings anti-gaspi variés.",
            priceFcfa = 4000,
            durationDays = 90,
            planType = PlanType.PAID,
            active = true,
            badge = "-11%",
            sortOrder = 4
        ),
        SubscriptionPlan(
            id = PLAN_ANNUAL_ID,
            code = PLAN_ANNUAL_ID,
            name = "Annuel",
            description = "12 mois de tranquillité pour atteindre durablement vos objectifs.",
            priceFcfa = 12000,
            durationDays = 365,
            planType = PlanType.PAID,
            active = true,
            badge = "Meilleure valeur",
            sortOrder = 5
        )
    )

    val defaultSettings = PaymentSettings()
}

object MonetizationFormat {
    private val frenchNumber: NumberFormat = NumberFormat.getIntegerInstance(Locale.FRANCE)

    fun formatFcfa(amount: Int): String = if (amount <= 0) "0 FCFA" else "${frenchNumber.format(amount)} FCFA"

    fun formatDateTime(millis: Long?): String {
        if (millis == null || millis <= 0L) return "—"
        return SimpleDateFormat("dd MMM yyyy · HH:mm", Locale.FRANCE).format(Date(millis))
    }

    fun formatDate(millis: Long?): String {
        if (millis == null || millis <= 0L) return "—"
        return SimpleDateFormat("dd MMM yyyy", Locale.FRANCE).format(Date(millis))
    }

    fun isValidHttpsPaymentLink(raw: String): Boolean {
        val trimmed = raw.trim()
        if (trimmed.length < 12 || trimmed.length > 1000) return false
        if (!trimmed.startsWith("https://", ignoreCase = false)) return false
        if (trimmed.any { it.isWhitespace() }) return false
        return true
    }

    /**
     * Cumulative renewal calculation:
     * If the subscription is currently active with a future expiration date,
     * the new duration is added on top of existing expiresAt.
     */
    fun computeCumulativeExpiryMillis(
        currentExpiresAtMs: Long?,
        currentStatus: SubscriptionStatus,
        durationDays: Int,
        nowMs: Long = System.currentTimeMillis()
    ): Long {
        val base = if (
            currentStatus == SubscriptionStatus.ACTIVE &&
            currentExpiresAtMs != null &&
            currentExpiresAtMs > nowMs
        ) {
            currentExpiresAtMs
        } else {
            nowMs
        }
        return base + durationDays.toLong() * UserSubscription.MILLIS_PER_DAY
    }
}
