package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.model.MonetizationFormat
import com.example.data.model.PaymentOrder
import com.example.data.model.SubscriptionPlan
import com.example.data.model.UserSubscription
import com.example.ui.theme.MonFrigoTheme

@Composable
internal fun AssignLinkDialog(
    order: PaymentOrder,
    onDismiss: () -> Unit,
    onConfirm: (String, String) -> Unit
) {
    val providers = listOf("Wave", "Orange Money", "Autre")
    var provider by remember { mutableStateOf(order.paymentProvider?.takeIf { it in providers } ?: "Wave") }
    var link by remember { mutableStateOf(order.paymentLink.orEmpty()) }
    val valid = MonetizationFormat.isValidHttpsPaymentLink(link)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Associer un lien de paiement") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    "Commande ${order.orderRef} — ${order.planName} (${MonetizationFormat.formatFcfa(order.amountFcfa)})",
                    style = MaterialTheme.typography.bodySmall
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    providers.forEach { p ->
                        FilterChip(selected = provider == p, onClick = { provider = p }, label = { Text(p) })
                    }
                }
                OutlinedTextField(
                    value = link,
                    onValueChange = { link = it },
                    label = { Text("Lien https:// marchand") },
                    placeholder = { Text("https://pay.wave.com/...") },
                    isError = link.isNotBlank() && !valid,
                    supportingText = {
                        if (link.isNotBlank() && !valid) Text("Le lien doit commencer par https://")
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(link, provider) }, enabled = valid) {
                Text("Envoyer le lien")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Annuler") } }
    )
}

@Composable
internal fun ApproveOrderDialog(
    order: PaymentOrder,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var note by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Valider l'encaissement ?") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    "Confirmez avoir réellement encaissé ${MonetizationFormat.formatFcfa(order.amountFcfa)} pour ${order.userName} (${order.userEmail}).\nRéf. transaction : ${order.transactionRef ?: "—"} (${order.reportedMethod ?: "—"}).",
                    style = MaterialTheme.typography.bodySmall
                )
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Note interne (optionnelle)") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(note) }) {
                Text("Valider & Activer", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Annuler") } }
    )
}

@Composable
internal fun RejectOrderDialog(
    order: PaymentOrder,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var reason by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Refuser la commande ${order.orderRef}") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Indiquez le motif visible par l'utilisateur :", style = MaterialTheme.typography.bodySmall)
                OutlinedTextField(
                    value = reason,
                    onValueChange = { reason = it },
                    label = { Text("Motif du refus") },
                    placeholder = { Text("Ex. Transaction introuvable") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(reason) },
                enabled = reason.trim().length >= 3,
                colors = ButtonDefaults.buttonColors(containerColor = MonFrigoTheme.semantic.danger)
            ) { Text("Refuser") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Annuler") } }
    )
}

@Composable
internal fun GrantOrExtendDialog(
    title: String,
    sub: UserSubscription,
    onDismiss: () -> Unit,
    onConfirm: (Int, String) -> Unit
) {
    var selectedDays by remember { mutableStateOf(30) }
    var note by remember { mutableStateOf("") }
    val presets = listOf(7, 30, 90, 365)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Membre : ${sub.userName.ifBlank { sub.userId }} (${sub.userEmail})", style = MaterialTheme.typography.bodySmall)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    presets.forEach { d ->
                        FilterChip(
                            selected = selectedDays == d,
                            onClick = { selectedDays = d },
                            label = { Text("+${d}j") }
                        )
                    }
                }
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Motif / Note (optionnel)") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(selectedDays, note) }) { Text("Confirmer (+${selectedDays}j)") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Annuler") } }
    )
}

@Composable
internal fun SuspendSubDialog(
    sub: UserSubscription,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var reason by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Suspendre l'abonnement") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Membre : ${sub.userEmail.ifBlank { sub.userId }}", style = MaterialTheme.typography.bodySmall)
                OutlinedTextField(
                    value = reason,
                    onValueChange = { reason = it },
                    label = { Text("Motif de suspension") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(reason) },
                colors = ButtonDefaults.buttonColors(containerColor = MonFrigoTheme.semantic.danger)
            ) { Text("Suspendre") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Annuler") } }
    )
}

@Composable
internal fun EditPlanDialog(
    plan: SubscriptionPlan,
    onDismiss: () -> Unit,
    onSave: (SubscriptionPlan) -> Unit
) {
    var name by remember { mutableStateOf(plan.name) }
    var description by remember { mutableStateOf(plan.description) }
    var priceText by remember { mutableStateOf(plan.priceFcfa.toString()) }
    var daysText by remember { mutableStateOf(plan.durationDays.toString()) }
    var badge by remember { mutableStateOf(plan.badge.orEmpty()) }
    var active by remember { mutableStateOf(plan.active) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Modifier ${plan.name}") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nom affiché") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = priceText,
                        onValueChange = { priceText = it.filter(Char::isDigit) },
                        label = { Text("Tarif FCFA") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = daysText,
                        onValueChange = { daysText = it.filter(Char::isDigit) },
                        label = { Text("Durée (j)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    )
                }
                OutlinedTextField(
                    value = badge,
                    onValueChange = { badge = it },
                    label = { Text("Badge (ex. Populaire)") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Formule active", style = MaterialTheme.typography.titleSmall)
                    Switch(checked = active, onCheckedChange = { active = it })
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        plan.copy(
                            name = name.ifBlank { plan.name },
                            description = description,
                            priceFcfa = priceText.toIntOrNull() ?: plan.priceFcfa,
                            durationDays = daysText.toIntOrNull() ?: plan.durationDays,
                            badge = badge.trim().ifBlank { null },
                            active = active
                        )
                    )
                }
            ) { Text("Enregistrer") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Annuler") } }
    )
}
