package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddShoppingCart
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.FridgeItem
import com.example.data.model.RecipeWithIngredients
import com.example.data.model.formatQuantity
import com.example.domain.SuggestionEngine
import com.example.ui.components.MacroGauge
import com.example.ui.components.RecipePhoto
import com.example.ui.theme.MonFrigoTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailSheet(
    recipe: RecipeWithIngredients,
    availableFridgeItems: List<FridgeItem>,
    onDismiss: () -> Unit,
    onAddMissingToShopping: () -> Unit,
    onStartStepCooking: () -> Unit,
    onCookNow: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val sem = MonFrigoTheme.semantic

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            RecipePhoto(
                imageKey = recipe.imageKey,
                imageUrl = recipe.imageUrl,
                contentDescription = recipe.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .clip(RoundedCornerShape(20.dp))
            )

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(shape = RoundedCornerShape(999.dp), color = sem.primarySoft) {
                        Text(
                            text = recipe.origin,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = sem.primaryDeep,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Surface(shape = RoundedCornerShape(999.dp), color = sem.subtleSurface) {
                        Text(
                            text = recipe.style.label,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Surface(shape = RoundedCornerShape(999.dp), color = sem.subtleSurface) {
                        Text(
                            text = "${recipe.budgetLevel.shortLabel} ${recipe.budgetLevel.label}",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Text(text = recipe.title, style = MaterialTheme.typography.headlineMedium)
                Text(
                    text = "${recipe.totalTimeMin} min · ${recipe.servings} portion(s) · ${recipe.difficulty.label}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = recipe.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = sem.subtleSurface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Apports par portion", style = MaterialTheme.typography.titleSmall)
                        Text(
                            "${recipe.caloriesPerServing} kcal",
                            style = MaterialTheme.typography.titleMedium,
                            color = sem.primaryDeep,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    MacroGauge(
                        proteinG = recipe.proteinPerServing,
                        carbsG = recipe.carbsPerServing,
                        fatG = recipe.fatPerServing
                    )
                }
            }

            // Ingredients with stock status
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Ingrédients", style = MaterialTheme.typography.headlineSmall)
                    TextButton(onClick = onAddMissingToShopping) {
                        Icon(Icons.Rounded.AddShoppingCart, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Manquants → Courses")
                    }
                }
                recipe.ingredients.forEach { ing ->
                    val (availableQty, exactUnit) = SuggestionEngine.availableQuantityFor(availableFridgeItems, ing)
                    val hasAny = availableFridgeItems.any { SuggestionEngine.matches(it, ing) }
                    val isSufficient = hasAny && (!exactUnit || availableQty + 0.01 >= ing.quantity)
                    val isPartial = hasAny && exactUnit && availableQty > 0.0 && availableQty + 0.01 < ing.quantity
                    val rowBg = when {
                        isSufficient -> sem.primarySoft.copy(alpha = 0.6f)
                        isPartial -> sem.warningSoft.copy(alpha = 0.7f)
                        else -> sem.subtleSurface
                    }
                    val badgeColor = if (isSufficient) sem.primaryDeep else sem.warning
                    val statusLabel = when {
                        isSufficient -> "En stock"
                        isPartial -> "Insuff. (${formatQuantity(availableQty)}/${formatQuantity(ing.quantity)})"
                        else -> "Manquant"
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(rowBg)
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = if (isSufficient) Icons.Rounded.CheckCircle else Icons.Rounded.ShoppingCart,
                            contentDescription = statusLabel,
                            tint = badgeColor,
                            modifier = Modifier.size(18.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = ing.name + if (ing.isOptional) " (opt.)" else "",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "${formatQuantity(ing.quantity)} ${ing.unit.short}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = statusLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = badgeColor
                        )
                    }
                }
            }

            // Steps preview
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Préparation", style = MaterialTheme.typography.headlineSmall)
                recipe.instructions.forEachIndexed { idx, step ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${idx + 1}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        Text(
                            text = step,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onStartStepCooking,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1f).height(52.dp).testTag("recipe_step_cooking_button")
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Pas-à-pas")
                }
                Button(
                    onClick = onCookNow,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1.2f).height(52.dp).testTag("recipe_cook_now_button")
                ) {
                    Icon(Icons.Rounded.Restaurant, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Cuisiner", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
