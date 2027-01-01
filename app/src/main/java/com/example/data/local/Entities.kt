package com.example.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "ingredients")
data class IngredientEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val defaultUnit: String,
    val caloriesPer100g: Double,
    val proteinsPer100g: Double,
    val carbsPer100g: Double,
    val fatsPer100g: Double,
    val shelfLifeDaysDefault: Int,
    val source: String = "CIQUAL/USDA/FAO",
    val prepState: String = "RAW"
)

@Entity(
    tableName = "fridge_items",
    indices = [Index("expirationDateEpochDay"), Index("status")]
)
data class FridgeItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val ingredientId: String? = null,
    val customName: String,
    val quantity: Double,
    val unit: String,
    val location: String,
    val addedDateEpochDay: Long,
    val expirationDateEpochDay: Long,
    val status: String = "AVAILABLE",
    val updatedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val prepTimeMin: Int,
    val cookTimeMin: Int,
    val servings: Int,
    val difficulty: String,
    val instructionsJoined: String,
    val tagsJoined: String,
    val totalCalories: Double,
    val totalProtein: Double,
    val totalCarbs: Double,
    val totalFat: Double,
    val imageKey: String,
    val origin: String = "International",
    val cuisineRegion: String = "INTERNATIONAL",
    val style: String = "MODERN",
    val budgetLevel: String = "MEDIUM",
    val imageUrl: String? = null
)

@Entity(
    tableName = "recipe_ingredients",
    foreignKeys = [
        ForeignKey(
            entity = RecipeEntity::class,
            parentColumns = ["id"],
            childColumns = ["recipeId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("recipeId")]
)
data class RecipeIngredientEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val recipeId: String,
    val ingredientId: String,
    val name: String,
    val quantity: Double,
    val unit: String,
    val isOptional: Boolean,
    val category: String
)

@Entity(
    tableName = "meal_plans",
    indices = [Index(value = ["planDateEpochDay", "mealType"], unique = true)]
)
data class MealPlanEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val planDateEpochDay: Long,
    val mealType: String,
    val recipeId: String,
    val servings: Int = 1,
    val isCompleted: Boolean = false
)

@Entity(tableName = "shopping_items")
data class ShoppingItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val ingredientId: String? = null,
    val customName: String,
    val quantity: Double,
    val unit: String,
    val category: String,
    val isBought: Boolean = false,
    val sourceRecipeId: String? = null
)

@Entity(
    tableName = "consumed_meal_logs",
    indices = [Index("logDateEpochDay")]
)
data class ConsumedMealLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val recipeId: String?,
    val title: String,
    val logDateEpochDay: Long,
    val calories: Int,
    val proteinsG: Double,
    val carbsG: Double,
    val fatsG: Double,
    val rescuedUrgentCount: Int = 0
)
