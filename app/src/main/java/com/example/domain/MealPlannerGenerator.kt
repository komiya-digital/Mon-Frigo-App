package com.example.domain

import com.example.data.local.MealPlanEntity
import com.example.data.model.FridgeItem
import com.example.data.model.GoalType
import com.example.data.model.ItemStatus
import com.example.data.model.MealType
import com.example.data.model.MissingIngredient
import com.example.data.model.PlannedMeal
import com.example.data.model.RecipeWithIngredients

object MealPlannerGenerator {

    /**
     * Generates a 7-day anti-waste meal plan (lunch & dinner) prioritizing urgent items and user goal
     * while avoiding immediate back-to-back repeats.
     */
    fun generateSevenDayPlan(
        startEpochDay: Long,
        recipes: List<RecipeWithIngredients>,
        fridgeItems: List<FridgeItem>,
        userGoal: GoalType,
        recentRecipeCounts: Map<String, Int> = emptyMap()
    ): List<MealPlanEntity> {
        if (recipes.isEmpty()) return emptyList()

        val simulatedStock = fridgeItems
            .filter { it.status == ItemStatus.AVAILABLE }
            .toMutableList()
        val usageCount = mutableMapOf<String, Int>()
        val result = mutableListOf<MealPlanEntity>()
        var lastRecipeId: String? = null
        var lastOrigin: String? = null
        var lastDayRecipeIds: Set<String> = emptySet()

        for (dayOffset in 0L..6L) {
            val day = startEpochDay + dayOffset
            val todayPicked = mutableSetOf<String>()
            for (mealType in listOf(MealType.LUNCH, MealType.DINNER)) {
                val ranked = recipes
                    .map {
                        SuggestionEngine.calculateMatch(
                            recipe = it,
                            fridgeItems = simulatedStock,
                            userGoal = userGoal,
                            recentRecipeCounts = recentRecipeCounts
                        )
                    }
                    .sortedByDescending { match ->
                        val weekRepeatPenalty = (usageCount[match.recipe.id] ?: 0) * 90
                        val consecutivePenalty = if (match.recipe.id == lastRecipeId) 240 else 0
                        val sameDayPenalty = if (match.recipe.id in lastDayRecipeIds) 70 else 0
                        val sameOriginPenalty = if (match.recipe.origin == lastOrigin) 16 else 0
                        // Strongly favor recipes that actually fit remaining stock quantities
                        val stockFitBonus = when {
                            match.missingIngredients.isEmpty() -> 25
                            match.partialIngredientsCount == 0 && match.missingCount <= 2 -> 10
                            else -> 0
                        }
                        match.totalScore + stockFitBonus - weekRepeatPenalty - consecutivePenalty - sameDayPenalty - sameOriginPenalty
                    }

                val picked = ranked.first().recipe
                result.add(
                    MealPlanEntity(
                        planDateEpochDay = day,
                        mealType = mealType.name,
                        recipeId = picked.id,
                        servings = 1,
                        isCompleted = false
                    )
                )
                usageCount[picked.id] = (usageCount[picked.id] ?: 0) + 1
                lastRecipeId = picked.id
                lastOrigin = picked.origin
                todayPicked.add(picked.id)

                // Simulate exact stock consumption so upcoming slots respect available quantities
                for (req in picked.ingredients.filter { !it.isOptional }) {
                    var remainingToDeduct = req.quantity
                    val matchingIndices = simulatedStock.indices.filter {
                        SuggestionEngine.matches(simulatedStock[it], req)
                    }.sortedBy { simulatedStock[it].expirationDateEpochDay }

                    val toRemove = mutableListOf<Int>()
                    for (idx in matchingIndices) {
                        if (remainingToDeduct <= 0.0) break
                        val current = simulatedStock[idx]
                        if (current.unit == req.unit) {
                            val deducted = minOf(current.quantity, remainingToDeduct)
                            val left = current.quantity - deducted
                            remainingToDeduct -= deducted
                            if (left <= 0.01) {
                                toRemove.add(idx)
                            } else {
                                simulatedStock[idx] = current.copy(quantity = left)
                            }
                        } else {
                            toRemove.add(idx)
                            remainingToDeduct = 0.0
                        }
                    }
                    toRemove.sortedDescending().forEach { simulatedStock.removeAt(it) }
                }
            }
            lastDayRecipeIds = todayPicked
        }
        return result
    }

    /**
     * Computes aggregated missing ingredients for all uncompleted planned meals vs available fridge stock.
     */
    fun computeMissingIngredientsForPlan(
        plannedMeals: List<PlannedMeal>,
        fridgeItems: List<FridgeItem>
    ): List<MissingIngredient> {
        val available = fridgeItems.filter { it.status == ItemStatus.AVAILABLE }
        val needed = mutableMapOf<String, MissingIngredient>()

        for (meal in plannedMeals) {
            if (meal.isCompleted) continue
            val recipe = meal.recipe ?: continue
            val scale = meal.servings.toDouble() / recipe.servings.coerceAtLeast(1).toDouble()

            for (req in recipe.ingredients) {
                if (req.isOptional) continue
                val key = "${req.ingredientId}_${req.unit.name}"
                val existing = needed[key]
                val qty = req.quantity * scale
                if (existing != null) {
                    needed[key] = existing.copy(quantity = existing.quantity + qty)
                } else {
                    needed[key] = MissingIngredient(
                        ingredientId = req.ingredientId,
                        name = req.name,
                        quantity = qty,
                        unit = req.unit,
                        category = req.category
                    )
                }
            }
        }

        val missing = mutableListOf<MissingIngredient>()
        for ((_, req) in needed) {
            val stockMatch = available.filter {
                (!it.ingredientId.isNullOrBlank() && it.ingredientId == req.ingredientId) ||
                    it.customName.equals(req.name, ignoreCase = true)
            }
            if (stockMatch.isEmpty()) {
                missing.add(req)
            } else {
                val sameUnitStock = stockMatch
                    .filter { it.unit == req.unit }
                    .sumOf { it.quantity }
                if (sameUnitStock > 0.0 && sameUnitStock < req.quantity) {
                    missing.add(req.copy(quantity = req.quantity - sameUnitStock))
                }
            }
        }
        return missing.sortedBy { it.category.order }
    }
}
