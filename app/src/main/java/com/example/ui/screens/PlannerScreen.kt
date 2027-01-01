package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AddShoppingCart
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.MealType
import com.example.data.model.PlannedMeal
import com.example.data.model.RecipeWithIngredients
import com.example.domain.DateUtils
import com.example.ui.MonFrigoUiState
import com.example.ui.components.PremiumGateCard
import com.example.ui.components.RecipePhoto
import com.example.ui.components.StitchCard
import com.example.ui.theme.MonFrigoTheme

@Composable
fun PlannerScreen(
    state: MonFrigoUiState,
    isPremium: Boolean,
    canStartTrial: Boolean,
    onOpenSubscriptions: () -> Unit,
    onStartTrial: () -> Unit,
    onSelectDay: (Long) -> Unit,
    onGeneratePlan: () -> Unit,
    onAddMissingToShopping: () -> Unit,
    onAssignMeal: (Long, MealType, RecipeWithIngredients) -> Unit,
    onToggleCompleted: (PlannedMeal) -> Unit,
    onRemoveMeal: (PlannedMeal) -> Unit,
    onOpenRecipe: (RecipeWithIngredients) -> Unit,
    modifier: Modifier = Modifier
) {
    val sem = MonFrigoTheme.semantic
    val days = remember(state.weekStartEpochDay) {
        (0L..6L).map { state.weekStartEpochDay + it }
    }
    var pickerMealType by remember { mutableStateOf<MealType?>(null) }

    val mealsForDay = remember(state.weeklyMeals, state.selectedPlanEpochDay) {
        state.weeklyMeals.filter { it.planDateEpochDay == state.selectedPlanEpochDay }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Planning Hebdo", style = MaterialTheme.typography.headlineLarge)
                Text(
                    "Organisez vos 7 prochains jours en priorité anti-gaspi.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (!isPremium) {
            item {
                PremiumGateCard(
                    title = "Planning hebdomadaire automatique",
                    description = "Générez automatiquement 7 jours de repas variés adaptés à votre stock et à vos objectifs avec Premium.",
                    canStartTrial = canStartTrial,
                    onOpenSubscriptions = onOpenSubscriptions,
                    onStartTrial = onStartTrial
                )
            }
        }

        // Magic anti-waste generator + weekly shopping buttons
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = if (isPremium) onGeneratePlan else onOpenSubscriptions,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1.3f).height(50.dp).testTag("planner_generate_button")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (isPremium) "Générer 7j" else "Premium", fontWeight = FontWeight.Bold)
                }
                OutlinedButton(
                    onClick = onAddMissingToShopping,
                    enabled = state.weeklyMeals.isNotEmpty(),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1f).height(50.dp).testTag("planner_shopping_button")
                ) {
                    Icon(Icons.Rounded.AddShoppingCart, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Courses")
                }
            }
        }

        // 7-day horizontal strip
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(days) { day ->
                    val selected = day == state.selectedPlanEpochDay
                    val count = state.weeklyMeals.count { it.planDateEpochDay == day }
                    Surface(
                        onClick = { onSelectDay(day) },
                        shape = RoundedCornerShape(16.dp),
                        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            1.dp,
                            if (selected) MaterialTheme.colorScheme.primary else sem.cardBorder
                        ),
                        modifier = Modifier.width(64.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = DateUtils.formatDayLabel(day),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = DateUtils.formatDayNumber(day),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                            )
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(
                                        when {
                                            count >= 2 -> if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary
                                            count == 1 -> if (selected) MaterialTheme.colorScheme.onPrimary else sem.warning
                                            else -> MaterialTheme.colorScheme.outlineVariant
                                        }
                                    )
                            )
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = DateUtils.formatFullDayTitle(state.selectedPlanEpochDay),
                style = MaterialTheme.typography.headlineSmall
            )
        }

        items(MealType.entries) { mealType ->
            val planned = mealsForDay.firstOrNull { it.mealType == mealType }
            MealSlotCard(
                mealType = mealType,
                planned = planned,
                onPickRecipe = { pickerMealType = mealType },
                onOpenRecipe = { planned?.recipe?.let(onOpenRecipe) },
                onToggleCompleted = { planned?.let(onToggleCompleted) },
                onRemove = { planned?.let(onRemoveMeal) }
            )
        }
    }

    pickerMealType?.let { mealType ->
        RecipePickerSheet(
            mealType = mealType,
            recipes = state.recipes,
            onDismiss = { pickerMealType = null },
            onSelect = { recipe ->
                onAssignMeal(state.selectedPlanEpochDay, mealType, recipe)
                pickerMealType = null
            }
        )
    }
}

@Composable
private fun MealSlotCard(
    mealType: MealType,
    planned: PlannedMeal?,
    onPickRecipe: () -> Unit,
    onOpenRecipe: () -> Unit,
    onToggleCompleted: () -> Unit,
    onRemove: () -> Unit
) {
    val sem = MonFrigoTheme.semantic
    val recipe = planned?.recipe

    StitchCard(
        onClick = if (recipe != null) onOpenRecipe else onPickRecipe,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = if (mealType == MealType.LUNCH) sem.warningSoft else sem.proteinSoft
                ) {
                    Text(
                        text = mealType.label.uppercase(),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (mealType == MealType.LUNCH) sem.warning else sem.protein
                    )
                }

                if (planned != null) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onToggleCompleted) {
                            Icon(
                                imageVector = if (planned.isCompleted) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                contentDescription = "Marquer comme cuisiné",
                                tint = if (planned.isCompleted) sem.primaryDeep else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = onRemove) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = "Retirer du planning",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            if (recipe == null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = null, tint = sem.primaryDeep)
                    Text(
                        text = "Choisir une recette pour le ${mealType.label.lowercase()}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = sem.primaryDeep,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    RecipePhoto(
                        imageKey = recipe.imageKey,
                        imageUrl = recipe.imageUrl,
                        contentDescription = recipe.title,
                        modifier = Modifier.size(64.dp).clip(RoundedCornerShape(14.dp))
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = recipe.title,
                            style = MaterialTheme.typography.titleSmall,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${recipe.totalTimeMin} min · ${recipe.caloriesPerServing} kcal · ${recipe.proteinPerServing.toInt()}g prot.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RecipePickerSheet(
    mealType: MealType,
    recipes: List<RecipeWithIngredients>,
    onDismiss: () -> Unit,
    onSelect: (RecipeWithIngredients) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 24.dp)
        ) {
            Text(
                text = "Choisir un ${mealType.label.lowercase()}",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            LazyColumn(
                modifier = Modifier.height(380.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(recipes, key = { it.id }) { recipe ->
                    StitchCard(onClick = { onSelect(recipe) }, modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            RecipePhoto(
                                imageKey = recipe.imageKey,
                                imageUrl = recipe.imageUrl,
                                contentDescription = recipe.title,
                                modifier = Modifier.size(52.dp).clip(RoundedCornerShape(12.dp))
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(recipe.title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(
                                    "${recipe.totalTimeMin} min · ${recipe.caloriesPerServing} kcal",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
