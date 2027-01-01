package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.HourglassTop
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.MonetizationFormat
import com.example.data.model.OrderStatus
import com.example.data.model.PaymentOrder
import com.example.data.model.PlanType
import com.example.data.model.SubscriptionHistoryEvent
import com.example.data.model.SubscriptionPlan
import com.example.ui.SubscriptionUiState
import com.example.ui.components.OrderStatusChip
import com.example.ui.components.StitchCard
import com.example.ui.components.SubscriptionStatusChip
import com.example.ui.theme.MonFrigoTheme

@Composable
fun SubscriptionScreen(
    state: SubscriptionUiState,
    onBack: () -> Unit,
    onStartTrial: () -> Unit,
    onCreateOrder: (SubscriptionPlan) -> Unit,
    onReportPayment: (PaymentOrder, String, String) -> Unit,
    onCancelOrder: (PaymentOrder) -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val sem = MonFrigoTheme.semantic
    val sub = state.subscription
    val displayStatus = sub.effectiveDisplayStatus()
    var reportDialogOrder by remember { mutableStateOf<PaymentOrder?>(null) }
    var confirmPlan by remember { mutableStateOf<SubscriptionPlan?>(null) }

    val activeOrder = state.activeOrder
    val paidPlans = remember(state.plans) {
        state.plans.filter { it.planType == PlanType.PAID && it.active }
    }
    val freePlan = remember(state.plans) {
        state.plans.firstOrNull { it.planType == PlanType.FREE }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("subscription_back_button")
            ) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Retour")
            }
            Text("Abonnements & Premium", style = MaterialTheme.typography.headlineMedium)
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Current status card
            item {
                StitchCard(
                    containerColor = if (state.isPremium) sem.primarySoft.copy(alpha = 0.7f) else MaterialTheme.colorScheme.surface,
                    borderColor = if (state.isPremium) MaterialTheme.colorScheme.primary else sem.cardBorder
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(if (state.isPremium) MaterialTheme.colorScheme.primary else sem.subtleSurface),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.WorkspacePremium,
                                        contentDescription = null,
                                        tint = if (state.isPremium) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Column {
                                    Text(sub.planName, style = MaterialTheme.typography.headlineSmall)
                                    Text(
                                        text = if (state.isPremium) {
                                            "Expire le ${MonetizationFormat.formatDate(sub.expiresAtMs)}"
                                        } else {
                                            "Stock & recettes de base gratuits à vie"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            SubscriptionStatusChip(status = displayStatus, isTrial = sub.isTrial)
                        }

                        if (state.isPremium) {
                            val totalDays = if (sub.isTrial) 7f else 30f
                            val progress = (state.daysRemaining / totalDays).coerceIn(0.05f, 1f)
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "${state.daysRemaining} jour(s) restant(s)",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = sem.primaryDeep,
                                    fontWeight = FontWeight.Bold
                                )
                                LinearProgressIndicator(
                                    progress = { progress },
                                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(999.dp)),
                                    color = MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.surface
                                )
                            }
                        }

                        if (!sub.suspensionReason.isNullOrBlank() && sub.status.raw == "suspended") {
                            Text(
                                text = "Motif : ${sub.suspensionReason}",
                                style = MaterialTheme.typography.bodySmall,
                                color = sem.danger
                            )
                        }
                    }
                }
            }

            // Manual 7-day discovery trial card
            if (state.canStartTrial) {
                item {
                    StitchCard(
                        containerColor = sem.warningSoft.copy(alpha = 0.75f),
                        borderColor = sem.warning
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Découverte Premium · 7 jours offerts",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = sem.warning
                            )
                            Text(
                                text = "Débloquez le planning hebdomadaire automatique et le suivi détaillé de vos macros pendant 7 jours. Aucun moyen de paiement requis.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Button(
                                onClick = onStartTrial,
                                enabled = !state.isBusy,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("subscription_start_trial_button")
                            ) {
                                Text("Activer mon essai gratuit de 7 jours", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Active payment order tracker
            if (activeOrder != null) {
                item {
                    ActiveOrderCard(
                        order = activeOrder,
                        paymentNotice = state.settings.paymentNotice,
                        isBusy = state.isBusy,
                        onOpenLink = { url ->
                            if (MonetizationFormat.isValidHttpsPaymentLink(url)) {
                                runCatching {
                                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                                }.onFailure {
                                    Toast.makeText(context, "Impossible d'ouvrir le lien de paiement.", Toast.LENGTH_SHORT).show()
                                }
                            } else {
                                Toast.makeText(context, "Lien de paiement invalide ou non sécurisé.", Toast.LENGTH_SHORT).show()
                            }
                        },
                        onReportPaymentClick = { reportDialogOrder = activeOrder },
                        onCancelClick = { onCancelOrder(activeOrder) }
                    )
                }
            }

            // Free permanent comparison card
            if (freePlan != null) {
                item {
                    StitchCard {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = sem.primaryDeep)
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Version Gratuite · 0 FCFA permanent", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(freePlan.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }

            // Paid plans section
            item {
                Text(
                    text = "Choisir une formule Premium",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            items(paidPlans, key = { it.id }) { plan ->
                PlanCard(
                    plan = plan,
                    hasActiveOrder = activeOrder != null,
                    isRenewal = state.isPremium,
                    isBusy = state.isBusy,
                    onSelect = { confirmPlan = plan }
                )
            }

            // External payment instructions
            item {
                StitchCard(containerColor = sem.subtleSurface) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Payments, contentDescription = null, tint = sem.primaryDeep)
                            Text("Paiement Wave & Orange Money", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        }
                        Text("Wave : ${state.settings.waveInstructions}", style = MaterialTheme.typography.bodySmall)
                        Text("Orange Money : ${state.settings.orangeMoneyInstructions}", style = MaterialTheme.typography.bodySmall)
                        Text("Support : ${state.settings.supportContact}", style = MaterialTheme.typography.bodySmall, color = sem.primaryDeep)
                    }
                }
            }

            // History section
            if (state.myOrders.isNotEmpty() || state.myHistory.isNotEmpty()) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        Icon(Icons.Rounded.History, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(18.dp))
                        Text("Historique commandes & abonnements", style = MaterialTheme.typography.headlineSmall)
                    }
                }

                items(state.myOrders.filter { it.status.isTerminal }, key = { "ord_${it.id}" }) { ord ->
                    StitchCard {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("${ord.planName} · ${MonetizationFormat.formatFcfa(ord.amountFcfa)}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                OrderStatusChip(status = ord.status)
                            }
                            Text("Réf. ${ord.orderRef} · ${MonetizationFormat.formatDateTime(ord.createdAtMs)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            if (!ord.rejectionReason.isNullOrBlank()) {
                                Text("Motif : ${ord.rejectionReason}", style = MaterialTheme.typography.bodySmall, color = sem.danger)
                            }
                        }
                    }
                }

                items(state.myHistory, key = { "hist_${it.id}" }) { evt ->
                    HistoryEventCard(event = evt)
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }

    confirmPlan?.let { plan ->
        AlertDialog(
            onDismissRequest = { confirmPlan = null },
            title = { Text("Commander ${plan.name} ?") },
            text = {
                Text(
                    "Vous allez créer une commande unique de ${MonetizationFormat.formatFcfa(plan.priceFcfa)} (${plan.durationDays} jours). " +
                        "Un lien de paiement sécurisé Wave / Orange Money vous sera attribué. " +
                        if (state.isPremium) "\n\nComme votre abonnement est actif, ces ${plan.durationDays} jours s'ajouteront à votre date d'expiration actuelle." else ""
                )
            },
            confirmButton = {
                Button(onClick = {
                    onCreateOrder(plan)
                    confirmPlan = null
                }) { Text("Créer la commande") }
            },
            dismissButton = {
                TextButton(onClick = { confirmPlan = null }) { Text("Annuler") }
            }
        )
    }

    reportDialogOrder?.let { order ->
        ReportPaymentDialog(
            order = order,
            onDismiss = { reportDialogOrder = null },
            onSubmit = { method, txRef ->
                onReportPayment(order, method, txRef)
                reportDialogOrder = null
            }
        )
    }
}

@Composable
private fun ActiveOrderCard(
    order: PaymentOrder,
    paymentNotice: String,
    isBusy: Boolean,
    onOpenLink: (String) -> Unit,
    onReportPaymentClick: () -> Unit,
    onCancelClick: () -> Unit
) {
    val sem = MonFrigoTheme.semantic
    val step = when (order.status) {
        OrderStatus.PENDING_LINK -> 0.25f
        OrderStatus.AWAITING_PAYMENT -> 0.6f
        OrderStatus.PAYMENT_REPORTED -> 0.85f
        else -> 1f
    }

    StitchCard(borderColor = MaterialTheme.colorScheme.primary) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Commande active · ${order.orderRef}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("${order.planName} · ${MonetizationFormat.formatFcfa(order.amountFcfa)} (${order.durationDays} j)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                OrderStatusChip(status = order.status)
            }

            LinearProgressIndicator(
                progress = { step },
                modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(999.dp))
            )

            when (order.status) {
                OrderStatus.PENDING_LINK -> {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.HourglassTop, contentDescription = null, tint = sem.warning, modifier = Modifier.size(18.dp))
                        Text(
                            "En attente du lien de paiement généré par l'administrateur.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    OutlinedButton(
                        onClick = onCancelClick,
                        enabled = !isBusy,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) { Text("Annuler la commande") }
                }

                OrderStatus.AWAITING_PAYMENT -> {
                    Text(
                        "Votre lien ${order.paymentProvider ?: "Mobile Money"} est prêt. Payez le montant exact puis déclarez votre référence de transaction.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    if (!order.paymentLink.isNullOrBlank()) {
                        Button(
                            onClick = { onOpenLink(order.paymentLink) },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("order_open_payment_link_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Ouvrir le lien ${order.paymentProvider ?: "de paiement"}", fontWeight = FontWeight.Bold)
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = onReportPaymentClick,
                            enabled = !isBusy,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = sem.primaryDeep),
                            modifier = Modifier.weight(1.3f).height(48.dp).testTag("order_report_payment_button")
                        ) { Text("J'ai payé", fontWeight = FontWeight.Bold) }
                        OutlinedButton(
                            onClick = onCancelClick,
                            enabled = !isBusy,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) { Text("Annuler") }
                    }
                }

                OrderStatus.PAYMENT_REPORTED -> {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = sem.proteinSoft
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Rounded.Info, contentDescription = null, tint = sem.protein)
                            Column {
                                Text(
                                    "Paiement en attente de vérification",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = sem.protein,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "Réf. transaction : ${order.transactionRef ?: "—"} (${order.reportedMethod ?: "Mobile Money"}).\n$paymentNotice",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                else -> Unit
            }
        }
    }
}

@Composable
private fun PlanCard(
    plan: SubscriptionPlan,
    hasActiveOrder: Boolean,
    isRenewal: Boolean,
    isBusy: Boolean,
    onSelect: () -> Unit
) {
    val sem = MonFrigoTheme.semantic
    val isPopular = plan.badge?.contains("Populaire", ignoreCase = true) == true
    StitchCard(
        borderColor = if (isPopular) MaterialTheme.colorScheme.primary else sem.cardBorder
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(plan.name, style = MaterialTheme.typography.headlineSmall)
                if (!plan.badge.isNullOrBlank()) {
                    Surface(shape = RoundedCornerShape(999.dp), color = if (isPopular) MaterialTheme.colorScheme.primary else sem.primarySoft) {
                        Text(
                            text = plan.badge,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isPopular) MaterialTheme.colorScheme.onPrimary else sem.primaryDeep,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Text(
                text = "${MonetizationFormat.formatFcfa(plan.priceFcfa)} / ${plan.durationDays} jours",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = sem.primaryDeep
            )
            Text(plan.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Button(
                onClick = onSelect,
                enabled = !isBusy && !hasActiveOrder,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("select_plan_${plan.id}")
            ) {
                Text(
                    text = when {
                        hasActiveOrder -> "Commande en cours"
                        isRenewal -> "Prolonger (+${plan.durationDays} j)"
                        else -> "Commander cette formule"
                    },
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun HistoryEventCard(event: SubscriptionHistoryEvent) {
    val sem = MonFrigoTheme.semantic
    StitchCard {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(Icons.Rounded.Schedule, contentDescription = null, tint = sem.primaryDeep, modifier = Modifier.size(20.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(event.eventType.label, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(
                    "${event.planName}${if (event.durationDays > 0) " · ${event.durationDays} j" else ""}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (!event.note.isNullOrBlank()) {
                    Text(event.note, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Text(
                    MonetizationFormat.formatDateTime(event.createdAtMs),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ReportPaymentDialog(
    order: PaymentOrder,
    onDismiss: () -> Unit,
    onSubmit: (String, String) -> Unit
) {
    val methods = listOf("Wave", "Orange Money", "Autre")
    var selectedMethod by remember { mutableStateOf(order.paymentProvider?.takeIf { it in methods } ?: "Wave") }
    var txRef by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Déclarer mon paiement") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    "Commande ${order.orderRef} — ${MonetizationFormat.formatFcfa(order.amountFcfa)}.\nSaisissez l'ID de transaction reçu après votre paiement.",
                    style = MaterialTheme.typography.bodySmall
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    methods.forEach { method ->
                        FilterChip(
                            selected = selectedMethod == method,
                            onClick = { selectedMethod = method },
                            label = { Text(method) }
                        )
                    }
                }
                OutlinedTextField(
                    value = txRef,
                    onValueChange = { txRef = it },
                    label = { Text("Référence de transaction") },
                    placeholder = { Text("Ex. WV-12345678") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().testTag("report_tx_ref_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSubmit(selectedMethod, txRef) },
                enabled = txRef.trim().length >= 3,
                modifier = Modifier.testTag("report_payment_confirm_button")
            ) { Text("Envoyer") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Annuler") }
        }
    )
}
