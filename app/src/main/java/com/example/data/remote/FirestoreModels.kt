package com.example.data.remote

import androidx.annotation.Keep
import com.example.data.model.ActivityLevel
import com.example.data.model.FridgeItem
import com.example.data.model.Gender
import com.example.data.model.GoalType
import com.example.data.model.IngredientCategory
import com.example.data.model.ItemStatus
import com.example.data.model.MealType
import com.example.data.model.MeasurementUnit
import com.example.data.model.PlannedMeal
import com.example.data.model.RecipeWithIngredients
import com.example.data.model.ShoppingItem
import com.example.data.model.StorageLocation
import com.example.data.model.UserPreferences
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class UserProfileDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Chef",
    val email: String? = null,
    val goal: String = GoalType.MAINTENANCE.name,
    val weightKg: Double = 70.0,
    val heightCm: Double = 172.0,
    val age: Long = 28L,
    val gender: String = Gender.MALE.name,
    val activityLevel: String = ActivityLevel.MODERATE.name,
    val notificationsEnabled: Boolean = false,
    val reminderHour: Long = 18L,
    val reminderMinute: Long = 0L,
    val darkMode: Boolean = false,
    val onboardingCompleted: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toUserPreferences(): UserPreferences = UserPreferences(
        userName = displayName.ifBlank { "Chef" },
        goal = safeEnum(goal, GoalType.MAINTENANCE),
        weightKg = weightKg.toFloat().coerceIn(20f, 350f),
        heightCm = heightCm.toFloat().coerceIn(80f, 260f),
        age = age.toInt().coerceIn(10, 120),
        gender = safeEnum(gender, Gender.MALE),
        activityLevel = safeEnum(activityLevel, ActivityLevel.MODERATE),
        notificationsEnabled = notificationsEnabled,
        reminderHour = reminderHour.toInt().coerceIn(0, 23),
        reminderMinute = reminderMinute.toInt().coerceIn(0, 59),
        darkMode = darkMode,
        onboardingCompleted = onboardingCompleted
    )
}

@Keep
@IgnoreExtraProperties
data class FridgeItemDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val ingredientId: String? = null,
    val customName: String = "",
    val quantity: Double = 1.0,
    val unit: String = MeasurementUnit.PIECE.name,
    val location: String = StorageLocation.FRIDGE.name,
    val addedDateEpochDay: Long = 20000L,
    val expirationDateEpochDay: Long = 20007L,
    val status: String = ItemStatus.AVAILABLE.name,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toDomain(): FridgeItem = FridgeItem(
        id = id,
        ingredientId = ingredientId,
        customName = customName,
        quantity = quantity,
        unit = safeEnum(unit, MeasurementUnit.PIECE),
        location = safeEnum(location, StorageLocation.FRIDGE),
        addedDateEpochDay = addedDateEpochDay,
        expirationDateEpochDay = expirationDateEpochDay,
        status = safeEnum(status, ItemStatus.AVAILABLE)
    )
}

@Keep
@IgnoreExtraProperties
data class ShoppingItemDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val ingredientId: String? = null,
    val customName: String = "",
    val quantity: Double = 1.0,
    val unit: String = MeasurementUnit.PIECE.name,
    val category: String = IngredientCategory.AUTRES.name,
    val bought: Boolean = false,
    val sourceRecipeId: String? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toDomain(): ShoppingItem = ShoppingItem(
        id = id,
        ingredientId = ingredientId,
        customName = customName,
        quantity = quantity,
        unit = safeEnum(unit, MeasurementUnit.PIECE),
        category = safeEnum(category, IngredientCategory.AUTRES),
        isBought = bought,
        sourceRecipeId = sourceRecipeId
    )
}

@Keep
@IgnoreExtraProperties
data class MealPlanDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val planDateEpochDay: Long = 20000L,
    val mealType: String = MealType.LUNCH.name,
    val recipeId: String = "",
    val servings: Long = 1L,
    val completed: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toDomain(recipe: RecipeWithIngredients?): PlannedMeal = PlannedMeal(
        id = id,
        planDateEpochDay = planDateEpochDay,
        mealType = safeEnum(mealType, MealType.LUNCH),
        recipeId = recipeId,
        servings = servings.toInt().coerceIn(1, 20),
        isCompleted = completed,
        recipe = recipe
    )
}

@Keep
@IgnoreExtraProperties
data class MealLogDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val recipeId: String? = null,
    val title: String = "",
    val logDateEpochDay: Long = 20000L,
    val calories: Long = 0L,
    val proteinsG: Double = 0.0,
    val carbsG: Double = 0.0,
    val fatsG: Double = 0.0,
    val rescuedUrgentCount: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

inline fun <reified T : Enum<T>> safeEnum(raw: String, fallback: T): T {
    return enumValues<T>().firstOrNull { it.name == raw } ?: fallback
}
