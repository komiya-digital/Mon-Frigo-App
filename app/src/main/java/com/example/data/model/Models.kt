package com.example.data.model

enum class GoalType(val label: String, val shortLabel: String, val description: String) {
    MUSCLE_GAIN(
        label = "Prise de muscle",
        shortLabel = "Muscle",
        description = "Riche en protéines (2g/kg), surplus calorique maîtrisé"
    ),
    WEIGHT_LOSS(
        label = "Perte de poids",
        shortLabel = "Léger",
        description = "Déficit calorique modéré, haute satiété & fibres"
    ),
    MAINTENANCE(
        label = "Maintien & Vitalité",
        shortLabel = "Équilibre",
        description = "Équilibre durable entre santé, énergie et plaisir"
    )
}

enum class ActivityLevel(val label: String, val multiplier: Double) {
    SEDENTARY("Sédentaire", 1.2),
    LIGHT("Légère", 1.375),
    MODERATE("Modérée", 1.55),
    ACTIVE("Active", 1.725),
    VERY_ACTIVE("Très active", 1.9)
}

enum class Gender(val label: String) {
    MALE("Homme"),
    FEMALE("Femme")
}

enum class StorageLocation(val label: String) {
    FRIDGE("Frigo"),
    PANTRY("Placards"),
    FREEZER("Congélateur")
}

enum class ItemStatus {
    AVAILABLE,
    CONSUMED,
    WASTED
}

enum class IngredientCategory(val label: String, val defaultLocation: StorageLocation, val order: Int) {
    LEGUMES("Légumes", StorageLocation.FRIDGE, 1),
    FRUITS("Fruits", StorageLocation.FRIDGE, 2),
    VIANDES("Viandes", StorageLocation.FRIDGE, 3),
    POISSONS("Poissons", StorageLocation.FRIDGE, 4),
    LAITIERS("Laitiers & Œufs", StorageLocation.FRIDGE, 5),
    FECULENTS("Féculents & Épicerie", StorageLocation.PANTRY, 6),
    CONDIMENTS("Condiments & Sauces", StorageLocation.PANTRY, 7),
    BOISSONS("Boissons", StorageLocation.FRIDGE, 8),
    AUTRES("Autres", StorageLocation.FRIDGE, 9)
}

enum class MeasurementUnit(val label: String, val short: String) {
    G("Grammes", "g"),
    ML("Millilitres", "ml"),
    PIECE("Pièce(s)", "pce"),
    CUILLERE("Cuillère(s)", "c.à.s")
}

enum class MealType(val label: String) {
    LUNCH("Déjeuner"),
    DINNER("Dîner")
}

enum class CuisineRegion(val label: String) {
    IVORIAN("Côte d'Ivoire"),
    WEST_AFRICAN("Afrique de l'Ouest"),
    AFRICAN("Afrique Centrale & Maghreb"),
    INTERNATIONAL("International"),
    FUSION("Fusion")
}

enum class RecipeStyle(val label: String) {
    TRADITIONAL("Traditionnel"),
    MODERN("Moderne"),
    HEALTHY("Healthy")
}

enum class RecipeBudget(val label: String, val shortLabel: String, val rank: Int) {
    LOW("Économique", "€", 1),
    MEDIUM("Moyen", "€€", 2),
    HIGH("Élevé", "€€€", 3)
}

enum class RecommendationTier(val label: String, val subtitle: String) {
    READY_TO_COOK("Prêts à cuisiner", "Tous les ingrédients disponibles en quantité suffisante"),
    ALMOST_READY("Presque prêts", "Seulement 1 à 2 ingrédients manquants ou incomplets"),
    TO_DISCOVER("À découvrir", "Inspirations variées pour élargir vos menus")
}

enum class RecipeFilter(val label: String) {
    ALL("Tous"),
    IVORIAN("Ivoirien"),
    WEST_AFRICAN("Ouest-africain"),
    FUSION("Fusion"),
    MUSCLE_GAIN("Muscle"),
    WEIGHT_LOSS("Léger (≤450)"),
    QUICK("Rapide (≤25m)"),
    VEGETARIAN("Végé"),
    LOW_BUDGET("Éco €")
}

enum class RecipeDifficulty(val label: String) {
    EASY("Facile"),
    MEDIUM("Moyen"),
    HARD("Avancé")
}

data class UserPreferences(
    val userName: String = "Chef",
    val goal: GoalType = GoalType.MUSCLE_GAIN,
    val weightKg: Float = 75f,
    val heightCm: Float = 175f,
    val age: Int = 28,
    val gender: Gender = Gender.MALE,
    val activityLevel: ActivityLevel = ActivityLevel.MODERATE,
    val notificationsEnabled: Boolean = false,
    val reminderHour: Int = 18,
    val reminderMinute: Int = 0,
    val darkMode: Boolean = false,
    val onboardingCompleted: Boolean = false
)

data class NutritionTargets(
    val calories: Int,
    val proteinsG: Int,
    val carbsG: Int,
    val fatsG: Int
)

data class RecipeIngredient(
    val ingredientId: String,
    val name: String,
    val quantity: Double,
    val unit: MeasurementUnit,
    val isOptional: Boolean,
    val category: IngredientCategory
)

data class RecipeWithIngredients(
    val id: String,
    val title: String,
    val description: String,
    val prepTimeMin: Int,
    val cookTimeMin: Int,
    val servings: Int,
    val difficulty: RecipeDifficulty,
    val instructions: List<String>,
    val tags: List<String>,
    val totalCalories: Double,
    val totalProtein: Double,
    val totalCarbs: Double,
    val totalFat: Double,
    val imageKey: String,
    val origin: String = "International",
    val cuisineRegion: CuisineRegion = CuisineRegion.INTERNATIONAL,
    val style: RecipeStyle = RecipeStyle.MODERN,
    val budgetLevel: RecipeBudget = RecipeBudget.MEDIUM,
    val imageUrl: String? = null,
    val ingredients: List<RecipeIngredient>
) {
    val totalTimeMin: Int get() = prepTimeMin + cookTimeMin
    val caloriesPerServing: Int get() = (totalCalories / servings.coerceAtLeast(1)).toInt()
    val proteinPerServing: Double get() = totalProtein / servings.coerceAtLeast(1)
    val carbsPerServing: Double get() = totalCarbs / servings.coerceAtLeast(1)
    val fatPerServing: Double get() = totalFat / servings.coerceAtLeast(1)
}

data class MissingIngredient(
    val ingredientId: String,
    val name: String,
    val quantity: Double,
    val unit: MeasurementUnit,
    val category: IngredientCategory,
    val availableQuantity: Double = 0.0
) {
    val isPartial: Boolean get() = availableQuantity > 0.0
}

data class RecipeMatchResult(
    val recipe: RecipeWithIngredients,
    val matchPercentage: Int,
    val matchedIngredientsCount: Int,
    val partialIngredientsCount: Int = 0,
    val totalRequiredCount: Int,
    val missingIngredients: List<MissingIngredient>,
    val missingCount: Int = missingIngredients.size,
    val tier: RecommendationTier = RecommendationTier.TO_DISCOVER,
    val urgencyBonus: Int,
    val budgetBonus: Int = 0,
    val timeBonus: Int = 0,
    val historyPenalty: Int = 0,
    val hasUrgentItems: Boolean,
    val urgentItemNames: List<String>,
    val totalScore: Int
)

data class IngredientEntityModel(
    val id: String,
    val name: String,
    val category: IngredientCategory,
    val defaultUnit: MeasurementUnit,
    val caloriesPer100g: Double,
    val proteinsPer100g: Double,
    val carbsPer100g: Double,
    val fatsPer100g: Double,
    val shelfLifeDaysDefault: Int,
    val source: String = "CIQUAL/USDA/FAO",
    val prepState: String = "RAW"
) {
    val prepStateLabel: String
        get() = when (prepState) {
            "COOKED" -> "Cuit"
            "DRY" -> "Sec"
            "PROCESSED" -> "Transformé"
            else -> "Cru"
        }
}

data class FridgeItem(
    val id: String,
    val ingredientId: String?,
    val customName: String,
    val quantity: Double,
    val unit: MeasurementUnit,
    val location: StorageLocation,
    val addedDateEpochDay: Long,
    val expirationDateEpochDay: Long,
    val status: ItemStatus
)

data class ShoppingItem(
    val id: String,
    val ingredientId: String?,
    val customName: String,
    val quantity: Double,
    val unit: MeasurementUnit,
    val category: IngredientCategory,
    val isBought: Boolean,
    val sourceRecipeId: String?
)

data class PlannedMeal(
    val id: String,
    val planDateEpochDay: Long,
    val mealType: MealType,
    val recipeId: String,
    val servings: Int,
    val isCompleted: Boolean,
    val recipe: RecipeWithIngredients?
)

data class DailyNutritionSummary(
    val calories: Int,
    val proteinsG: Double,
    val carbsG: Double,
    val fatsG: Double,
    val mealsCount: Int
)

fun formatQuantity(quantity: Double): String {
    return if (quantity % 1.0 == 0.0) {
        quantity.toInt().toString()
    } else {
        String.format(java.util.Locale.FRENCH, "%.1f", quantity)
    }
}
