package com.example.domain

import com.example.data.model.FridgeItem
import com.example.data.model.GoalType
import com.example.data.model.ItemStatus
import com.example.data.model.MissingIngredient
import com.example.data.model.RecipeFilter
import com.example.data.model.RecipeIngredient
import com.example.data.model.RecipeMatchResult
import com.example.data.model.RecipeWithIngredients
import kotlin.math.roundToInt

object SuggestionEngine {

    fun matches(item: FridgeItem, req: RecipeIngredient): Boolean {
        if (!item.ingredientId.isNullOrBlank() && item.ingredientId == req.ingredientId) {
            return true
        }
        val itemName = item.customName.trim().lowercase()
        val reqName = req.name.trim().lowercase()
        return itemName.isNotEmpty() && reqName.isNotEmpty() &&
            (itemName.contains(reqName) || reqName.contains(itemName))
    }

    fun calculateMatch(
        recipe: RecipeWithIngredients,
        fridgeItems: List<FridgeItem>,
        userGoal: GoalType
    ): RecipeMatchResult {
        val available = fridgeItems.filter { it.status == ItemStatus.AVAILABLE }
        val required = recipe.ingredients.filter { !it.isOptional }
        val totalRequired = required.size.coerceAtLeast(1)

        var matchedCount = 0
        var urgencyBonus = 0
        val urgentNames = mutableListOf<String>()
        val missing = mutableListOf<MissingIngredient>()

        for (req in required) {
            val match = available.firstOrNull { matches(it, req) }
            if (match != null) {
                matchedCount++
                val daysLeft = DateUtils.daysUntil(match.expirationDateEpochDay)
                if (daysLeft <= 2) {
                    urgencyBonus += if (daysLeft <= 0) 30 else 20
                    urgentNames.add(match.customName)
                }
            } else {
                missing.add(
                    MissingIngredient(
                        ingredientId = req.ingredientId,
                        name = req.name,
                        quantity = req.quantity,
                        unit = req.unit,
                        category = req.category
                    )
                )
            }
        }

        val matchPercentage = ((matchedCount.toDouble() / totalRequired.toDouble()) * 100.0).roundToInt()

        val goalBonus = when (userGoal) {
            GoalType.MUSCLE_GAIN -> {
                (if (recipe.proteinPerServing >= 30.0) 15 else 0) +
                    (if (recipe.tags.contains("muscle_gain")) 10 else 0)
            }
            GoalType.WEIGHT_LOSS -> {
                (if (recipe.caloriesPerServing <= 450) 15 else 0) +
                    (if (recipe.tags.contains("weight_loss")) 10 else 0)
            }
            GoalType.MAINTENANCE -> {
                if (recipe.tags.contains("balanced")) 10 else 0
            }
        }

        return RecipeMatchResult(
            recipe = recipe,
            matchPercentage = matchPercentage,
            matchedIngredientsCount = matchedCount,
            totalRequiredCount = totalRequired,
            missingIngredients = missing,
            urgencyBonus = urgencyBonus,
            hasUrgentItems = urgentNames.isNotEmpty(),
            urgentItemNames = urgentNames.distinct(),
            totalScore = matchPercentage + urgencyBonus + goalBonus
        )
    }

    fun rankRecipes(
        recipes: List<RecipeWithIngredients>,
        fridgeItems: List<FridgeItem>,
        userGoal: GoalType,
        filter: RecipeFilter
    ): List<RecipeMatchResult> {
        return recipes
            .map { calculateMatch(it, fridgeItems, userGoal) }
            .filter { result ->
                val recipe = result.recipe
                when (filter) {
                    RecipeFilter.ALL -> true
                    RecipeFilter.MUSCLE_GAIN -> recipe.tags.contains("muscle_gain") || recipe.proteinPerServing >= 30.0
                    RecipeFilter.WEIGHT_LOSS -> recipe.tags.contains("weight_loss") || recipe.caloriesPerServing <= 450
                    RecipeFilter.QUICK -> recipe.totalTimeMin <= 20
                    RecipeFilter.VEGETARIAN -> recipe.tags.contains("vegetarian")
                }
            }
            .sortedWith(
                compareByDescending<RecipeMatchResult> { it.totalScore }
                    .thenByDescending { it.matchPercentage }
                    .thenBy { it.recipe.totalTimeMin }
            )
    }
}
