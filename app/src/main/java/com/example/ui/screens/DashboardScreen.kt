package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.Kitchen
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Badge
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.FridgeItem
import com.example.data.model.RecipeWithIngredients
import com.example.data.model.StorageLocation
import com.example.ui.MonFrigoUiState
import com.example.ui.components.CalorieDial
import com.example.ui.components.ExpiryBadge
import com.example.ui.components.MatchBar
import com.example.ui.components.RecipePhoto
import com.example.ui.components.SectionHeader
import com.example.ui.components.StitchCard
import com.example.ui.components.locationColor
import com.example.ui.theme.MonFrigoTheme
import kotlin.math.max

@Composable
fun DashboardScreen(
    state: MonFrigoUiState,
    isAdmin: Boolean = false,
    onOpenAdmin: () -> Unit = {},
    onOpenProfile: () -> Unit,
    onNavigateInventory: () -> Unit,
    onNavigateRecipes: () -> Unit,
    onNavigatePlanner: () -> Unit,
    onNavigateShopping: () -> Unit,
    onOpenRecipe: (RecipeWithIngredients) -> Unit,
    modifier: Modifier = Modifier
) {
    val sem = MonFrigoTheme.semantic
    val remainingCalories = max(state.nutritionTargets.calories - state.todayNutrition.calories, 0)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Greeting header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Bonjour ${state.preferences.userName}",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Objectif : ${state.preferences.goal.label}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isAdmin) {
                        Surface(
                            onClick = onOpenAdmin,
                            shape = CircleShape,
                            color = sem.proteinSoft,
                            modifier = Modifier.size(48.dp).testTag("dashboard_admin_button")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.AdminPanelSettings,
                                    contentDescription = "Espace Administrateur",
                                    tint = sem.protein,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                    Surface(
                        onClick = onOpenProfile,
                        shape = CircleShape,
                        color = sem.primarySoft,
                        modifier = Modifier.size(48.dp).testTag("dashboard_profile_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Person,
                                contentDescription = "Ouvrir le profil",
                                tint = sem.primaryDeep,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            }
        }

        // Dynamic KPI row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricTile(
                    value = state.availableFridgeItems.size.toString(),
                    label = "En stock",
                    accentColor = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateInventory
                )
                MetricTile(
                    value = state.urgentFridgeItems.size.toString(),
                    label = "Urgents",
                    accentColor = if (state.urgentFridgeItems.isNotEmpty()) sem.danger else MaterialTheme.colorScheme.onSurface,
                    borderColor = if (state.urgentFridgeItems.isNotEmpty()) sem.danger else sem.cardBorder,
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateInventory
                )
                MetricTile(
                    value = state.recipes.size.toString(),
                    label = "Recettes",
                    accentColor = sem.primaryDeep,
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateRecipes
                )
            }
        }

        // Real dynamic Calorie & Anti-waste dial card
        item {
            StitchCard(onClick = onOpenProfile) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    CalorieDial(
                        currentCalories = state.todayNutrition.calories,
                        targetCalories = state.nutritionTargets.calories,
                        antiWasteScore = state.antiWasteScorePercent,
                        size = 138.dp
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Suivi du jour",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = if (state.todayNutrition.mealsCount == 0) {
                                "Cuisinez un plat pour enregistrer vos calories (${remainingCalories} kcal cibles)."
                            } else {
                                "$remainingCalories kcal restantes · ${state.todayNutrition.mealsCount} repas validé(s)."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Eco,
                                contentDescription = null,
                                tint = sem.primaryDeep,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Score anti-gaspi : ${state.antiWasteScorePercent}%",
                                style = MaterialTheme.typography.labelMedium,
                                color = sem.primaryDeep
                            )
                        }
                    }
                }
            }
        }

        // Urgent items horizontal carousel
        if (state.urgentFridgeItems.isNotEmpty()) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionHeader(
                        title = "À consommer vite",
                        actionLabel = "Voir tout",
                        onActionClick = onNavigateInventory
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(end = 4.dp)
                    ) {
                        items(state.urgentFridgeItems, key = { it.id }) { item ->
                            UrgentItemCard(item = item, onClick = onNavigateInventory)
                        }
                    }
                }
            }
        }

        // Featured Plat du jour (REAL matchPercentage!)
        state.platDuJour?.let { featured ->
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionHeader(
                        title = "Plat du jour anti-gaspi",
                        actionLabel = "Recettes",
                        onActionClick = onNavigateRecipes
                    )
                    StitchCard(
                        onClick = { onOpenRecipe(featured.recipe) },
                        modifier = Modifier.fillMaxWidth().testTag("dashboard_featured_recipe")
                    ) {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            RecipePhoto(
                                imageKey = featured.recipe.imageKey,
                                imageUrl = featured.recipe.imageUrl,
                                contentDescription = featured.recipe.title,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(16f / 9f)
                            )
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.55f))
                                        )
                                    )
                            )
                            Row(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = MaterialTheme.colorScheme.primary
                                ) {
                                    Text(
                                        text = "${featured.matchPercentage}% MATCH",
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onPrimary
                                    )
                                }
                                if (featured.hasUrgentItems) {
                                    Surface(
                                        shape = RoundedCornerShape(999.dp),
                                        color = sem.warning
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(
                                                Icons.Rounded.WarningAmber,
                                                contentDescription = null,
                                                tint = Color.White,
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Text(
                                                text = "ANTI-GASPI",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White
                                            )
                                        }
                                    }
                                }
                            }
                            Text(
                                text = featured.recipe.title,
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color.White,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(14.dp)
                            )
                        }
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = featured.recipe.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            MatchBar(percentage = featured.matchPercentage)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                MetaChip(Icons.Rounded.Schedule, "${featured.recipe.totalTimeMin} min")
                                MetaChip(Icons.Rounded.Restaurant, "${featured.recipe.caloriesPerServing} kcal")
                                Text(
                                    text = "${featured.recipe.proteinPerServing.toInt()}g prot.",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = sem.protein
                                )
                            }
                        }
                    }
                }
            }
        }

        // Quick actions
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Accès rapides",
                    style = MaterialTheme.typography.headlineSmall
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickActionTile("Stock", Icons.Rounded.Kitchen, sem.fat, sem.fatSoft, null, onNavigateInventory, Modifier.weight(1f))
                    QuickActionTile("Planning", Icons.Rounded.CalendarMonth, sem.protein, sem.proteinSoft, null, onNavigatePlanner, Modifier.weight(1f))
                    QuickActionTile(
                        "Courses",
                        Icons.Rounded.ShoppingCart,
                        sem.warning,
                        sem.warningSoft,
                        state.pendingShoppingCount.takeIf { it > 0 },
                        onNavigateShopping,
                        Modifier.weight(1f)
                    )
                    QuickActionTile("Recettes", Icons.Rounded.Eco, sem.primaryDeep, sem.primarySoft, null, onNavigateRecipes, Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun MetricTile(
    value: String,
    label: String,
    accentColor: Color,
    borderColor: Color = MonFrigoTheme.semantic.cardBorder,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    StitchCard(
        modifier = modifier,
        borderColor = borderColor,
        onClick = onClick
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineLarge,
                color = accentColor,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun UrgentItemCard(
    item: FridgeItem,
    onClick: () -> Unit
) {
    val locColor = locationColor(item.location)
    val icon = when (item.location) {
        StorageLocation.FRIDGE -> Icons.Rounded.Kitchen
        StorageLocation.FREEZER -> Icons.Rounded.AcUnit
        StorageLocation.PANTRY -> Icons.Rounded.Inventory2
    }
    StitchCard(
        modifier = Modifier.width(142.dp),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(locColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = item.location.label, tint = locColor, modifier = Modifier.size(20.dp))
            }
            Text(
                text = item.customName,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            ExpiryBadge(expirationEpochDay = item.expirationDateEpochDay)
        }
    }
}

@Composable
private fun MetaChip(icon: ImageVector, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(15.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun QuickActionTile(
    label: String,
    icon: ImageVector,
    tint: Color,
    bg: Color,
    badgeCount: Int?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        color = Color.Transparent,
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(bg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(24.dp))
                }
                if (badgeCount != null) {
                    Badge(
                        modifier = Modifier.align(Alignment.TopEnd),
                        containerColor = MonFrigoTheme.semantic.danger
                    ) {
                        Text(badgeCount.toString())
                    }
                }
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 1
            )
        }
    }
}
