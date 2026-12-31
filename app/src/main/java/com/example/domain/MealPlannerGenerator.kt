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
        userGoal: GoalType
    ): List<MealPlanEntity> {
        if (recipes.isEmpty()) return emptyList()

        val simulatedStock = fridgeItems
            .filter { it.status == ItemStatus.AVAILABLE }
            .toMutableList()
        val usageCount = mutableMapOf<String, Int>()
        val result = mutableListOf<MealPlanEntity>()
        var lastRecipeId: String? = null

        for (dayOffset in 0L..6L) {
            val day = startEpochDay + dayOffset
            for (mealType in listOf(MealType.LUNCH, MealType.DINNER)) {
                val ranked = recipes
                    .map { SuggestionEngine.calculateMatch(it, simulatedStock, userGoal) }
                    .sortedByDescending { match ->
                        val repeatPenalty = (usageCount[match.recipe.id] ?: 0) * 45
                        val consecutivePenalty = if (match.recipe.id == lastRecipeId) 100 else 0
                        match.totalScore - repeatPenalty - consecutivePenalty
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

                // Simulate stock consumption so upcoming slots diversify naturally
                for (req in picked.ingredients.filter { !it.isOptional }) {
                    val idx = simulatedStock.indexOfFirst { SuggestionEngine.matches(it, req) }
                    if (idx >= 0) {
                        val current = simulatedStock[idx]
                        if (current.unit == req.unit) {
                            val remaining = current.quantity - req.quantity
                            if (remaining <= 0.0) {
                                simulatedStock.removeAt(idx)
                            } else {
                                simulatedStock[idx] = current.copy(quantity = remaining)
                            }
                        } else {
                            simulatedStock.removeAt(idx)
                        }
                    }
                }
            }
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
