package com.example.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.ActivityLevel
import com.example.data.model.DailyNutritionSummary
import com.example.data.model.FridgeItem
import com.example.data.model.Gender
import com.example.data.model.GoalType
import com.example.data.model.IngredientCategory
import com.example.data.model.IngredientEntityModel
import com.example.data.model.ItemStatus
import com.example.data.model.MealType
import com.example.data.model.MeasurementUnit
import com.example.data.model.NutritionTargets
import com.example.data.model.PlannedMeal
import com.example.data.model.RecipeBudget
import com.example.data.model.RecipeFilter
import com.example.data.model.RecipeMatchResult
import com.example.data.model.RecipeWithIngredients
import com.example.data.model.RecommendationTier
import com.example.data.model.ShoppingItem
import com.example.data.model.StorageLocation
import com.example.data.model.UserPreferences
import com.example.data.remote.FirestoreSyncRepository
import com.example.data.remote.MealLogDoc
import com.example.data.remote.userFriendlyFirestoreMessage
import com.example.domain.DateUtils
import com.example.domain.MealPlannerGenerator
import com.example.domain.NutritionCalculator
import com.example.domain.SuggestionEngine
import com.example.notifications.ExpirationReminderScheduler
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MonFrigoUiState(
    val isProfileLoaded: Boolean = false,
    val isReady: Boolean = false,
    val errorMessage: String? = null,
    val accountDisplayName: String? = null,
    val accountEmail: String? = null,
    val preferences: UserPreferences = UserPreferences(),
    val nutritionTargets: NutritionTargets = NutritionTargets(2200, 150, 240, 68),
    val todayNutrition: DailyNutritionSummary = DailyNutritionSummary(0, 0.0, 0.0, 0.0, 0),
    val antiWasteScorePercent: Int = 100,
    val ingredients: List<IngredientEntityModel> = emptyList(),
    val allFridgeItems: List<FridgeItem> = emptyList(),
    val availableFridgeItems: List<FridgeItem> = emptyList(),
    val urgentFridgeItems: List<FridgeItem> = emptyList(),
    val recipes: List<RecipeWithIngredients> = emptyList(),
    val rankedRecipes: List<RecipeMatchResult> = emptyList(),
    val readyToCookRecipes: List<RecipeMatchResult> = emptyList(),
    val almostReadyRecipes: List<RecipeMatchResult> = emptyList(),
    val toDiscoverRecipes: List<RecipeMatchResult> = emptyList(),
    val recentRecipeCounts: Map<String, Int> = emptyMap(),
    val platDuJour: RecipeMatchResult? = null,
    val selectedLocation: StorageLocation? = null,
    val inventorySearch: String = "",
    val selectedRecipeFilter: RecipeFilter = RecipeFilter.ALL,
    val selectedBudgetFilter: RecipeBudget? = null,
    val recipeSearchQuery: String = "",
    val shoppingItems: List<ShoppingItem> = emptyList(),
    val pendingShoppingCount: Int = 0,
    val boughtShoppingCount: Int = 0,
    val weekStartEpochDay: Long = DateUtils.todayEpochDay(),
    val selectedPlanEpochDay: Long = DateUtils.todayEpochDay(),
    val weeklyMeals: List<PlannedMeal> = emptyList(),
    val snackbarMessage: String? = null
)

class MainViewModel(
    private val repository: FirestoreSyncRepository,
    private val appContext: Context,
    private val accountDisplayName: String?,
    private val accountEmail: String?
) : ViewModel() {

    private val weekStart = DateUtils.todayEpochDay()

    private val _selectedLocation = MutableStateFlow<StorageLocation?>(null)
    private val _inventorySearch = MutableStateFlow("")
    private val _selectedRecipeFilter = MutableStateFlow(RecipeFilter.ALL)
    private val _selectedBudgetFilter = MutableStateFlow<RecipeBudget?>(null)
    private val _recipeSearchQuery = MutableStateFlow("")
    private val _selectedPlanEpochDay = MutableStateFlow(weekStart)
    private val _snackbarMessage = MutableStateFlow<String?>(null)
    private val _streamError = MutableStateFlow<String?>(null)

    private fun <T> Flow<T>.handleFirestoreStream(fallback: T): Flow<T> =
        this.catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val root = firestoreError ?: error
            _streamError.value = userFriendlyFirestoreMessage(root)
            emit(fallback)
        }

    private val profileFlow: Flow<UserPreferences?> = repository.observeProfile()
        .handleFirestoreStream(null)

    private val fridgeFlow: Flow<List<FridgeItem>> = repository.observeFridgeItems()
        .onEach { items -> repository.mirrorAvailableForLocalReminders(items) }
        .handleFirestoreStream(emptyList())

    private val shoppingFlow: Flow<List<ShoppingItem>> = repository.observeShoppingItems()
        .handleFirestoreStream(emptyList())

    private val weeklyPlanFlow: Flow<List<PlannedMeal>> = repository.observeWeeklyPlan(weekStart)
        .handleFirestoreStream(emptyList())

    private val weeklyLogsFlow: Flow<List<MealLogDoc>> = repository.observeWeeklyLogs()
        .handleFirestoreStream(emptyList())

    private val baseDataFlow = combine(
        profileFlow,
        repository.ingredients,
        fridgeFlow,
        repository.recipes,
        shoppingFlow
    ) { prefs, ingredients, fridgeItems, recipes, shoppingItems ->
        BaseData(prefs, ingredients, fridgeItems, recipes, shoppingItems)
    }

    private val extraDataFlow = combine(
        weeklyLogsFlow,
        weeklyPlanFlow,
        _selectedLocation,
        _inventorySearch,
        _selectedRecipeFilter
    ) { weeklyLogs, weeklyMeals, location, search, filter ->
        ExtraData(weeklyLogs, weeklyMeals, location, search, filter)
    }

    private val uiControlFlow = combine(
        _selectedPlanEpochDay,
        _snackbarMessage,
        _streamError,
        _selectedBudgetFilter,
        _recipeSearchQuery
    ) { planDay, snackbar, streamError, budgetFilter, recipeSearch ->
        UiControlData(planDay, snackbar, streamError, budgetFilter, recipeSearch)
    }

    val uiState: StateFlow<MonFrigoUiState> = combine(
        baseDataFlow,
        extraDataFlow,
        uiControlFlow
    ) { base, extra, ctrl ->
        val planDay = ctrl.planDay
        val snackbar = ctrl.snackbar
        val streamError = ctrl.streamError
        val budgetFilter = ctrl.budgetFilter
        val recipeSearch = ctrl.recipeSearch
        val prefs = base.prefs ?: UserPreferences(
            userName = accountDisplayName?.takeIf { it.isNotBlank() } ?: "Chef",
            onboardingCompleted = false
        )
        val available = base.fridgeItems.filter { it.status == ItemStatus.AVAILABLE }
        val urgent = available
            .filter { DateUtils.daysUntil(it.expirationDateEpochDay) <= 3 }
            .sortedBy { it.expirationDateEpochDay }

        val consumedCount = base.fridgeItems.count { it.status == ItemStatus.CONSUMED }
        val wastedCount = base.fridgeItems.count { it.status == ItemStatus.WASTED }
        val rescuedMeals = extra.weeklyLogs.sumOf { it.rescuedUrgentCount.toInt() }
        val totalResolved = consumedCount + wastedCount
        val antiWasteScore = if (totalResolved == 0) {
            if (urgent.isEmpty()) 100 else (100 - (urgent.size * 5).coerceAtMost(25)).coerceAtLeast(75)
        } else {
            (((consumedCount + rescuedMeals).toDouble() / (totalResolved + rescuedMeals).toDouble()) * 100.0)
                .toInt()
                .coerceIn(0, 100)
        }

        val recentRecipeCounts = extra.weeklyLogs
            .mapNotNull { it.recipeId?.takeIf(String::isNotBlank) }
            .groupingBy { it }
            .eachCount()

        val allRanked = SuggestionEngine.rankRecipes(
            recipes = base.recipes,
            fridgeItems = available,
            userGoal = prefs.goal,
            filter = RecipeFilter.ALL,
            recentRecipeCounts = recentRecipeCounts
        )
        val filteredRanked = if (extra.filter == RecipeFilter.ALL && budgetFilter == null && recipeSearch.isBlank()) {
            allRanked
        } else {
            SuggestionEngine.rankRecipes(
                recipes = base.recipes,
                fridgeItems = available,
                userGoal = prefs.goal,
                filter = extra.filter,
                preferredBudget = budgetFilter,
                searchQuery = recipeSearch,
                recentRecipeCounts = recentRecipeCounts
            )
        }

        val readyToCook = filteredRanked.filter { it.tier == RecommendationTier.READY_TO_COOK }
        val almostReady = filteredRanked.filter { it.tier == RecommendationTier.ALMOST_READY }
        val toDiscover = filteredRanked.filter { it.tier == RecommendationTier.TO_DISCOVER }

        MonFrigoUiState(
            isProfileLoaded = base.prefs != null || streamError != null,
            isReady = base.recipes.isNotEmpty(),
            errorMessage = streamError,
            accountDisplayName = accountDisplayName,
            accountEmail = accountEmail,
            preferences = prefs,
            nutritionTargets = NutritionCalculator.calculate(prefs),
            todayNutrition = repository.toTodayNutrition(extra.weeklyLogs),
            antiWasteScorePercent = antiWasteScore,
            ingredients = base.ingredients,
            allFridgeItems = base.fridgeItems,
            availableFridgeItems = available,
            urgentFridgeItems = urgent,
            recipes = base.recipes,
            rankedRecipes = filteredRanked,
            readyToCookRecipes = readyToCook,
            almostReadyRecipes = almostReady,
            toDiscoverRecipes = toDiscover,
            recentRecipeCounts = recentRecipeCounts,
            platDuJour = allRanked.firstOrNull(),
            selectedLocation = extra.location,
            inventorySearch = extra.search,
            selectedRecipeFilter = extra.filter,
            selectedBudgetFilter = budgetFilter,
            recipeSearchQuery = recipeSearch,
            shoppingItems = base.shoppingItems,
            pendingShoppingCount = base.shoppingItems.count { !it.isBought },
            boughtShoppingCount = base.shoppingItems.count { it.isBought },
            weekStartEpochDay = weekStart,
            selectedPlanEpochDay = planDay,
            weeklyMeals = extra.weeklyMeals,
            snackbarMessage = snackbar
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MonFrigoUiState(
            accountDisplayName = accountDisplayName,
            accountEmail = accountEmail
        )
    )

    init {
        viewModelScope.launch {
            repository.ensureLocalCatalogSeeded()
            val result = repository.ensureProfileInitialized()
            result.onFailure { err ->
                _streamError.value = userFriendlyFirestoreMessage(err)
            }
        }
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }

    fun clearError() {
        _streamError.value = null
    }

    private fun notify(message: String) {
        _snackbarMessage.value = message
    }

    private fun notifyFailure(error: Throwable) {
        notify(userFriendlyFirestoreMessage(error))
    }

    suspend fun prepareForSignOut() {
        ExpirationReminderScheduler.cancel(appContext)
        repository.clearLocalReminderCache()
    }

    // Inventory
    fun setSelectedLocation(location: StorageLocation?) {
        _selectedLocation.value = location
    }

    fun setInventorySearch(query: String) {
        _inventorySearch.value = query
    }

    fun addFridgeItem(
        ingredientId: String?,
        name: String,
        quantity: Double,
        unit: MeasurementUnit,
        location: StorageLocation,
        expirationEpochDay: Long
    ) {
        viewModelScope.launch {
            repository.addFridgeItem(ingredientId, name, quantity, unit, location, expirationEpochDay)
                .onSuccess { notify("« ${name.trim()} » ajouté à votre stock") }
                .onFailure(::notifyFailure)
        }
    }

    fun importScannedReceiptItems(items: List<com.example.domain.ScannedReceiptItem>) {
        if (items.isEmpty()) return
        viewModelScope.launch {
            repository.addFridgeItemsBatch(items)
                .onSuccess { count ->
                    val fridge = items.count { it.location == StorageLocation.FRIDGE }
                    val pantry = items.count { it.location == StorageLocation.PANTRY }
                    val freezer = items.count { it.location == StorageLocation.FREEZER }
                    val summary = buildList {
                        if (fridge > 0) add("$fridge frigo")
                        if (pantry > 0) add("$pantry placard")
                        if (freezer > 0) add("$freezer congél.")
                    }.joinToString(", ")
                    notify("$count article(s) rangé(s) ($summary)")
                }
                .onFailure(::notifyFailure)
        }
    }

    fun updateFridgeItem(item: FridgeItem) {
        viewModelScope.launch {
            repository.updateFridgeItem(item)
                .onSuccess { notify("« ${item.customName} » mis à jour") }
                .onFailure(::notifyFailure)
        }
    }

    fun adjustFridgeItemQuantity(item: FridgeItem, delta: Double) {
        viewModelScope.launch {
            repository.adjustFridgeItemQuantity(item, delta)
                .onFailure(::notifyFailure)
        }
    }

    fun markItemConsumed(item: FridgeItem) {
        viewModelScope.launch {
            repository.markFridgeItemStatus(item.id, ItemStatus.CONSUMED)
                .onSuccess { notify("Bravo ! « ${item.customName} » marqué consommé") }
                .onFailure(::notifyFailure)
        }
    }

    fun markItemWasted(item: FridgeItem) {
        viewModelScope.launch {
            repository.markFridgeItemStatus(item.id, ItemStatus.WASTED)
                .onSuccess { notify("« ${item.customName} » marqué gaspillé") }
                .onFailure(::notifyFailure)
        }
    }

    fun deleteFridgeItem(item: FridgeItem) {
        viewModelScope.launch {
            repository.deleteFridgeItem(item.id)
                .onSuccess { notify("« ${item.customName} » retiré") }
                .onFailure(::notifyFailure)
        }
    }

    // Recipes
    fun setRecipeFilter(filter: RecipeFilter) {
        _selectedRecipeFilter.value = filter
    }

    fun setBudgetFilter(budget: RecipeBudget?) {
        _selectedBudgetFilter.value = if (_selectedBudgetFilter.value == budget) null else budget
    }

    fun setRecipeSearchQuery(query: String) {
        _recipeSearchQuery.value = query
    }

    fun cookRecipe(recipe: RecipeWithIngredients) {
        viewModelScope.launch {
            repository.cookRecipe(recipe, uiState.value.availableFridgeItems)
                .onSuccess { rescued ->
                    val msg = if (rescued > 0) {
                        "Bon appétit ! +${recipe.caloriesPerServing} kcal · $rescued aliment(s) sauvé(s)"
                    } else {
                        "Bon appétit ! +${recipe.caloriesPerServing} kcal enregistrées"
                    }
                    notify(msg)
                }
                .onFailure(::notifyFailure)
        }
    }

    fun addRecipeMissingToShopping(recipe: RecipeWithIngredients) {
        viewModelScope.launch {
            val match = SuggestionEngine.calculateMatch(
                recipe = recipe,
                fridgeItems = uiState.value.availableFridgeItems,
                userGoal = uiState.value.preferences.goal
            )
            if (match.missingIngredients.isEmpty()) {
                notify("Vous avez déjà tous les ingrédients nécessaires !")
            } else {
                repository.addMissingIngredientsToShopping(
                    missing = match.missingIngredients,
                    existingShopping = uiState.value.shoppingItems,
                    sourceRecipeId = recipe.id
                )
                    .onSuccess { notify("${match.missingIngredients.size} ingrédient(s) ajouté(s) aux courses") }
                    .onFailure(::notifyFailure)
            }
        }
    }

    // Shopping
    fun addShoppingItem(
        name: String,
        quantity: Double,
        unit: MeasurementUnit,
        category: IngredientCategory
    ) {
        if (name.isBlank()) return
        val matchIng = uiState.value.ingredients.firstOrNull {
            it.name.equals(name.trim(), ignoreCase = true)
        }
        viewModelScope.launch {
            repository.addShoppingItem(
                ingredientId = matchIng?.id,
                name = name.trim(),
                quantity = quantity,
                unit = unit,
                category = matchIng?.category ?: category,
                existingShopping = uiState.value.shoppingItems
            ).onFailure(::notifyFailure)
        }
    }

    fun toggleShoppingItem(item: ShoppingItem) {
        viewModelScope.launch {
            repository.toggleShoppingItem(item.id, item.isBought)
                .onFailure(::notifyFailure)
        }
    }

    fun deleteShoppingItem(item: ShoppingItem) {
        viewModelScope.launch {
            repository.deleteShoppingItem(item.id)
                .onFailure(::notifyFailure)
        }
    }

    fun transferBoughtToFridge() {
        viewModelScope.launch {
            repository.transferBoughtToFridge(uiState.value.shoppingItems)
                .onSuccess { count ->
                    if (count > 0) {
                        notify("$count article(s) rangé(s) avec date de péremption estimée")
                    } else {
                        notify("Cochez d'abord les articles achetés")
                    }
                }
                .onFailure(::notifyFailure)
        }
    }

    // Planner
    fun setSelectedPlanDay(epochDay: Long) {
        _selectedPlanEpochDay.value = epochDay
    }

    fun assignMeal(epochDay: Long, mealType: MealType, recipe: RecipeWithIngredients) {
        viewModelScope.launch {
            repository.assignMeal(epochDay, mealType, recipe)
                .onSuccess { notify("${recipe.title} ajouté au ${mealType.label.lowercase()}") }
                .onFailure(::notifyFailure)
        }
    }

    fun removePlannedMeal(meal: PlannedMeal) {
        viewModelScope.launch {
            repository.removePlannedMeal(meal.id)
                .onFailure(::notifyFailure)
        }
    }

    fun toggleCompletePlannedMeal(meal: PlannedMeal) {
        viewModelScope.launch {
            repository.completePlannedMeal(meal, uiState.value.availableFridgeItems)
                .onSuccess {
                    if (!meal.isCompleted && meal.recipe != null) {
                        notify("Repas validé ! +${meal.recipe.caloriesPerServing} kcal")
                    }
                }
                .onFailure(::notifyFailure)
        }
    }

    fun generateWeeklyPlan() {
        viewModelScope.launch {
            repository.generateWeeklyPlan(
                startEpochDay = weekStart,
                recipes = uiState.value.recipes,
                fridgeItems = uiState.value.availableFridgeItems,
                existingMeals = uiState.value.weeklyMeals,
                goal = uiState.value.preferences.goal,
                recentRecipeCounts = uiState.value.recentRecipeCounts
            )
                .onSuccess { notify("Planning anti-gaspi varié généré pour 7 jours !") }
                .onFailure(::notifyFailure)
        }
    }

    fun addWeeklyPlanMissingToShopping() {
        viewModelScope.launch {
            val missing = MealPlannerGenerator.computeMissingIngredientsForPlan(
                plannedMeals = uiState.value.weeklyMeals,
                fridgeItems = uiState.value.availableFridgeItems
            )
            if (missing.isEmpty()) {
                notify("Tout est déjà en stock pour votre semaine !")
            } else {
                repository.addMissingIngredientsToShopping(
                    missing = missing,
                    existingShopping = uiState.value.shoppingItems
                )
                    .onSuccess { notify("${missing.size} ingrédient(s) de la semaine ajouté(s) aux courses") }
                    .onFailure(::notifyFailure)
            }
        }
    }

    // Profile & Preferences
    fun saveProfile(
        userName: String,
        goal: GoalType,
        weightKg: Float,
        heightCm: Float,
        age: Int,
        gender: Gender,
        activityLevel: ActivityLevel,
        onboardingCompleted: Boolean? = null,
        seedStarterItems: Boolean = false
    ) {
        viewModelScope.launch {
            repository.saveProfile(
                userName = userName,
                goal = goal,
                weightKg = weightKg,
                heightCm = heightCm,
                age = age,
                gender = gender,
                activityLevel = activityLevel,
                onboardingCompleted = onboardingCompleted,
                seedStarterItems = seedStarterItems
            )
                .onSuccess {
                    if (onboardingCompleted == null) {
                        notify("Profil et objectifs nutritionnels enregistrés")
                    }
                }
                .onFailure(::notifyFailure)
        }
    }

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            repository.setDarkMode(enabled).onFailure(::notifyFailure)
        }
    }

    fun updateNotificationSettings(enabled: Boolean, hour: Int, minute: Int) {
        viewModelScope.launch {
            repository.setNotifications(enabled, hour, minute)
                .onSuccess {
                    if (enabled) {
                        ExpirationReminderScheduler.scheduleDaily(appContext, hour, minute)
                        notify(String.format("Rappel quotidien activé à %02dh%02d", hour, minute))
                    } else {
                        ExpirationReminderScheduler.cancel(appContext)
                        notify("Rappels de péremption désactivés")
                    }
                }
                .onFailure(::notifyFailure)
        }
    }

    private data class BaseData(
        val prefs: UserPreferences?,
        val ingredients: List<IngredientEntityModel>,
        val fridgeItems: List<FridgeItem>,
        val recipes: List<RecipeWithIngredients>,
        val shoppingItems: List<ShoppingItem>
    )

    private data class ExtraData(
        val weeklyLogs: List<MealLogDoc>,
        val weeklyMeals: List<PlannedMeal>,
        val location: StorageLocation?,
        val search: String,
        val filter: RecipeFilter
    )

    private data class UiControlData(
        val planDay: Long,
        val snackbar: String?,
        val streamError: String?,
        val budgetFilter: RecipeBudget?,
        val recipeSearch: String
    )
}
