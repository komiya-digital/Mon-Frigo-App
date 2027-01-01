package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Kitchen
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Kitchen
import androidx.compose.material.icons.rounded.RestaurantMenu
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.model.RecipeWithIngredients
import com.example.data.remote.FirestoreSyncRepository
import com.example.data.remote.SubscriptionRepository
import com.example.ui.MainViewModel
import com.example.ui.MonFrigoUiState
import com.example.ui.SubscriptionUiState
import com.example.ui.SubscriptionViewModel
import com.example.ui.auth.signOutUser
import com.example.ui.screens.AdminScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.InventoryScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.PlannerScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.RecipeDetailSheet
import com.example.ui.screens.ShoppingScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.StepCookingScreen
import com.example.ui.screens.SubscriptionScreen
import com.example.ui.screens.SuggestionsScreen
import com.example.ui.theme.MonFrigoTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth

enum class AppTab(
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
) {
    HOME(R.string.nav_home, Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
    INVENTORY(R.string.nav_inventory, Icons.Rounded.Kitchen, Icons.Outlined.Kitchen, "nav_inventory"),
    RECIPES(R.string.nav_recipes, Icons.Rounded.RestaurantMenu, Icons.Outlined.RestaurantMenu, "nav_recipes"),
    PLANNER(R.string.nav_planner, Icons.Rounded.CalendarMonth, Icons.Outlined.CalendarMonth, "nav_planner"),
    SHOPPING(R.string.nav_shopping, Icons.Rounded.ShoppingCart, Icons.Outlined.ShoppingCart, "nav_shopping")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var showSplash by remember { mutableStateOf(true) }
            Crossfade(
                targetState = showSplash,
                label = "splash_crossfade"
            ) { isSplash ->
                if (isSplash) {
                    MonFrigoTheme(darkTheme = false) {
                        SplashScreen(onFinished = { showSplash = false })
                    }
                } else {
                    AuthGatedApp()
                }
            }
        }
    }
}

@Composable
private fun AuthGatedApp() {
    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }
    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    if (currentUser == null) {
        MonFrigoTheme(darkTheme = false) {
            AuthScreen(
                onAuthSuccess = { currentUser = Firebase.auth.currentUser }
            )
        }
    } else {
        val user = currentUser!!
        key(user.uid) {
            AuthenticatedMonFrigo(user = user)
        }
    }
}

@Composable
private fun AuthenticatedMonFrigo(user: FirebaseUser) {
    val context = LocalContext.current
    val app = context.applicationContext as MonFrigoApp
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val scope = rememberCoroutineScope()

    val viewModel: MainViewModel = viewModel(
        key = user.uid,
        factory = viewModelFactory {
            initializer {
                val repo = FirestoreSyncRepository(
                    localDb = app.localDatabase,
                    firestore = app.firestore,
                    userId = user.uid,
                    defaultDisplayName = user.displayName,
                    defaultEmail = user.email
                )
                MainViewModel(
                    repository = repo,
                    appContext = app,
                    accountDisplayName = user.displayName,
                    accountEmail = user.email
                )
            }
        }
    )

    val resolvedEmail = remember(user.uid, user.email) {
        user.email?.takeIf { it.isNotBlank() }
            ?: user.providerData.firstOrNull { !it.email.isNullOrBlank() }?.email
    }

    val subViewModel: SubscriptionViewModel = viewModel(
        key = "sub_${user.uid}",
        factory = viewModelFactory {
            initializer {
                val subRepo = SubscriptionRepository(
                    firestore = app.firestore,
                    context = app,
                    userId = user.uid,
                    userEmail = resolvedEmail,
                    userName = user.displayName
                )
                SubscriptionViewModel(
                    repository = subRepo,
                    appContext = app,
                    accountEmail = resolvedEmail,
                    isEmailVerified = user.isEmailVerified,
                    firebaseUser = user
                )
            }
        }
    )

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val subState by subViewModel.uiState.collectAsStateWithLifecycle()

    MonFrigoTheme(darkTheme = state.preferences.darkMode) {
        MonFrigoRoot(
            viewModel = viewModel,
            subViewModel = subViewModel,
            state = state,
            subState = subState,
            onSignOut = {
                signOutUser(
                    credentialManager = credentialManager,
                    scope = scope,
                    beforeSignOut = {
                        viewModel.prepareForSignOut()
                        subViewModel.prepareForSignOut()
                    }
                )
            }
        )
    }
}

@Composable
private fun MonFrigoRoot(
    viewModel: MainViewModel,
    subViewModel: SubscriptionViewModel,
    state: MonFrigoUiState,
    subState: SubscriptionUiState,
    onSignOut: () -> Unit
) {
    var activeTab by remember { mutableStateOf(AppTab.HOME) }
    var showProfile by remember { mutableStateOf(false) }
    var showSubscriptions by remember { mutableStateOf(false) }
    var showAdmin by remember { mutableStateOf(false) }
    var detailRecipe by remember { mutableStateOf<RecipeWithIngredients?>(null) }
    var cookingRecipe by remember { mutableStateOf<RecipeWithIngredients?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.snackbarMessage) {
        state.snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearSnackbar()
        }
    }

    LaunchedEffect(state.errorMessage) {
        state.errorMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearError()
        }
    }

    LaunchedEffect(subState.snackbarMessage) {
        subState.snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            subViewModel.clearSnackbar()
        }
    }

    when {
        !state.isProfileLoaded -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                    Text(
                        text = "Ouverture de votre espace sécurisé...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        !state.preferences.onboardingCompleted -> {
            OnboardingScreen(
                initialName = state.preferences.userName.takeUnless { it == "Chef" }.orEmpty(),
                onComplete = { name, goal, weight, height, age, gender, activity, seedStarter ->
                    viewModel.saveProfile(
                        userName = name,
                        goal = goal,
                        weightKg = weight,
                        heightCm = height,
                        age = age,
                        gender = gender,
                        activityLevel = activity,
                        onboardingCompleted = true,
                        seedStarterItems = seedStarter
                    )
                }
            )
        }

        cookingRecipe != null -> {
            val recipe = cookingRecipe!!
            StepCookingScreen(
                recipe = recipe,
                onClose = { cookingRecipe = null },
                onFinishCooking = {
                    viewModel.cookRecipe(recipe)
                    cookingRecipe = null
                }
            )
        }

        showAdmin -> {
            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) }
            ) { innerPadding ->
                Box(modifier = Modifier.fillMaxSize().padding(bottom = innerPadding.calculateBottomPadding())) {
                    AdminScreen(
                        state = subState,
                        onBack = { showAdmin = false },
                        onAssignLink = subViewModel::assignPaymentLink,
                        onApproveOrder = subViewModel::approveOrder,
                        onRejectOrder = subViewModel::rejectOrder,
                        onCancelOrder = subViewModel::cancelOrderByAdmin,
                        onExtendSubscription = subViewModel::extendSubscription,
                        onSuspendSubscription = subViewModel::suspendSubscription,
                        onGrantPremium = subViewModel::grantComplimentaryPremium,
                        onSavePlan = subViewModel::savePlan,
                        onSaveSettings = subViewModel::savePaymentSettings,
                        onSeedDefaults = subViewModel::seedDefaults
                    )
                }
            }
        }

        showSubscriptions -> {
            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) }
            ) { innerPadding ->
                Box(modifier = Modifier.fillMaxSize().padding(bottom = innerPadding.calculateBottomPadding())) {
                    SubscriptionScreen(
                        state = subState,
                        onBack = { showSubscriptions = false },
                        onStartTrial = subViewModel::startSevenDayTrial,
                        onCreateOrder = subViewModel::createOrder,
                        onReportPayment = subViewModel::reportPayment,
                        onCancelOrder = subViewModel::cancelOrder
                    )
                }
            }
        }

        showProfile -> {
            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) }
            ) { innerPadding ->
                Box(modifier = Modifier.fillMaxSize().padding(bottom = innerPadding.calculateBottomPadding())) {
                    ProfileScreen(
                        state = state,
                        subscriptionState = subState,
                        onBack = { showProfile = false },
                        onSaveProfile = { name, goal, weight, height, age, gender, activity ->
                            viewModel.saveProfile(name, goal, weight, height, age, gender, activity)
                        },
                        onToggleDarkMode = viewModel::setDarkMode,
                        onUpdateNotifications = viewModel::updateNotificationSettings,
                        onOpenSubscriptions = { showSubscriptions = true },
                        onStartTrial = subViewModel::startSevenDayTrial,
                        onOpenAdmin = { showAdmin = true },
                        onSignOut = onSignOut
                    )
                }
            }
        }

        else -> {
            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) },
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        AppTab.entries.forEach { tab ->
                            val selected = activeTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { activeTab = tab },
                                icon = {
                                    val iconVector = if (selected) tab.selectedIcon else tab.unselectedIcon
                                    if (tab == AppTab.SHOPPING && state.pendingShoppingCount > 0) {
                                        BadgedBox(
                                            badge = {
                                                Badge(containerColor = MonFrigoTheme.semantic.danger) {
                                                    Text(state.pendingShoppingCount.toString())
                                                }
                                            }
                                        ) {
                                            Icon(iconVector, contentDescription = stringResource(tab.labelRes))
                                        }
                                    } else {
                                        Icon(iconVector, contentDescription = stringResource(tab.labelRes))
                                    }
                                },
                                label = {
                                    Text(
                                        text = stringResource(tab.labelRes),
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MonFrigoTheme.semantic.primaryDeep,
                                    selectedTextColor = MonFrigoTheme.semantic.primaryDeep,
                                    indicatorColor = MonFrigoTheme.semantic.primarySoft
                                ),
                                modifier = Modifier.testTag(tab.tag)
                            )
                        }
                    }
                }
            ) { innerPadding ->
                Crossfade(
                    targetState = activeTab,
                    label = "tab_crossfade",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) { tab ->
                    when (tab) {
                        AppTab.HOME -> DashboardScreen(
                            state = state,
                            isAdmin = subState.isAdmin,
                            onOpenAdmin = { showAdmin = true },
                            onOpenProfile = { showProfile = true },
                            onNavigateInventory = { activeTab = AppTab.INVENTORY },
                            onNavigateRecipes = { activeTab = AppTab.RECIPES },
                            onNavigatePlanner = { activeTab = AppTab.PLANNER },
                            onNavigateShopping = { activeTab = AppTab.SHOPPING },
                            onOpenRecipe = { detailRecipe = it }
                        )

                        AppTab.INVENTORY -> InventoryScreen(
                            state = state,
                            onSelectLocation = viewModel::setSelectedLocation,
                            onSearchChange = viewModel::setInventorySearch,
                            onAddItem = viewModel::addFridgeItem,
                            onImportScannedItems = viewModel::importScannedReceiptItems,
                            onUpdateItem = viewModel::updateFridgeItem,
                            onAdjustQuantity = viewModel::adjustFridgeItemQuantity,
                            onMarkConsumed = viewModel::markItemConsumed,
                            onMarkWasted = viewModel::markItemWasted,
                            onDeleteItem = viewModel::deleteFridgeItem
                        )

                        AppTab.RECIPES -> SuggestionsScreen(
                            state = state,
                            onSelectFilter = viewModel::setRecipeFilter,
                            onSelectBudget = viewModel::setBudgetFilter,
                            onSearchChange = viewModel::setRecipeSearchQuery,
                            onOpenRecipe = { detailRecipe = it }
                        )

                        AppTab.PLANNER -> PlannerScreen(
                            state = state,
                            isPremium = subState.isPremium,
                            canStartTrial = subState.canStartTrial,
                            onOpenSubscriptions = { showSubscriptions = true },
                            onStartTrial = subViewModel::startSevenDayTrial,
                            onSelectDay = viewModel::setSelectedPlanDay,
                            onGeneratePlan = viewModel::generateWeeklyPlan,
                            onAddMissingToShopping = viewModel::addWeeklyPlanMissingToShopping,
                            onAssignMeal = viewModel::assignMeal,
                            onToggleCompleted = viewModel::toggleCompletePlannedMeal,
                            onRemoveMeal = viewModel::removePlannedMeal,
                            onOpenRecipe = { detailRecipe = it }
                        )

                        AppTab.SHOPPING -> ShoppingScreen(
                            state = state,
                            onAddItem = viewModel::addShoppingItem,
                            onToggleItem = viewModel::toggleShoppingItem,
                            onDeleteItem = viewModel::deleteShoppingItem,
                            onTransferBought = viewModel::transferBoughtToFridge
                        )
                    }
                }
            }
        }
    }

    detailRecipe?.let { recipe ->
        RecipeDetailSheet(
            recipe = recipe,
            availableFridgeItems = state.availableFridgeItems,
            onDismiss = { detailRecipe = null },
            onAddMissingToShopping = {
                viewModel.addRecipeMissingToShopping(recipe)
            },
            onStartStepCooking = {
                detailRecipe = null
                cookingRecipe = recipe
            },
            onCookNow = {
                viewModel.cookRecipe(recipe)
                detailRecipe = null
            }
        )
    }
}
