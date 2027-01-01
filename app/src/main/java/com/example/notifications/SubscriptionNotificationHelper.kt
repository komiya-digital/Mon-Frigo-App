package com.example.notifications

import android.Manifest
import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import com.example.data.model.OrderStatus
import com.example.data.model.PaymentOrder
import com.example.data.model.UserSubscription

object SubscriptionNotificationHelper {
    const val CHANNEL_ID = "mon_frigo_subscriptions"
    private const val PREFS_NAME = "mon_frigo_sub_notifs"
    private const val REQ_CODE_J3 = 3103
    private const val REQ_CODE_J0 = 3100
    private const val NOTIF_ID_ORDER = 5100
    private const val NOTIF_ID_EXPIRY = 5200

    fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = context.getSystemService(NotificationManager::class.java) ?: return
            val channel = NotificationChannel(
                CHANNEL_ID,
                context.getString(R.string.sub_notif_channel_name),
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = context.getString(R.string.sub_notif_channel_desc)
            }
            manager.createNotificationChannel(channel)
        }
    }

    private fun canNotify(context: Context): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        }
        return true
    }

    fun notifyOrderStatusIfChanged(context: Context, orders: List<PaymentOrder>) {
        if (orders.isEmpty()) return
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()
        var notified = false

        orders.forEach { order ->
            val key = "order_status_${order.id}"
            val lastSeen = prefs.getString(key, null)
            val current = order.status.raw
            if (lastSeen == current) return@forEach

            editor.putString(key, current)

            // Only show notifications on meaningful transitions after initial load
            if (lastSeen != null) {
                val message = when (order.status) {
                    OrderStatus.AWAITING_PAYMENT ->
                        "Lien de paiement prêt pour votre commande ${order.orderRef} (${order.planName})."
                    OrderStatus.APPROVED ->
                        "Paiement validé ! Votre abonnement ${order.planName} est maintenant actif."
                    OrderStatus.REJECTED -> {
                        val reason = order.rejectionReason?.takeIf { it.isNotBlank() } ?: "Vérifiez votre référence de transaction."
                        "Commande ${order.orderRef} refusée : $reason"
                    }
                    else -> null
                }
                if (message != null) {
                    showNotification(
                        context = context,
                        notificationId = NOTIF_ID_ORDER + (order.id.hashCode() and 0x7FFF) % 50,
                        title = when (order.status) {
                            OrderStatus.APPROVED -> "Mon Frigo Premium activé"
                            OrderStatus.REJECTED -> "Paiement non validé"
                            else -> "Lien de paiement disponible"
                        },
                        body = message
                    )
                    notified = true
                }
            }
        }
        if (notified || orders.isNotEmpty()) {
            editor.apply()
        }
    }

    fun scheduleExpiryReminders(context: Context, subscription: UserSubscription?) {
        val alarmManager = context.getSystemService(AlarmManager::class.java) ?: return
        cancelExpiryReminders(context)

        if (subscription == null || !subscription.isEffectivelyPremium()) return
        val expiresAtMs = subscription.expiresAtMs ?: return
        val nowMs = System.currentTimeMillis()
        ensureChannel(context)

        val threeDaysBefore = expiresAtMs - 3L * UserSubscription.MILLIS_PER_DAY
        if (threeDaysBefore > nowMs + 60_000L) {
            val intent = Intent(context, SubscriptionExpiryReceiver::class.java).apply {
                putExtra(SubscriptionExpiryReceiver.EXTRA_DAYS_LEFT, 3)
                putExtra(SubscriptionExpiryReceiver.EXTRA_PLAN_NAME, subscription.planName)
            }
            val pending = PendingIntent.getBroadcast(
                context,
                REQ_CODE_J3,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            alarmManager.set(AlarmManager.RTC_WAKEUP, threeDaysBefore, pending)
        }

        if (expiresAtMs > nowMs + 60_000L) {
            val intent = Intent(context, SubscriptionExpiryReceiver::class.java).apply {
                putExtra(SubscriptionExpiryReceiver.EXTRA_DAYS_LEFT, 0)
                putExtra(SubscriptionExpiryReceiver.EXTRA_PLAN_NAME, subscription.planName)
            }
            val pending = PendingIntent.getBroadcast(
                context,
                REQ_CODE_J0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            alarmManager.set(AlarmManager.RTC_WAKEUP, expiresAtMs, pending)
        }
    }

    fun cancelExpiryReminders(context: Context) {
        val alarmManager = context.getSystemService(AlarmManager::class.java) ?: return
        listOf(REQ_CODE_J3, REQ_CODE_J0).forEach { code ->
            val intent = Intent(context, SubscriptionExpiryReceiver::class.java)
            val pending = PendingIntent.getBroadcast(
                context,
                code,
                intent,
                PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
            )
            if (pending != null) {
                alarmManager.cancel(pending)
                pending.cancel()
            }
        }
    }

    fun showNotification(context: Context, notificationId: Int, title: String, body: String) {
        if (!canNotify(context)) return
        ensureChannel(context)

        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            notificationId,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context).notify(notificationId, notification)
    }

    fun clearState(context: Context) {
        cancelExpiryReminders(context)
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit().clear().apply()
    }

    fun expiryNotifId(): Int = NOTIF_ID_EXPIRY
}

class SubscriptionExpiryReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val daysLeft = intent.getIntExtra(EXTRA_DAYS_LEFT, 0)
        val planName = intent.getStringExtra(EXTRA_PLAN_NAME) ?: "Premium"
        val (title, body) = if (daysLeft > 0) {
            "Expiration dans $daysLeft jours" to "Votre formule $planName arrive bientôt à expiration. Renouvelez pour conserver le planning hebdo et vos macros."
        } else {
            "Abonnement expiré" to "Votre accès $planName est terminé. Votre compte est repassé en version Gratuite permanente."
        }
        SubscriptionNotificationHelper.showNotification(
            context = context,
            notificationId = SubscriptionNotificationHelper.expiryNotifId() + daysLeft,
            title = title,
            body = body
        )
    }

    companion object {
        const val EXTRA_DAYS_LEFT = "days_left"
        const val EXTRA_PLAN_NAME = "plan_name"
    }
}
