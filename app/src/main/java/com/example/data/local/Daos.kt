package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface IngredientDao {
    @Query("SELECT * FROM ingredients ORDER BY name ASC")
    fun observeAll(): Flow<List<IngredientEntity>>

    @Query("SELECT * FROM ingredients")
    suspend fun getAllOnce(): List<IngredientEntity>

    @Query("SELECT COUNT(*) FROM ingredients")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<IngredientEntity>)
}

@Dao
interface FridgeItemDao {
    @Query("SELECT * FROM fridge_items ORDER BY expirationDateEpochDay ASC, id DESC")
    fun observeAll(): Flow<List<FridgeItemEntity>>

    @Query("SELECT * FROM fridge_items WHERE status = 'AVAILABLE' ORDER BY expirationDateEpochDay ASC")
    suspend fun getAvailableOnce(): List<FridgeItemEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: FridgeItemEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<FridgeItemEntity>)

    @Update
    suspend fun update(item: FridgeItemEntity)

    @Query("UPDATE fridge_items SET quantity = :quantity, updatedAtMillis = :now WHERE id = :id")
    suspend fun updateQuantity(id: Long, quantity: Double, now: Long = System.currentTimeMillis())

    @Query("UPDATE fridge_items SET status = :status, updatedAtMillis = :now WHERE id = :id")
    suspend fun updateStatus(id: Long, status: String, now: Long = System.currentTimeMillis())

    @Query("DELETE FROM fridge_items WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM fridge_items")
    suspend fun clearAll()
}

@Dao
interface RecipeDao {
    @Query("SELECT * FROM recipes ORDER BY title ASC")
    fun observeRecipes(): Flow<List<RecipeEntity>>

    @Query("SELECT * FROM recipe_ingredients")
    fun observeRecipeIngredients(): Flow<List<RecipeIngredientEntity>>

    @Query("SELECT COUNT(*) FROM recipes")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipes(recipes: List<RecipeEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipeIngredients(items: List<RecipeIngredientEntity>)

    @Query("DELETE FROM recipe_ingredients")
    suspend fun clearRecipeIngredients()

    @Query("DELETE FROM recipes")
    suspend fun clearRecipes()
}

@Dao
interface MealPlanDao {
    @Query("SELECT * FROM meal_plans WHERE planDateEpochDay BETWEEN :startDay AND :endDay ORDER BY planDateEpochDay ASC, mealType ASC")
    fun observeBetween(startDay: Long, endDay: Long): Flow<List<MealPlanEntity>>

    @Query("SELECT * FROM meal_plans WHERE planDateEpochDay >= :fromDay ORDER BY planDateEpochDay ASC")
    fun observeFrom(fromDay: Long): Flow<List<MealPlanEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(plan: MealPlanEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(plans: List<MealPlanEntity>)

    @Query("UPDATE meal_plans SET isCompleted = :completed WHERE id = :id")
    suspend fun setCompleted(id: Long, completed: Boolean)

    @Query("DELETE FROM meal_plans WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM meal_plans WHERE planDateEpochDay BETWEEN :startDay AND :endDay AND isCompleted = 0")
    suspend fun clearUncompletedBetween(startDay: Long, endDay: Long)
}

@Dao
interface ShoppingItemDao {
    @Query("SELECT * FROM shopping_items ORDER BY isBought ASC, category ASC, id DESC")
    fun observeAll(): Flow<List<ShoppingItemEntity>>

    @Query("SELECT * FROM shopping_items")
    suspend fun getAllOnce(): List<ShoppingItemEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: ShoppingItemEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<ShoppingItemEntity>)

    @Update
    suspend fun update(item: ShoppingItemEntity)

    @Query("UPDATE shopping_items SET isBought = :isBought WHERE id = :id")
    suspend fun setBought(id: Long, isBought: Boolean)

    @Query("DELETE FROM shopping_items WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM shopping_items WHERE isBought = 1")
    suspend fun deleteAllBought()
}

@Dao
interface ConsumedMealLogDao {
    @Query("SELECT * FROM consumed_meal_logs WHERE logDateEpochDay >= :sinceEpochDay ORDER BY logDateEpochDay DESC, id DESC")
    fun observeSince(sinceEpochDay: Long): Flow<List<ConsumedMealLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: ConsumedMealLogEntity)
}
