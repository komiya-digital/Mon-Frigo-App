package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.OrderStatus
import com.example.data.model.SubscriptionStatus
import com.example.ui.theme.MonFrigoTheme

@Composable
fun PremiumGateCard(
    title: String,
    description: String,
    canStartTrial: Boolean,
    onOpenSubscriptions: () -> Unit,
    onStartTrial: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val sem = MonFrigoTheme.semantic
    StitchCard(
        modifier = modifier.fillMaxWidth(),
        containerColor = sem.primarySoft.copy(alpha = 0.65f),
        borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = "Fonctionnalité Premium",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = sem.primaryDeep
                    )
                    Text(
                        text = "Réservé au compte Premium",
                        style = MaterialTheme.typography.labelSmall,
                        color = sem.primaryDeep.copy(alpha = 0.85f)
                    )
                }
            }
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (canStartTrial && onStartTrial != null) {
                    Button(
                        onClick = onStartTrial,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("premium_gate_trial_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WorkspacePremium,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Essai 7j", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = onOpenSubscriptions,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("premium_gate_plans_button")
                    ) {
                        Text("Formules")
                    }
                } else {
                    Button(
                        onClick = onOpenSubscriptions,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("premium_gate_plans_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WorkspacePremium,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Voir les formules Premium", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun OrderStatusChip(status: OrderStatus, modifier: Modifier = Modifier) {
    val sem = MonFrigoTheme.semantic
    val (bg: Color, fg: Color) = when (status) {
        OrderStatus.PENDING_LINK -> sem.warningSoft to sem.warning
        OrderStatus.AWAITING_PAYMENT -> sem.fatSoft to sem.fat
        OrderStatus.PAYMENT_REPORTED -> sem.proteinSoft to sem.protein
        OrderStatus.APPROVED -> sem.primarySoft to sem.primaryDeep
        OrderStatus.REJECTED -> sem.dangerSoft to sem.danger
        OrderStatus.CANCELLED -> sem.subtleSurface to MaterialTheme.colorScheme.onSurfaceVariant
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = bg
    ) {
        Text(
            text = status.label,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun SubscriptionStatusChip(status: SubscriptionStatus, isTrial: Boolean = false, modifier: Modifier = Modifier) {
    val sem = MonFrigoTheme.semantic
    val (bg: Color, fg: Color, label: String) = when (status) {
        SubscriptionStatus.ACTIVE -> if (isTrial) {
            Triple(sem.warningSoft, sem.warning, "Essai 7j actif")
        } else {
            Triple(sem.primarySoft, sem.primaryDeep, "Premium actif")
        }
        SubscriptionStatus.PENDING -> Triple(sem.proteinSoft, sem.protein, "Commande en cours")
        SubscriptionStatus.EXPIRED -> Triple(sem.dangerSoft, sem.danger, "Expiré · Gratuit")
        SubscriptionStatus.SUSPENDED -> Triple(sem.dangerSoft, sem.danger, "Suspendu")
        SubscriptionStatus.CANCELLED -> Triple(sem.subtleSurface, MaterialTheme.colorScheme.onSurfaceVariant, "Annulé")
        SubscriptionStatus.INACTIVE -> Triple(sem.subtleSurface, MaterialTheme.colorScheme.onSurfaceVariant, "Gratuit")
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = bg
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            fontWeight = FontWeight.SemiBold
        )
    }
}
