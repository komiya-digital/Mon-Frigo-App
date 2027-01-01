package com.example.domain

import com.example.data.model.CuisineRegion
import com.example.data.model.FridgeItem
import com.example.data.model.GoalType
import com.example.data.model.ItemStatus
import com.example.data.model.MissingIngredient
import com.example.data.model.RecipeBudget
import com.example.data.model.RecipeFilter
import com.example.data.model.RecipeIngredient
import com.example.data.model.RecipeMatchResult
import com.example.data.model.RecipeWithIngredients
import com.example.data.model.RecommendationTier
import kotlin.math.min
import kotlin.math.roundToInt

/**
 * Multi-factor recommendation engine scoring recipes by:
 * 1) Real available stock quantities (full vs partial vs missing)
 * 2) Expiration date urgency (anti-waste priority)
 * 3) Nutritional goal alignment (muscle gain, weight loss, maintenance)
 * 4) Budget tier preference
 * 5) Preparation/cooking time
 * 6) Recent meal history anti-repetition penalty
 */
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

    /**
     * Returns the total available quantity matching [req] using exact same-unit stock when possible.
     * Falls back to treating a different-unit match as full coverage only if no same-unit entry exists.
     */
    fun availableQuantityFor(available: List<FridgeItem>, req: RecipeIngredient): Pair<Double, Boolean> {
        val matchingItems = available.filter { matches(it, req) }
        if (matchingItems.isEmpty()) return 0.0 to false
        val sameUnitItems = matchingItems.filter { it.unit == req.unit }
        return if (sameUnitItems.isNotEmpty()) {
            sameUnitItems.sumOf { it.quantity } to true
        } else {
            req.quantity to false
        }
    }

    fun calculateMatch(
        recipe: RecipeWithIngredients,
        fridgeItems: List<FridgeItem>,
        userGoal: GoalType,
        preferredBudget: RecipeBudget? = null,
        recentRecipeCounts: Map<String, Int> = emptyMap()
    ): RecipeMatchResult {
        val available = fridgeItems.filter { it.status == ItemStatus.AVAILABLE }
        val required = recipe.ingredients.filter { !it.isOptional }
        val totalRequired = required.size.coerceAtLeast(1)

        var fullMatchedCount = 0
        var partialCount = 0
        var weightedCoverage = 0.0
        var urgencyBonus = 0
        val urgentNames = mutableListOf<String>()
        val missing = mutableListOf<MissingIngredient>()

        for (req in required) {
            val matchingItems = available.filter { matches(it, req) }
            val (availableQty, exactUnit) = availableQuantityFor(available, req)

            if (matchingItems.isNotEmpty()) {
                val earliestDaysLeft = matchingItems.minOf { DateUtils.daysUntil(it.expirationDateEpochDay) }
                if (earliestDaysLeft <= 3) {
                    urgencyBonus += when {
                        earliestDaysLeft <= 0 -> 30
                        earliestDaysLeft <= 1 -> 24
                        earliestDaysLeft == 2 -> 18
                        else -> 12
                    }
                    urgentNames.add(matchingItems.minByOrNull { it.expirationDateEpochDay }!!.customName)
                }

                if (!exactUnit || availableQty + 0.01 >= req.quantity) {
                    fullMatchedCount++
                    weightedCoverage += 1.0
                } else {
                    partialCount++
                    val ratio = (availableQty / req.quantity.coerceAtLeast(0.01)).coerceIn(0.1, 0.85)
                    weightedCoverage += ratio
                    missing.add(
                        MissingIngredient(
                            ingredientId = req.ingredientId,
                            name = req.name,
                            quantity = (req.quantity - availableQty).coerceAtLeast(0.1),
                            unit = req.unit,
                            category = req.category,
                            availableQuantity = availableQty
                        )
                    )
                }
            } else {
                missing.add(
                    MissingIngredient(
                        ingredientId = req.ingredientId,
                        name = req.name,
                        quantity = req.quantity,
                        unit = req.unit,
                        category = req.category,
                        availableQuantity = 0.0
                    )
                )
            }
        }

        val matchPercentage = ((weightedCoverage / totalRequired.toDouble()) * 100.0).roundToInt().coerceIn(0, 100)

        val goalBonus = when (userGoal) {
            GoalType.MUSCLE_GAIN -> {
                (if (recipe.proteinPerServing >= 30.0) 16 else if (recipe.proteinPerServing >= 22.0) 8 else 0) +
                    (if (recipe.tags.contains("muscle_gain")) 8 else 0)
            }
            GoalType.WEIGHT_LOSS -> {
                (if (recipe.caloriesPerServing <= 420) 16 else if (recipe.caloriesPerServing <= 500) 8 else 0) +
                    (if (recipe.tags.contains("weight_loss")) 8 else 0)
            }
            GoalType.MAINTENANCE -> {
                (if (recipe.tags.contains("balanced")) 12 else 0) +
                    (if (recipe.caloriesPerServing in 380..620) 6 else 0)
            }
        }

        val budgetBonus = when {
            preferredBudget != null && recipe.budgetLevel == preferredBudget -> 18
            preferredBudget != null && recipe.budgetLevel.rank < preferredBudget.rank -> 10
            recipe.budgetLevel == RecipeBudget.LOW -> 8
            recipe.budgetLevel == RecipeBudget.MEDIUM -> 4
            else -> 0
        }

        val timeBonus = when {
            recipe.totalTimeMin <= 20 -> 10
            recipe.totalTimeMin <= 35 -> 5
            else -> 0
        }

        val recentCount = recentRecipeCounts[recipe.id] ?: 0
        val historyPenalty = min(recentCount * 24, 60)

        val tier = when {
            missing.isEmpty() -> RecommendationTier.READY_TO_COOK
            matchPercentage >= 55 || missing.size <= 2 -> RecommendationTier.ALMOST_READY
            else -> RecommendationTier.TO_DISCOVER
        }

        val totalScore = matchPercentage + urgencyBonus + goalBonus + budgetBonus + timeBonus - historyPenalty

        return RecipeMatchResult(
            recipe = recipe,
            matchPercentage = matchPercentage,
            matchedIngredientsCount = fullMatchedCount,
            partialIngredientsCount = partialCount,
            totalRequiredCount = totalRequired,
            missingIngredients = missing,
            missingCount = missing.size,
            tier = tier,
            urgencyBonus = urgencyBonus,
            budgetBonus = budgetBonus,
            timeBonus = timeBonus,
            historyPenalty = historyPenalty,
            hasUrgentItems = urgentNames.isNotEmpty(),
            urgentItemNames = urgentNames.distinct(),
            totalScore = totalScore
        )
    }

    fun rankRecipes(
        recipes: List<RecipeWithIngredients>,
        fridgeItems: List<FridgeItem>,
        userGoal: GoalType,
        filter: RecipeFilter,
        preferredBudget: RecipeBudget? = null,
        searchQuery: String = "",
        recentRecipeCounts: Map<String, Int> = emptyMap()
    ): List<RecipeMatchResult> {
        val query = searchQuery.trim().lowercase()
        return recipes
            .asSequence()
            .filter { recipe ->
                val matchesFilter = when (filter) {
                    RecipeFilter.ALL -> true
                    RecipeFilter.IVORIAN -> recipe.cuisineRegion == CuisineRegion.IVORIAN
                    RecipeFilter.WEST_AFRICAN -> recipe.cuisineRegion == CuisineRegion.WEST_AFRICAN ||
                        recipe.cuisineRegion == CuisineRegion.IVORIAN ||
                        recipe.cuisineRegion == CuisineRegion.AFRICAN
                    RecipeFilter.FUSION -> recipe.cuisineRegion == CuisineRegion.FUSION
                    RecipeFilter.MUSCLE_GAIN -> recipe.tags.contains("muscle_gain") || recipe.proteinPerServing >= 28.0
                    RecipeFilter.WEIGHT_LOSS -> recipe.tags.contains("weight_loss") || recipe.caloriesPerServing <= 460
                    RecipeFilter.QUICK -> recipe.totalTimeMin <= 25
                    RecipeFilter.VEGETARIAN -> recipe.tags.contains("vegetarian")
                    RecipeFilter.LOW_BUDGET -> recipe.budgetLevel == RecipeBudget.LOW
                }
                val matchesBudget = preferredBudget == null || recipe.budgetLevel.rank <= preferredBudget.rank
                val matchesSearch = query.isEmpty() ||
                    recipe.title.lowercase().contains(query) ||
                    recipe.origin.lowercase().contains(query) ||
                    recipe.description.lowercase().contains(query) ||
                    recipe.ingredients.any { it.name.lowercase().contains(query) }
                matchesFilter && matchesBudget && matchesSearch
            }
            .map {
                calculateMatch(
                    recipe = it,
                    fridgeItems = fridgeItems,
                    userGoal = userGoal,
                    preferredBudget = preferredBudget,
                    recentRecipeCounts = recentRecipeCounts
                )
            }
            .sortedWith(
                compareByDescending<RecipeMatchResult> { it.totalScore }
                    .thenByDescending { it.matchPercentage }
                    .thenBy { it.missingCount }
                    .thenBy { it.recipe.totalTimeMin }
            )
            .toList()
    }
}
