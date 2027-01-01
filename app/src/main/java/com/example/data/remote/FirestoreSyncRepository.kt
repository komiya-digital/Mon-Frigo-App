package com.example.data.remote

import com.example.data.local.AppDatabase
import com.example.data.local.FridgeItemEntity
import com.example.data.local.SeedData
import com.example.data.model.ActivityLevel
import com.example.data.model.CuisineRegion
import com.example.data.model.DailyNutritionSummary
import com.example.data.model.FridgeItem
import com.example.data.model.Gender
import com.example.data.model.GoalType
import com.example.data.model.IngredientCategory
import com.example.data.model.IngredientEntityModel
import com.example.data.model.ItemStatus
import com.example.data.model.MealType
import com.example.data.model.MeasurementUnit
import com.example.data.model.MissingIngredient
import com.example.data.model.PlannedMeal
import com.example.data.model.RecipeBudget
import com.example.data.model.RecipeDifficulty
import com.example.data.model.RecipeIngredient
import com.example.data.model.RecipeStyle
import com.example.data.model.RecipeWithIngredients
import com.example.data.model.ShoppingItem
import com.example.data.model.StorageLocation
import com.example.data.model.UserPreferences
import com.example.domain.DateUtils
import com.example.domain.MealPlannerGenerator
import com.example.domain.SuggestionEngine
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

/**
 * Cloud-backed repository scoping every personal record strictly under /users/{uid}/...
 * Static catalog (ingredients & recipes) stays bundled locally in Room to minimize reads
 * and enable instant offline browsing.
 */
class FirestoreSyncRepository(
    private val localDb: AppDatabase,
    private val firestore: FirebaseFirestore,
    private val userId: String,
    private val defaultDisplayName: String?,
    private val defaultEmail: String?
) {
    private val auth = Firebase.auth
    private val ingredientDao = localDb.ingredientDao()
    private val recipeDao = localDb.recipeDao()
    private val localFridgeCacheDao = localDb.fridgeItemDao()

    private val userDocRef get() = firestore.collection("users").document(userId)
    private val fridgeCol get() = userDocRef.collection("fridge_items")
    private val shoppingCol get() = userDocRef.collection("shopping_items")
    private val mealPlansCol get() = userDocRef.collection("meal_plans")
    private val mealLogsCol get() = userDocRef.collection("meal_logs")

    private fun requireActiveUid(): String {
        val active = auth.currentUser?.uid
        if (active.isNullOrBlank() || active != userId) {
            throw IllegalStateException("Session utilisateur expirée. Veuillez vous reconnecter.")
        }
        return active
    }

    // --- Static Local Catalog ---
    val ingredients: Flow<List<IngredientEntityModel>> = ingredientDao.observeAll().map { list ->
        list.map {
            IngredientEntityModel(
                id = it.id,
                name = it.name,
                category = safeEnum(it.category, IngredientCategory.AUTRES),
                defaultUnit = safeEnum(it.defaultUnit, MeasurementUnit.G),
                caloriesPer100g = it.caloriesPer100g,
                proteinsPer100g = it.proteinsPer100g,
                carbsPer100g = it.carbsPer100g,
                fatsPer100g = it.fatsPer100g,
                shelfLifeDaysDefault = it.shelfLifeDaysDefault,
                source = it.source,
                prepState = it.prepState
            )
        }
    }

    val recipes: Flow<List<RecipeWithIngredients>> = combine(
        recipeDao.observeRecipes(),
        recipeDao.observeRecipeIngredients()
    ) { recipeEntities, ingredientEntities ->
        val byRecipe = ingredientEntities.groupBy { it.recipeId }
        recipeEntities.map { r ->
            RecipeWithIngredients(
                id = r.id,
                title = r.title,
                description = r.description,
                prepTimeMin = r.prepTimeMin,
                cookTimeMin = r.cookTimeMin,
                servings = r.servings,
                difficulty = safeEnum(r.difficulty, RecipeDifficulty.EASY),
                instructions = r.instructionsJoined.split(SeedData.STEP_DELIMITER).filter { it.isNotBlank() },
                tags = r.tagsJoined.split(",").filter { it.isNotBlank() },
                totalCalories = r.totalCalories,
                totalProtein = r.totalProtein,
                totalCarbs = r.totalCarbs,
                totalFat = r.totalFat,
                imageKey = r.imageKey,
                origin = r.origin,
                cuisineRegion = safeEnum(r.cuisineRegion, CuisineRegion.INTERNATIONAL),
                style = safeEnum(r.style, RecipeStyle.MODERN),
                budgetLevel = safeEnum(r.budgetLevel, RecipeBudget.MEDIUM),
                imageUrl = r.imageUrl,
                ingredients = byRecipe[r.id].orEmpty().map { ing ->
                    RecipeIngredient(
                        ingredientId = ing.ingredientId,
                        name = ing.name,
                        quantity = ing.quantity,
                        unit = safeEnum(ing.unit, MeasurementUnit.G),
                        isOptional = ing.isOptional,
                        category = safeEnum(ing.category, IngredientCategory.AUTRES)
                    )
                }
            )
        }
    }

    suspend fun ensureLocalCatalogSeeded() = withContext(Dispatchers.IO) {
        if (ingredientDao.count() < SeedData.ingredients.size) {
            ingredientDao.insertAll(SeedData.ingredients)
        }
        if (recipeDao.count() < SeedData.recipes.size) {
            recipeDao.clearRecipeIngredients()
            recipeDao.clearRecipes()
            recipeDao.insertRecipes(SeedData.recipes)
            recipeDao.insertRecipeIngredients(SeedData.recipeIngredients)
        }
    }

    // --- Real-Time Cloud Observations ---
    fun observeProfile(): Flow<UserPreferences?> = flow {
        requireActiveUid()
        val path = userDocRef.path
        emitAll(
            userDocRef.snapshots()
                .map { snap ->
                    if (!snap.exists()) null
                    else snap.toObject(
                        UserProfileDoc::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )?.toUserPreferences()
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.GET, path)
                    throw error
                }
        )
    }

    fun observeFridgeItems(): Flow<List<FridgeItem>> = flow {
        requireActiveUid()
        val path = fridgeCol.path
        emitAll(
            fridgeCol.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        FridgeItemDoc::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                        .map { it.toDomain() }
                        .sortedWith(compareBy({ it.expirationDateEpochDay }, { it.customName.lowercase() }))
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.LIST, path)
                    throw error
                }
        )
    }

    fun observeShoppingItems(): Flow<List<ShoppingItem>> = flow {
        requireActiveUid()
        val path = shoppingCol.path
        emitAll(
            shoppingCol.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        ShoppingItemDoc::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                        .map { it.toDomain() }
                        .sortedWith(
                            compareBy(
                                { it.isBought },
                                { it.category.order },
                                { it.customName.lowercase() }
                            )
                        )
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.LIST, path)
                    throw error
                }
        )
    }

    fun observeWeeklyPlan(startEpochDay: Long): Flow<List<PlannedMeal>> = flow {
        requireActiveUid()
        val endEpochDay = startEpochDay + 6
        val path = mealPlansCol.path
        val planDocsFlow = mealPlansCol
            .whereGreaterThanOrEqualTo("planDateEpochDay", startEpochDay)
            .whereLessThanOrEqualTo("planDateEpochDay", endEpochDay)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(
                    MealPlanDoc::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            }
            .catch { error ->
                logStreamErrorIfActive(error, OperationType.LIST, path)
                throw error
            }

        emitAll(
            combine(planDocsFlow, recipes) { docs, recipeList ->
                val recipeMap = recipeList.associateBy { it.id }
                docs.map { doc -> doc.toDomain(recipeMap[doc.recipeId]) }
                    .sortedWith(compareBy({ it.planDateEpochDay }, { it.mealType.ordinal }))
            }
        )
    }

    fun observeWeeklyLogs(): Flow<List<MealLogDoc>> = flow {
        requireActiveUid()
        val sinceDay = DateUtils.todayEpochDay() - 6
        val path = mealLogsCol.path
        emitAll(
            mealLogsCol
                .whereGreaterThanOrEqualTo("logDateEpochDay", sinceDay)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        MealLogDoc::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.LIST, path)
                    throw error
                }
        )
    }

    fun toTodayNutrition(logs: List<MealLogDoc>): DailyNutritionSummary {
        val today = DateUtils.todayEpochDay()
        val todayLogs = logs.filter { it.logDateEpochDay == today }
        return DailyNutritionSummary(
            calories = todayLogs.sumOf { it.calories.toInt() },
            proteinsG = todayLogs.sumOf { it.proteinsG },
            carbsG = todayLogs.sumOf { it.carbsG },
            fatsG = todayLogs.sumOf { it.fatsG },
            mealsCount = todayLogs.size
        )
    }

    private fun logStreamErrorIfActive(error: Throwable, op: OperationType, path: String) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) return
        val exceptionToLog = firestoreError ?: (error as? Exception) ?: return
        if (auth.currentUser?.uid == userId) {
            handleFirestoreError(exceptionToLog, op, path)
        }
    }

    /**
     * Mirrors available cloud fridge items into local Room solely so AlarmManager's
     * ExpirationReminderReceiver can notify offline without exposing data after sign-out.
     */
    suspend fun mirrorAvailableForLocalReminders(items: List<FridgeItem>) = withContext(Dispatchers.IO) {
        try {
            localFridgeCacheDao.clearAll()
            val available = items.filter { it.status == ItemStatus.AVAILABLE }.map {
                FridgeItemEntity(
                    ingredientId = it.ingredientId,
                    customName = it.customName,
                    quantity = it.quantity,
                    unit = it.unit.name,
                    location = it.location.name,
                    addedDateEpochDay = it.addedDateEpochDay,
                    expirationDateEpochDay = it.expirationDateEpochDay,
                    status = it.status.name
                )
            }
            if (available.isNotEmpty()) {
                localFridgeCacheDao.insertAll(available)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            // Non-critical notification cache sync failure
        }
    }

    suspend fun clearLocalReminderCache() = withContext(Dispatchers.IO) {
        try {
            localFridgeCacheDao.clearAll()
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
        }
    }

    // --- Profile Mutations ---
    suspend fun ensureProfileInitialized(): Result<Unit> {
        val path = userDocRef.path
        return try {
            val uid = requireActiveUid()
            val snap = userDocRef.get().await()
            if (!snap.exists()) {
                val initialName = defaultDisplayName?.trim()?.take(80).takeUnless { it.isNullOrBlank() } ?: "Chef"
                val payload = buildMap<String, Any> {
                    put("userId", uid)
                    put("displayName", initialName)
                    defaultEmail?.trim()?.take(254)?.let { put("email", it) }
                    put("goal", GoalType.MAINTENANCE.name)
                    put("weightKg", 70.0)
                    put("heightCm", 172.0)
                    put("age", 28L)
                    put("gender", Gender.MALE.name)
                    put("activityLevel", ActivityLevel.MODERATE.name)
                    put("notificationsEnabled", false)
                    put("reminderHour", 18L)
                    put("reminderMinute", 0L)
                    put("darkMode", false)
                    put("onboardingCompleted", false)
                    put("createdAt", FieldValue.serverTimestamp())
                    put("updatedAt", FieldValue.serverTimestamp())
                }
                userDocRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun saveProfile(
        userName: String,
        goal: GoalType,
        weightKg: Float,
        heightCm: Float,
        age: Int,
        gender: Gender,
        activityLevel: ActivityLevel,
        onboardingCompleted: Boolean? = null,
        seedStarterItems: Boolean = false
    ): Result<Unit> {
        val path = userDocRef.path
        return try {
            val uid = requireActiveUid()
            val safeName = userName.trim().ifBlank { "Chef" }.take(80)
            val safeWeight = weightKg.toDouble().coerceIn(20.0, 350.0)
            val safeHeight = heightCm.toDouble().coerceIn(80.0, 260.0)
            val safeAge = age.toLong().coerceIn(10L, 120L)

            val snap = userDocRef.get().await()
            if (snap.exists()) {
                val updates = mutableMapOf<String, Any>(
                    "displayName" to safeName,
                    "goal" to goal.name,
                    "weightKg" to safeWeight,
                    "heightCm" to safeHeight,
                    "age" to safeAge,
                    "gender" to gender.name,
                    "activityLevel" to activityLevel.name,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                defaultEmail?.trim()?.take(254)?.let { updates["email"] = it }
                if (onboardingCompleted != null) {
                    updates["onboardingCompleted"] = onboardingCompleted
                }
                userDocRef.update(updates).await()
            } else {
                val payload = buildMap<String, Any> {
                    put("userId", uid)
                    put("displayName", safeName)
                    defaultEmail?.trim()?.take(254)?.let { put("email", it) }
                    put("goal", goal.name)
                    put("weightKg", safeWeight)
                    put("heightCm", safeHeight)
                    put("age", safeAge)
                    put("gender", gender.name)
                    put("activityLevel", activityLevel.name)
                    put("notificationsEnabled", false)
                    put("reminderHour", 18L)
                    put("reminderMinute", 0L)
                    put("darkMode", false)
                    put("onboardingCompleted", onboardingCompleted ?: false)
                    put("createdAt", FieldValue.serverTimestamp())
                    put("updatedAt", FieldValue.serverTimestamp())
                }
                userDocRef.set(payload).await()
            }

            if (seedStarterItems) {
                seedStarterFridgeItemsIfEmpty()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    private suspend fun seedStarterFridgeItemsIfEmpty() {
        val existing = fridgeCol.limit(1).get().await()
        if (!existing.isEmpty) return
        val uid = requireActiveUid()
        val batch = firestore.batch()
        SeedData.demoFridgeItems().forEach { item ->
            val ref = fridgeCol.document()
            val payload = buildMap<String, Any> {
                put("userId", uid)
                item.ingredientId?.takeIf { it.isNotBlank() }?.let { put("ingredientId", it.take(100)) }
                put("customName", item.customName.take(120))
                put("quantity", item.quantity.coerceIn(0.1, 100000.0))
                put("unit", item.unit)
                put("location", item.location)
                put("addedDateEpochDay", item.addedDateEpochDay.coerceIn(10000L, 100000L))
                put("expirationDateEpochDay", item.expirationDateEpochDay.coerceIn(10000L, 100000L))
                put("status", item.status)
                put("createdAt", FieldValue.serverTimestamp())
                put("updatedAt", FieldValue.serverTimestamp())
            }
            batch.set(ref, payload)
        }
        batch.commit().await()
    }

    suspend fun setGoal(goal: GoalType): Result<Unit> = updateProfileFields(mapOf("goal" to goal.name))
    suspend fun setDarkMode(enabled: Boolean): Result<Unit> = updateProfileFields(mapOf("darkMode" to enabled))
    suspend fun setNotifications(enabled: Boolean, hour: Int, minute: Int): Result<Unit> =
        updateProfileFields(
            mapOf(
                "notificationsEnabled" to enabled,
                "reminderHour" to hour.toLong().coerceIn(0L, 23L),
                "reminderMinute" to minute.toLong().coerceIn(0L, 59L)
            )
        )

    private suspend fun updateProfileFields(fields: Map<String, Any>): Result<Unit> {
        val path = userDocRef.path
        return try {
            requireActiveUid()
            val payload = fields.toMutableMap().apply {
                put("updatedAt", FieldValue.serverTimestamp())
            }
            userDocRef.update(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    // --- Fridge Item Mutations ---
    suspend fun addFridgeItem(
        ingredientId: String?,
        name: String,
        quantity: Double,
        unit: MeasurementUnit,
        location: StorageLocation,
        expirationEpochDay: Long
    ): Result<Unit> {
        val trimmed = name.trim()
        if (trimmed.isEmpty()) return Result.failure(IllegalArgumentException("Nom de l'aliment requis"))
        val docRef = fridgeCol.document()
        return try {
            val uid = requireActiveUid()
            val payload = buildMap<String, Any> {
                put("userId", uid)
                ingredientId?.trim()?.takeIf { it.isNotEmpty() }?.let { put("ingredientId", it.take(100)) }
                put("customName", trimmed.take(120))
                put("quantity", quantity.coerceIn(0.1, 100000.0))
                put("unit", unit.name)
                put("location", location.name)
                put("addedDateEpochDay", DateUtils.todayEpochDay().coerceIn(10000L, 100000L))
                put("expirationDateEpochDay", expirationEpochDay.coerceIn(10000L, 100000L))
                put("status", ItemStatus.AVAILABLE.name)
                put("createdAt", FieldValue.serverTimestamp())
                put("updatedAt", FieldValue.serverTimestamp())
            }
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun addFridgeItemsBatch(
        items: List<com.example.domain.ScannedReceiptItem>
    ): Result<Int> {
        val valid = items.filter { it.name.trim().isNotEmpty() }
        if (valid.isEmpty()) return Result.failure(IllegalArgumentException("Aucun article valide"))
        return try {
            val uid = requireActiveUid()
            val today = DateUtils.todayEpochDay().coerceIn(10000L, 100000L)
            val chunks = valid.chunked(400)
            for (chunk in chunks) {
                val batch = firestore.batch()
                for (item in chunk) {
                    val docRef = fridgeCol.document()
                    val payload = buildMap<String, Any> {
                        put("userId", uid)
                        item.ingredientId?.trim()?.takeIf { it.isNotEmpty() }?.let { put("ingredientId", it.take(100)) }
                        put("customName", item.name.trim().take(120))
                        put("quantity", item.quantity.coerceIn(0.1, 100000.0))
                        put("unit", item.unit.name)
                        put("location", item.location.name)
                        put("addedDateEpochDay", today)
                        put("expirationDateEpochDay", item.expirationDateEpochDay.coerceIn(10000L, 100000L))
                        put("status", ItemStatus.AVAILABLE.name)
                        put("createdAt", FieldValue.serverTimestamp())
                        put("updatedAt", FieldValue.serverTimestamp())
                    }
                    batch.set(docRef, payload)
                }
                batch.commit().await()
            }
            Result.success(valid.size)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, fridgeCol.path)
            Result.failure(e)
        }
    }

    suspend fun updateFridgeItem(item: FridgeItem): Result<Unit> {
        if (item.id.isBlank()) return Result.failure(IllegalArgumentException("Identifiant invalide"))
        val docRef = fridgeCol.document(item.id)
        return try {
            requireActiveUid()
            val safeName = item.customName.trim().ifBlank { return Result.failure(IllegalArgumentException("Nom requis")) }.take(120)
            val updates = buildMap<String, Any> {
                item.ingredientId?.trim()?.takeIf { it.isNotEmpty() }?.let { put("ingredientId", it.take(100)) }
                put("customName", safeName)
                put("quantity", item.quantity.coerceIn(0.1, 100000.0))
                put("unit", item.unit.name)
                put("location", item.location.name)
                put("addedDateEpochDay", item.addedDateEpochDay.coerceIn(10000L, 100000L))
                put("expirationDateEpochDay", item.expirationDateEpochDay.coerceIn(10000L, 100000L))
                put("status", item.status.name)
                put("updatedAt", FieldValue.serverTimestamp())
            }
            docRef.update(updates).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun adjustFridgeItemQuantity(item: FridgeItem, delta: Double): Result<Unit> {
        val step = if (item.unit == MeasurementUnit.G || item.unit == MeasurementUnit.ML) delta * 50.0 else delta
        val next = item.quantity + step
        return if (next <= 0.0) {
            markFridgeItemStatus(item.id, ItemStatus.CONSUMED)
        } else {
            val docRef = fridgeCol.document(item.id)
            try {
                requireActiveUid()
                docRef.update(
                    mapOf(
                        "quantity" to next.coerceIn(0.1, 100000.0),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
                Result.success(Unit)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                handleFirestoreError(e, OperationType.UPDATE, docRef.path)
                Result.failure(e)
            }
        }
    }

    suspend fun markFridgeItemStatus(id: String, status: ItemStatus): Result<Unit> {
        if (id.isBlank()) return Result.failure(IllegalArgumentException("Identifiant invalide"))
        val docRef = fridgeCol.document(id)
        return try {
            requireActiveUid()
            docRef.update(
                mapOf(
                    "status" to status.name,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun deleteFridgeItem(id: String): Result<Unit> {
        if (id.isBlank()) return Result.failure(IllegalArgumentException("Identifiant invalide"))
        val docRef = fridgeCol.document(id)
        return try {
            requireActiveUid()
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            Result.failure(e)
        }
    }

    // --- Cook Recipe & Nutrition Log ---
    suspend fun cookRecipe(recipe: RecipeWithIngredients, fridgeSnapshot: List<FridgeItem>): Result<Int> {
        return try {
            val uid = requireActiveUid()
            val available = fridgeSnapshot.filter { it.status == ItemStatus.AVAILABLE }
            var rescuedUrgent = 0
            val usedIds = mutableSetOf<String>()
            val batch = firestore.batch()

            for (req in recipe.ingredients) {
                val match = available.firstOrNull { it.id !in usedIds && SuggestionEngine.matches(it, req) }
                if (match != null) {
                    usedIds.add(match.id)
                    if (DateUtils.daysUntil(match.expirationDateEpochDay) <= 2) {
                        rescuedUrgent++
                    }
                    val docRef = fridgeCol.document(match.id)
                    if (match.unit == req.unit) {
                        val remaining = match.quantity - req.quantity
                        if (remaining <= 0.0) {
                            batch.update(
                                docRef,
                                mapOf("status" to ItemStatus.CONSUMED.name, "updatedAt" to FieldValue.serverTimestamp())
                            )
                        } else {
                            batch.update(
                                docRef,
                                mapOf("quantity" to remaining.coerceIn(0.1, 100000.0), "updatedAt" to FieldValue.serverTimestamp())
                            )
                        }
                    } else {
                        batch.update(
                            docRef,
                            mapOf("status" to ItemStatus.CONSUMED.name, "updatedAt" to FieldValue.serverTimestamp())
                        )
                    }
                }
            }

            val logRef = mealLogsCol.document()
            val logPayload = buildMap<String, Any> {
                put("userId", uid)
                recipe.id.takeIf { it.isNotBlank() }?.let { put("recipeId", it.take(100)) }
                put("title", recipe.title.trim().take(150).ifBlank { "Repas cuisiné" })
                put("logDateEpochDay", DateUtils.todayEpochDay().coerceIn(10000L, 100000L))
                put("calories", recipe.caloriesPerServing.toLong().coerceIn(0L, 10000L))
                put("proteinsG", recipe.proteinPerServing.coerceIn(0.0, 1000.0))
                put("carbsG", recipe.carbsPerServing.coerceIn(0.0, 1000.0))
                put("fatsG", recipe.fatPerServing.coerceIn(0.0, 1000.0))
                put("rescuedUrgentCount", rescuedUrgent.toLong().coerceIn(0L, 100L))
                put("createdAt", FieldValue.serverTimestamp())
                put("updatedAt", FieldValue.serverTimestamp())
            }
            batch.set(logRef, logPayload)
            batch.commit().await()
            Result.success(rescuedUrgent)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, mealLogsCol.path)
            Result.failure(e)
        }
    }

    // --- Shopping List Mutations ---
    suspend fun addShoppingItem(
        ingredientId: String?,
        name: String,
        quantity: Double,
        unit: MeasurementUnit,
        category: IngredientCategory,
        existingShopping: List<ShoppingItem>,
        sourceRecipeId: String? = null
    ): Result<Unit> {
        val trimmed = name.trim()
        if (trimmed.isEmpty()) return Result.failure(IllegalArgumentException("Nom requis"))
        return try {
            val uid = requireActiveUid()
            val match = existingShopping.firstOrNull {
                !it.isBought &&
                    it.unit == unit &&
                    ((ingredientId != null && it.ingredientId == ingredientId) ||
                        it.customName.equals(trimmed, ignoreCase = true))
            }
            if (match != null) {
                shoppingCol.document(match.id).update(
                    mapOf(
                        "quantity" to (match.quantity + quantity.coerceAtLeast(0.1)).coerceIn(0.1, 100000.0),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val payload = buildMap<String, Any> {
                    put("userId", uid)
                    ingredientId?.trim()?.takeIf { it.isNotEmpty() }?.let { put("ingredientId", it.take(100)) }
                    put("customName", trimmed.take(120))
                    put("quantity", quantity.coerceIn(0.1, 100000.0))
                    put("unit", unit.name)
                    put("category", category.name)
                    put("bought", false)
                    sourceRecipeId?.trim()?.takeIf { it.isNotEmpty() }?.let { put("sourceRecipeId", it.take(100)) }
                    put("createdAt", FieldValue.serverTimestamp())
                    put("updatedAt", FieldValue.serverTimestamp())
                }
                shoppingCol.document().set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, shoppingCol.path)
            Result.failure(e)
        }
    }

    suspend fun addMissingIngredientsToShopping(
        missing: List<MissingIngredient>,
        existingShopping: List<ShoppingItem>,
        sourceRecipeId: String? = null
    ): Result<Unit> {
        return try {
            val uid = requireActiveUid()
            val batch = firestore.batch()
            val currentList = existingShopping.toMutableList()
            for (item in missing) {
                val trimmed = item.name.trim()
                if (trimmed.isEmpty()) continue
                val existing = currentList.firstOrNull {
                    !it.isBought &&
                        it.unit == item.unit &&
                        ((item.ingredientId.isNotBlank() && it.ingredientId == item.ingredientId) ||
                            it.customName.equals(trimmed, ignoreCase = true))
                }
                if (existing != null) {
                    val newQty = (existing.quantity + item.quantity.coerceAtLeast(0.1)).coerceIn(0.1, 100000.0)
                    batch.update(
                        shoppingCol.document(existing.id),
                        mapOf("quantity" to newQty, "updatedAt" to FieldValue.serverTimestamp())
                    )
                    currentList[currentList.indexOf(existing)] = existing.copy(quantity = newQty)
                } else {
                    val ref = shoppingCol.document()
                    val payload = buildMap<String, Any> {
                        put("userId", uid)
                        item.ingredientId.trim().takeIf { it.isNotEmpty() }?.let { put("ingredientId", it.take(100)) }
                        put("customName", trimmed.take(120))
                        put("quantity", item.quantity.coerceIn(0.1, 100000.0))
                        put("unit", item.unit.name)
                        put("category", item.category.name)
                        put("bought", false)
                        sourceRecipeId?.trim()?.takeIf { it.isNotEmpty() }?.let { put("sourceRecipeId", it.take(100)) }
                        put("createdAt", FieldValue.serverTimestamp())
                        put("updatedAt", FieldValue.serverTimestamp())
                    }
                    batch.set(ref, payload)
                    currentList.add(
                        ShoppingItem(
                            id = ref.id,
                            ingredientId = item.ingredientId,
                            customName = trimmed,
                            quantity = item.quantity,
                            unit = item.unit,
                            category = item.category,
                            isBought = false,
                            sourceRecipeId = sourceRecipeId
                        )
                    )
                }
            }
            batch.commit().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, shoppingCol.path)
            Result.failure(e)
        }
    }

    suspend fun toggleShoppingItem(id: String, currentBought: Boolean): Result<Unit> {
        if (id.isBlank()) return Result.failure(IllegalArgumentException("Identifiant invalide"))
        val docRef = shoppingCol.document(id)
        return try {
            requireActiveUid()
            docRef.update(
                mapOf(
                    "bought" to !currentBought,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun deleteShoppingItem(id: String): Result<Unit> {
        if (id.isBlank()) return Result.failure(IllegalArgumentException("Identifiant invalide"))
        val docRef = shoppingCol.document(id)
        return try {
            requireActiveUid()
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun transferBoughtToFridge(shoppingSnapshot: List<ShoppingItem>): Result<Int> {
        val bought = shoppingSnapshot.filter { it.isBought }
        if (bought.isEmpty()) return Result.success(0)
        return try {
            val uid = requireActiveUid()
            val catalog = withContext(Dispatchers.IO) { ingredientDao.getAllOnce() }
            val today = DateUtils.todayEpochDay().coerceIn(10000L, 100000L)
            val batch = firestore.batch()

            for (shopItem in bought) {
                val matchIng = catalog.firstOrNull {
                    (shopItem.ingredientId != null && it.id == shopItem.ingredientId) ||
                        it.name.equals(shopItem.customName, ignoreCase = true)
                }
                val shelfLifeDays = matchIng?.shelfLifeDaysDefault ?: when (shopItem.category) {
                    IngredientCategory.FECULENTS, IngredientCategory.CONDIMENTS -> 180
                    IngredientCategory.VIANDES, IngredientCategory.POISSONS -> 4
                    else -> 7
                }
                val fridgeRef = fridgeCol.document()
                val payload = buildMap<String, Any> {
                    put("userId", uid)
                    (shopItem.ingredientId ?: matchIng?.id)?.trim()?.takeIf { it.isNotEmpty() }
                        ?.let { put("ingredientId", it.take(100)) }
                    put("customName", shopItem.customName.trim().take(120))
                    put("quantity", shopItem.quantity.coerceIn(0.1, 100000.0))
                    put("unit", shopItem.unit.name)
                    put("location", shopItem.category.defaultLocation.name)
                    put("addedDateEpochDay", today)
                    put("expirationDateEpochDay", (today + shelfLifeDays).coerceIn(10000L, 100000L))
                    put("status", ItemStatus.AVAILABLE.name)
                    put("createdAt", FieldValue.serverTimestamp())
                    put("updatedAt", FieldValue.serverTimestamp())
                }
                batch.set(fridgeRef, payload)
                batch.delete(shoppingCol.document(shopItem.id))
            }
            batch.commit().await()
            Result.success(bought.size)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, fridgeCol.path)
            Result.failure(e)
        }
    }

    // --- Meal Planner Mutations ---
    private fun planDocId(epochDay: Long, mealType: MealType): String = "${epochDay}_${mealType.name}"

    suspend fun assignMeal(
        dayEpochDay: Long,
        mealType: MealType,
        recipe: RecipeWithIngredients
    ): Result<Unit> {
        val docRef = mealPlansCol.document(planDocId(dayEpochDay, mealType))
        return try {
            val uid = requireActiveUid()
            val snap = docRef.get().await()
            if (snap.exists()) {
                docRef.update(
                    mapOf(
                        "planDateEpochDay" to dayEpochDay.coerceIn(10000L, 100000L),
                        "mealType" to mealType.name,
                        "recipeId" to recipe.id.take(100),
                        "servings" to 1L,
                        "completed" to false,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "planDateEpochDay" to dayEpochDay.coerceIn(10000L, 100000L),
                        "mealType" to mealType.name,
                        "recipeId" to recipe.id.take(100),
                        "servings" to 1L,
                        "completed" to false,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun removePlannedMeal(id: String): Result<Unit> {
        if (id.isBlank()) return Result.failure(IllegalArgumentException("Identifiant invalide"))
        val docRef = mealPlansCol.document(id)
        return try {
            requireActiveUid()
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun completePlannedMeal(meal: PlannedMeal, fridgeSnapshot: List<FridgeItem>): Result<Unit> {
        if (meal.id.isBlank()) return Result.failure(IllegalArgumentException("Identifiant invalide"))
        val docRef = mealPlansCol.document(meal.id)
        return try {
            requireActiveUid()
            if (meal.isCompleted) {
                docRef.update(
                    mapOf("completed" to false, "updatedAt" to FieldValue.serverTimestamp())
                ).await()
            } else {
                docRef.update(
                    mapOf("completed" to true, "updatedAt" to FieldValue.serverTimestamp())
                ).await()
                meal.recipe?.let { cookRecipe(it, fridgeSnapshot) }
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun generateWeeklyPlan(
        startEpochDay: Long,
        recipes: List<RecipeWithIngredients>,
        fridgeItems: List<FridgeItem>,
        existingMeals: List<PlannedMeal>,
        goal: GoalType,
        recentRecipeCounts: Map<String, Int> = emptyMap()
    ): Result<Unit> {
        return try {
            val uid = requireActiveUid()
            val generated = MealPlannerGenerator.generateSevenDayPlan(
                startEpochDay = startEpochDay,
                recipes = recipes,
                fridgeItems = fridgeItems,
                userGoal = goal,
                recentRecipeCounts = recentRecipeCounts
            )
            val existingById = existingMeals.associateBy { it.id }
            val batch = firestore.batch()
            for (plan in generated) {
                val mealType = safeEnum(plan.mealType, MealType.LUNCH)
                val id = planDocId(plan.planDateEpochDay, mealType)
                val current = existingById[id]
                // Preserve completed meals for the week
                if (current?.isCompleted == true) continue
                val ref = mealPlansCol.document(id)
                if (current != null) {
                    batch.update(
                        ref,
                        mapOf(
                            "recipeId" to plan.recipeId.take(100),
                            "servings" to plan.servings.toLong().coerceIn(1L, 20L),
                            "completed" to false,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                } else {
                    batch.set(
                        ref,
                        mapOf(
                            "userId" to uid,
                            "planDateEpochDay" to plan.planDateEpochDay.coerceIn(10000L, 100000L),
                            "mealType" to mealType.name,
                            "recipeId" to plan.recipeId.take(100),
                            "servings" to plan.servings.toLong().coerceIn(1L, 20L),
                            "completed" to false,
                            "createdAt" to FieldValue.serverTimestamp(),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
            }
            batch.commit().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, mealPlansCol.path)
            Result.failure(e)
        }
    }
}
