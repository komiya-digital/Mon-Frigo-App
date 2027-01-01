package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.MonetizationFormat
import com.example.data.model.OrderStatus
import com.example.data.model.PaymentOrder
import com.example.data.model.PaymentSettings
import com.example.data.model.SubscriptionPlan
import com.example.data.model.SubscriptionStatus
import com.example.data.model.UserSubscription
import com.example.ui.SubscriptionUiState
import com.example.ui.components.OrderStatusChip
import com.example.ui.components.StitchCard
import com.example.ui.components.SubscriptionStatusChip
import com.example.ui.theme.MonFrigoTheme

@Composable
fun AdminScreen(
    state: SubscriptionUiState,
    onBack: () -> Unit,
    onAssignLink: (PaymentOrder, String, String) -> Unit,
    onApproveOrder: (PaymentOrder, String) -> Unit,
    onRejectOrder: (PaymentOrder, String) -> Unit,
    onCancelOrder: (PaymentOrder, String) -> Unit,
    onExtendSubscription: (UserSubscription, Int, String) -> Unit,
    onSuspendSubscription: (UserSubscription, String) -> Unit,
    onGrantPremium: (UserSubscription, Int, String) -> Unit,
    onSavePlan: (SubscriptionPlan) -> Unit,
    onSaveSettings: (PaymentSettings) -> Unit,
    onSeedDefaults: () -> Unit
) {
    BackHandler { onBack() }

    if (!state.isAdmin) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Accès réservé", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Cet espace est réservé aux administrateurs vérifiés.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Button(onClick = onBack, modifier = Modifier.padding(top = 16.dp)) {
                Text("Retour")
            }
        }
        return
    }

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Commandes", "Abonnés", "Tarifs & Paiement", "Journal")

    var linkOrder by remember { mutableStateOf<PaymentOrder?>(null) }
    var approveOrder by remember { mutableStateOf<PaymentOrder?>(null) }
    var rejectOrder by remember { mutableStateOf<PaymentOrder?>(null) }
    var extendSub by remember { mutableStateOf<UserSubscription?>(null) }
    var grantSub by remember { mutableStateOf<UserSubscription?>(null) }
    var suspendSub by remember { mutableStateOf<UserSubscription?>(null) }
    var editPlan by remember { mutableStateOf<SubscriptionPlan?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("admin_back_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Retour")
            }
            Text("Espace Administrateur", style = MaterialTheme.typography.headlineMedium)
        }

        ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title, fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal) }
                )
            }
        }

        when (selectedTab) {
            0 -> AdminOrdersTab(
                orders = state.allOrders,
                isBusy = state.isBusy,
                onAssignLink = { linkOrder = it },
                onApprove = { approveOrder = it },
                onReject = { rejectOrder = it },
                onCancel = { onCancelOrder(it, "Annulée par l'administration") }
            )

            1 -> AdminSubscribersTab(
                subscriptions = state.allSubscriptions,
                isBusy = state.isBusy,
                onExtend = { extendSub = it },
                onGrant = { grantSub = it },
                onSuspend = { suspendSub = it }
            )

            2 -> AdminPricingAndSettingsTab(
                plans = state.plans,
                settings = state.settings,
                isBusy = state.isBusy,
                onEditPlan = { editPlan = it },
                onSaveSettings = onSaveSettings,
                onSeedDefaults = onSeedDefaults
            )

            3 -> AdminLogsTab(state = state)
        }
    }

    linkOrder?.let { order ->
        AssignLinkDialog(order, onDismiss = { linkOrder = null }) { link, provider ->
            onAssignLink(order, link, provider)
            linkOrder = null
        }
    }
    approveOrder?.let { order ->
        ApproveOrderDialog(order, onDismiss = { approveOrder = null }) { note ->
            onApproveOrder(order, note)
            approveOrder = null
        }
    }
    rejectOrder?.let { order ->
        RejectOrderDialog(order, onDismiss = { rejectOrder = null }) { reason ->
            onRejectOrder(order, reason)
            rejectOrder = null
        }
    }
    extendSub?.let { sub ->
        GrantOrExtendDialog("Prolonger l'abonnement", sub, onDismiss = { extendSub = null }) { days, note ->
            onExtendSubscription(sub, days, note)
            extendSub = null
        }
    }
    grantSub?.let { sub ->
        GrantOrExtendDialog("Offrir un accès Premium", sub, onDismiss = { grantSub = null }) { days, note ->
            onGrantPremium(sub, days, note)
            grantSub = null
        }
    }
    suspendSub?.let { sub ->
        SuspendSubDialog(sub, onDismiss = { suspendSub = null }) { reason ->
            onSuspendSubscription(sub, reason)
            suspendSub = null
        }
    }
    editPlan?.let { plan ->
        EditPlanDialog(plan, onDismiss = { editPlan = null }) { updated ->
            onSavePlan(updated)
            editPlan = null
        }
    }
}

@Composable
private fun AdminOrdersTab(
    orders: List<PaymentOrder>,
    isBusy: Boolean,
    onAssignLink: (PaymentOrder) -> Unit,
    onApprove: (PaymentOrder) -> Unit,
    onReject: (PaymentOrder) -> Unit,
    onCancel: (PaymentOrder) -> Unit
) {
    val sem = MonFrigoTheme.semantic
    var filter by remember { mutableStateOf<OrderStatus?>(null) }

    val pendingLinkCount = orders.count { it.status == OrderStatus.PENDING_LINK }
    val toVerifyCount = orders.count { it.status == OrderStatus.PAYMENT_REPORTED }
    val totalCollected = orders.filter { it.status == OrderStatus.APPROVED }.sumOf { it.amountFcfa }
    val filtered = remember(orders, filter) {
        if (filter == null) orders else orders.filter { it.status == filter }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AdminKpiCard("À lier", pendingLinkCount.toString(), sem.warning, Modifier.weight(1f))
                AdminKpiCard("À vérifier", toVerifyCount.toString(), sem.protein, Modifier.weight(1f))
                AdminKpiCard("Encaissé", MonetizationFormat.formatFcfa(totalCollected), sem.primaryDeep, Modifier.weight(1.4f))
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                item { FilterChip(selected = filter == null, onClick = { filter = null }, label = { Text("Toutes") }) }
                items(OrderStatus.entries) { st ->
                    FilterChip(
                        selected = filter == st,
                        onClick = { filter = if (filter == st) null else st },
                        label = { Text(st.label) }
                    )
                }
            }
        }

        if (filtered.isEmpty()) {
            item {
                Text(
                    "Aucune commande dans cette catégorie.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 24.dp)
                )
            }
        }

        items(filtered, key = { it.id }) { order ->
            StitchCard {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${order.orderRef} · ${order.planName}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("${order.userName} (${order.userEmail})", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        OrderStatusChip(status = order.status)
                    }
                    Text(
                        "${MonetizationFormat.formatFcfa(order.amountFcfa)} · ${order.durationDays} j · ${MonetizationFormat.formatDateTime(order.createdAtMs)}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    if (!order.paymentLink.isNullOrBlank()) {
                        Text("Lien (${order.paymentProvider ?: "—"}) : ${order.paymentLink}", style = MaterialTheme.typography.labelSmall, color = sem.primaryDeep)
                    }
                    if (!order.transactionRef.isNullOrBlank()) {
                        Text("Réf. tx déclarée (${order.reportedMethod ?: "—"}) : ${order.transactionRef}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = sem.protein)
                    }
                    if (!order.rejectionReason.isNullOrBlank()) {
                        Text("Refus : ${order.rejectionReason}", style = MaterialTheme.typography.bodySmall, color = sem.danger)
                    }

                    if (!order.status.isTerminal) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (order.status in listOf(OrderStatus.PENDING_LINK, OrderStatus.AWAITING_PAYMENT)) {
                                Button(
                                    onClick = { onAssignLink(order) },
                                    enabled = !isBusy,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.weight(1f).height(48.dp)
                                ) { Text(if (order.paymentLink.isNullOrBlank()) "Associer lien" else "Maj lien") }
                                OutlinedButton(
                                    onClick = { onCancel(order) },
                                    enabled = !isBusy,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.weight(0.8f).height(48.dp)
                                ) { Text("Annuler") }
                            } else if (order.status == OrderStatus.PAYMENT_REPORTED) {
                                Button(
                                    onClick = { onApprove(order) },
                                    enabled = !isBusy,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.weight(1f).height(48.dp)
                                ) { Text("Valider") }
                                Button(
                                    onClick = { onReject(order) },
                                    enabled = !isBusy,
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = sem.danger),
                                    modifier = Modifier.weight(1f).height(48.dp)
                                ) { Text("Refuser") }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminSubscribersTab(
    subscriptions: List<UserSubscription>,
    isBusy: Boolean,
    onExtend: (UserSubscription) -> Unit,
    onGrant: (UserSubscription) -> Unit,
    onSuspend: (UserSubscription) -> Unit
) {
    val sem = MonFrigoTheme.semantic
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (subscriptions.isEmpty()) {
            item {
                Text(
                    "Aucun abonné enregistré pour le moment.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        items(subscriptions, key = { it.userId }) { sub ->
            StitchCard {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(sub.userName.ifBlank { "Membre" }, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(sub.userEmail.ifBlank { sub.userId }, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        SubscriptionStatusChip(status = sub.effectiveDisplayStatus(), isTrial = sub.isTrial)
                    }
                    Text(
                        "${sub.planName} · Expire : ${MonetizationFormat.formatDate(sub.expiresAtMs)} · Renouvellements : ${sub.renewalCount}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Button(
                            onClick = { onExtend(sub) },
                            enabled = !isBusy,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) { Text("Prolonger") }
                        OutlinedButton(
                            onClick = { onGrant(sub) },
                            enabled = !isBusy,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) { Text("Offrir") }
                        if (sub.status == SubscriptionStatus.ACTIVE) {
                            OutlinedButton(
                                onClick = { onSuspend(sub) },
                                enabled = !isBusy,
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = sem.danger),
                                modifier = Modifier.weight(1f).height(48.dp)
                            ) { Text("Suspendre") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminPricingAndSettingsTab(
    plans: List<SubscriptionPlan>,
    settings: PaymentSettings,
    isBusy: Boolean,
    onEditPlan: (SubscriptionPlan) -> Unit,
    onSaveSettings: (PaymentSettings) -> Unit,
    onSeedDefaults: () -> Unit
) {
    var waveText by remember(settings.waveInstructions) { mutableStateOf(settings.waveInstructions) }
    var orangeText by remember(settings.orangeMoneyInstructions) { mutableStateOf(settings.orangeMoneyInstructions) }
    var otherText by remember(settings.otherInstructions) { mutableStateOf(settings.otherInstructions) }
    var supportText by remember(settings.supportContact) { mutableStateOf(settings.supportContact) }
    var noticeText by remember(settings.paymentNotice) { mutableStateOf(settings.paymentNotice) }
    var adminsText by remember(settings.adminEmails) { mutableStateOf(settings.adminEmails.joinToString(", ")) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Formules & tarifs (FCFA)", style = MaterialTheme.typography.headlineSmall)
                OutlinedButton(onClick = onSeedDefaults, enabled = !isBusy) { Text("Initialiser") }
            }
        }

        items(plans, key = { it.id }) { plan ->
            StitchCard {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${plan.name}${if (!plan.active) " (inactive)" else ""}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("${MonetizationFormat.formatFcfa(plan.priceFcfa)} / ${plan.durationDays} jours", style = MaterialTheme.typography.bodySmall, color = MonFrigoTheme.semantic.primaryDeep)
                        Text(plan.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    IconButton(onClick = { onEditPlan(plan) }) {
                        Icon(Icons.Rounded.Edit, contentDescription = "Modifier ${plan.name}")
                    }
                }
            }
        }

        item {
            StitchCard {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Paramètres de paiement & admins", style = MaterialTheme.typography.headlineSmall)
                    OutlinedTextField(value = waveText, onValueChange = { waveText = it }, label = { Text("Consignes Wave") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = orangeText, onValueChange = { orangeText = it }, label = { Text("Consignes Orange Money") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = otherText, onValueChange = { otherText = it }, label = { Text("Autres moyens") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = supportText, onValueChange = { supportText = it }, label = { Text("Contact support") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = noticeText, onValueChange = { noticeText = it }, label = { Text("Mention de vérification") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(
                        value = adminsText,
                        onValueChange = { adminsText = it },
                        label = { Text("E-mails administrateurs (séparés par virgule)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            onSaveSettings(
                                settings.copy(
                                    waveInstructions = waveText,
                                    orangeMoneyInstructions = orangeText,
                                    otherInstructions = otherText,
                                    supportContact = supportText,
                                    paymentNotice = noticeText,
                                    adminEmails = adminsText.split(",").map { it.trim() }.filter { it.isNotBlank() }
                                )
                            )
                        },
                        enabled = !isBusy,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) { Text("Enregistrer les paramètres", fontWeight = FontWeight.Bold) }
                }
            }
        }
    }
}

@Composable
private fun AdminLogsTab(state: SubscriptionUiState) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (state.adminLogs.isEmpty()) {
            item {
                Text(
                    "Aucune opération enregistrée dans le journal.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        items(state.adminLogs, key = { it.id }) { log ->
            StitchCard {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(log.action, style = MaterialTheme.typography.labelMedium, color = MonFrigoTheme.semantic.primaryDeep, fontWeight = FontWeight.Bold)
                    Text(log.summary, style = MaterialTheme.typography.bodySmall)
                    Text(
                        "${log.actorEmail} · ${MonetizationFormat.formatDateTime(log.createdAtMs)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun AdminKpiCard(label: String, value: String, color: androidx.compose.ui.graphics.Color, modifier: Modifier = Modifier) {
    StitchCard(modifier = modifier) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color, maxLines = 1)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
        }
    }
}
