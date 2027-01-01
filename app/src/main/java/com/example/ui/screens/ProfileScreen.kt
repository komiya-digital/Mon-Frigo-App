package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.model.ActivityLevel
import com.example.data.model.Gender
import com.example.data.model.GoalType
import com.example.data.model.MonetizationFormat
import com.example.domain.NutritionCalculator
import com.example.ui.MonFrigoUiState
import com.example.ui.SubscriptionUiState
import com.example.ui.components.MacroGauge
import com.example.ui.components.PremiumGateCard
import com.example.ui.components.StitchCard
import com.example.ui.components.SubscriptionStatusChip
import com.example.ui.theme.MonFrigoTheme

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    state: MonFrigoUiState,
    subscriptionState: SubscriptionUiState,
    onBack: () -> Unit,
    onSaveProfile: (String, GoalType, Float, Float, Int, Gender, ActivityLevel) -> Unit,
    onToggleDarkMode: (Boolean) -> Unit,
    onUpdateNotifications: (Boolean, Int, Int) -> Unit,
    onOpenSubscriptions: () -> Unit,
    onStartTrial: () -> Unit,
    onOpenAdmin: () -> Unit,
    onSignOut: () -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val sem = MonFrigoTheme.semantic
    val prefs = state.preferences

    var name by remember(prefs.userName) { mutableStateOf(prefs.userName) }
    var goal by remember(prefs.goal) { mutableStateOf(prefs.goal) }
    var weightText by remember(prefs.weightKg) { mutableStateOf(prefs.weightKg.toInt().toString()) }
    var heightText by remember(prefs.heightCm) { mutableStateOf(prefs.heightCm.toInt().toString()) }
    var ageText by remember(prefs.age) { mutableStateOf(prefs.age.toString()) }
    var gender by remember(prefs.gender) { mutableStateOf(prefs.gender) }
    var activity by remember(prefs.activityLevel) { mutableStateOf(prefs.activityLevel) }
    var showTimePicker by remember { mutableStateOf(false) }

    val previewPrefs = prefs.copy(
        userName = name,
        goal = goal,
        weightKg = weightText.toFloatOrNull() ?: prefs.weightKg,
        heightCm = heightText.toFloatOrNull() ?: prefs.heightCm,
        age = ageText.toIntOrNull() ?: prefs.age,
        gender = gender,
        activityLevel = activity
    )
    val previewTargets = remember(previewPrefs) { NutritionCalculator.calculate(previewPrefs) }

    val notifPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onUpdateNotifications(true, prefs.reminderHour, prefs.reminderMinute)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("profile_back_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Retour")
            }
            Text("Mon Profil & Nutrition", style = MaterialTheme.typography.headlineMedium)
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero card
            StitchCard {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(sem.primarySoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.Person, contentDescription = null, tint = sem.primaryDeep, modifier = Modifier.size(30.dp))
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(prefs.userName, style = MaterialTheme.typography.headlineSmall)
                        Text(
                            text = state.accountEmail ?: prefs.goal.label,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Surface(shape = RoundedCornerShape(999.dp), color = sem.primarySoft) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.CloudDone, contentDescription = null, tint = sem.primaryDeep, modifier = Modifier.size(13.dp))
                            Text("Cloud", style = MaterialTheme.typography.labelSmall, color = sem.primaryDeep)
                        }
                    }
                }
            }

            // Subscription summary card
            StitchCard(
                onClick = onOpenSubscriptions,
                borderColor = if (subscriptionState.isPremium) MaterialTheme.colorScheme.primary else sem.cardBorder,
                modifier = Modifier.fillMaxWidth().testTag("profile_subscription_card")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(if (subscriptionState.isPremium) MaterialTheme.colorScheme.primary else sem.warningSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WorkspacePremium,
                            contentDescription = "Abonnement",
                            tint = if (subscriptionState.isPremium) MaterialTheme.colorScheme.onPrimary else sem.warning
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("Mon abonnement", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(
                            text = when {
                                subscriptionState.isPremium -> "${subscriptionState.subscription.planName} · expire le ${MonetizationFormat.formatDate(subscriptionState.subscription.expiresAtMs)}"
                                subscriptionState.activeOrder != null -> "Commande ${subscriptionState.activeOrder?.orderRef} : ${subscriptionState.activeOrder?.status?.label}"
                                subscriptionState.canStartTrial -> "Gratuit · Essai 7 jours disponible"
                                else -> "Version Gratuite permanente"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    SubscriptionStatusChip(
                        status = subscriptionState.subscription.effectiveDisplayStatus(),
                        isTrial = subscriptionState.subscription.isTrial
                    )
                }
            }

            // Admin Space card (ONLY shown for verified admin emails)
            if (subscriptionState.isAdmin) {
                StitchCard(
                    onClick = onOpenAdmin,
                    containerColor = sem.proteinSoft.copy(alpha = 0.65f),
                    borderColor = sem.protein.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth().testTag("profile_admin_card")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.AdminPanelSettings, contentDescription = "Espace Administrateur", tint = sem.protein)
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Espace Administrateur", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = sem.protein)
                            val pending = subscriptionState.allOrders.count { !it.status.isTerminal }
                            Text(
                                text = if (pending > 0) "$pending commande(s) en attente de traitement" else "Gérer commandes, tarifs, abonnés et logs",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // Live nutrition targets card (detailed macros gated by Premium)
            if (subscriptionState.isPremium) {
                StitchCard {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Besoins journaliers calculés", style = MaterialTheme.typography.headlineSmall)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(sem.primarySoft)
                                .padding(vertical = 14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "${previewTargets.calories}",
                                    style = MaterialTheme.typography.displayLarge,
                                    color = sem.primaryDeep
                                )
                                Text(
                                    text = "kcal / jour",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = sem.primaryDeep
                                )
                            }
                        }
                        MacroGauge(
                            proteinG = previewTargets.proteinsG.toDouble(),
                            carbsG = previewTargets.carbsG.toDouble(),
                            fatG = previewTargets.fatsG.toDouble()
                        )
                    }
                }
            } else {
                PremiumGateCard(
                    title = "Objectifs & Macros détaillés",
                    description = "Débloquez le calcul personnalisé de vos calories, protéines, glucides et lipides quotidiens avec Premium.",
                    canStartTrial = subscriptionState.canStartTrial,
                    onOpenSubscriptions = onOpenSubscriptions,
                    onStartTrial = onStartTrial
                )
            }

            // Editable profile & metrics
            StitchCard {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Objectif & Mensurations", style = MaterialTheme.typography.headlineSmall)

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Prénom") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        GoalType.entries.forEach { g ->
                            val selected = goal == g
                            Surface(
                                onClick = { goal = g },
                                shape = RoundedCornerShape(14.dp),
                                color = if (selected) sem.primarySoft else sem.subtleSurface,
                                border = BorderStroke(
                                    if (selected) 2.dp else 1.dp,
                                    if (selected) MaterialTheme.colorScheme.primary else sem.cardBorder
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(g.label, style = MaterialTheme.typography.titleSmall)
                                        Text(g.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    if (selected) {
                                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = sem.primaryDeep)
                                    }
                                }
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = weightText,
                            onValueChange = { weightText = it.filter { c -> c.isDigit() || c == '.' } },
                            label = { Text("Poids (kg)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = heightText,
                            onValueChange = { heightText = it.filter { c -> c.isDigit() } },
                            label = { Text("Taille (cm)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = ageText,
                            onValueChange = { ageText = it.filter { c -> c.isDigit() } },
                            label = { Text("Âge") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(0.8f)
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Gender.entries.forEach { g ->
                            FilterChip(
                                selected = gender == g,
                                onClick = { gender = g },
                                label = { Text(g.label) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        ActivityLevel.entries.forEach { level ->
                            FilterChip(
                                selected = activity == level,
                                onClick = { activity = level },
                                label = { Text(level.label) }
                            )
                        }
                    }

                    Button(
                        onClick = {
                            onSaveProfile(
                                name.ifBlank { "Chef" },
                                goal,
                                weightText.toFloatOrNull() ?: prefs.weightKg,
                                heightText.toFloatOrNull() ?: prefs.heightCm,
                                ageText.toIntOrNull() ?: prefs.age,
                                gender,
                                activity
                            )
                        },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("profile_save_button")
                    ) {
                        Text("Enregistrer mon profil", fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Notifications & theme
            StitchCard {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Préférences & Alertes", style = MaterialTheme.typography.headlineSmall)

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
                            Icon(Icons.Rounded.NotificationsActive, contentDescription = null, tint = sem.warning)
                            Column {
                                Text("Rappels de péremption", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = String.format("Chaque jour à %02dh%02d", prefs.reminderHour, prefs.reminderMinute),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = prefs.notificationsEnabled,
                            onCheckedChange = { enable ->
                                if (enable) {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                                    ) {
                                        notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    } else {
                                        onUpdateNotifications(true, prefs.reminderHour, prefs.reminderMinute)
                                    }
                                } else {
                                    onUpdateNotifications(false, prefs.reminderHour, prefs.reminderMinute)
                                }
                            },
                            modifier = Modifier.testTag("profile_notifications_switch")
                        )
                    }

                    OutlinedButton(
                        onClick = { showTimePicker = true },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(String.format("Choisir l'heure du rappel (%02dh%02d)", prefs.reminderHour, prefs.reminderMinute))
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Rounded.DarkMode, contentDescription = null, tint = sem.protein)
                            Text("Mode sombre", style = MaterialTheme.typography.titleSmall)
                        }
                        Switch(
                            checked = prefs.darkMode,
                            onCheckedChange = onToggleDarkMode,
                            modifier = Modifier.testTag("profile_dark_mode_switch")
                        )
                    }
                }
            }

            // Account & Sign Out
            StitchCard {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Compte & Sécurité", style = MaterialTheme.typography.headlineSmall)
                    Text(
                        text = if (!state.accountEmail.isNullOrBlank()) {
                            "Connecté avec ${state.accountEmail}. Vos données sont isolées dans votre espace privé."
                        } else {
                            "Vos données sont isolées et synchronisées dans votre espace privé."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedButton(
                        onClick = onSignOut,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, sem.danger),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = sem.danger),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("profile_sign_out_button")
                    ) {
                        Icon(
                            Icons.AutoMirrored.Rounded.Logout,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Se déconnecter", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }

    if (showTimePicker) {
        val pickerState = rememberTimePickerState(
            initialHour = prefs.reminderHour,
            initialMinute = prefs.reminderMinute,
            is24Hour = true
        )
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            title = { Text("Heure du rappel quotidien") },
            text = { TimePicker(state = pickerState) },
            confirmButton = {
                TextButton(onClick = {
                    onUpdateNotifications(prefs.notificationsEnabled, pickerState.hour, pickerState.minute)
                    showTimePicker = false
                }) { Text("Valider") }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) { Text("Annuler") }
            }
        )
    }
}
