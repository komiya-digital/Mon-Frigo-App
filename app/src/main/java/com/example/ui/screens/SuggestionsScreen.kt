package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.ShoppingBasket
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.RecipeBudget
import com.example.data.model.RecipeFilter
import com.example.data.model.RecipeMatchResult
import com.example.data.model.RecipeWithIngredients
import com.example.data.model.RecommendationTier
import com.example.ui.MonFrigoUiState
import com.example.ui.components.MacroGauge
import com.example.ui.components.MatchBar
import com.example.ui.components.RecipePhoto
import com.example.ui.components.StitchCard
import com.example.ui.theme.MonFrigoTheme

@Composable
fun SuggestionsScreen(
    state: MonFrigoUiState,
    onSelectFilter: (RecipeFilter) -> Unit,
    onSelectBudget: (RecipeBudget?) -> Unit,
    onSearchChange: (String) -> Unit,
    onOpenRecipe: (RecipeWithIngredients) -> Unit,
    modifier: Modifier = Modifier
) {
    val sem = MonFrigoTheme.semantic
    val featured = state.rankedRecipes.firstOrNull()
    val readyOthers = state.readyToCookRecipes.filter { it.recipe.id != featured?.recipe?.id }
    val almostOthers = state.almostReadyRecipes.filter { it.recipe.id != featured?.recipe?.id }
    val discoverOthers = state.toDiscoverRecipes.filter { it.recipe.id != featured?.recipe?.id }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 6.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Idées Recettes",
                        style = MaterialTheme.typography.headlineLarge
                    )
                    Text(
                        text = "${state.recipes.size} recettes vérifiées · classées selon vos stocks et objectifs.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Search bar (title, origin, ingredient)
            OutlinedTextField(
                value = state.recipeSearchQuery,
                onValueChange = onSearchChange,
                placeholder = { Text("Rechercher (attiéké, yassa, igname...)") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = "Rechercher") },
                trailingIcon = {
                    if (state.recipeSearchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchChange("") }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Effacer la recherche")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = sem.cardBorder,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedContainerColor = MaterialTheme.colorScheme.surface
                ),
                modifier = Modifier.fillMaxWidth().testTag("recipe_search_input")
            )

            // Cuisine, Goal & Nutrition Filter Chips
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(RecipeFilter.entries) { filter ->
                    FilterChip(
                        selected = state.selectedRecipeFilter == filter,
                        onClick = { onSelectFilter(filter) },
                        label = { Text(filter.label) },
                        modifier = Modifier.testTag("recipe_filter_${filter.name.lowercase()}")
                    )
                }
            }

            // Compact Budget Preference Row
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Budget max :",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                RecipeBudget.entries.forEach { budget ->
                    val selected = state.selectedBudgetFilter == budget
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectBudget(budget) },
                        label = { Text("${budget.shortLabel} ${budget.label}", style = MaterialTheme.typography.labelSmall) },
                        modifier = Modifier.testTag("recipe_budget_${budget.name.lowercase()}")
                    )
                }
            }
        }

        if (state.rankedRecipes.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(36.dp)
                    )
                    Text(
                        text = "Aucune recette ne correspond à vos filtres.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                featured?.let { top ->
                    item(key = "featured_${top.recipe.id}") {
                        FeaturedRecipeCard(
                            result = top,
                            onClick = { onOpenRecipe(top.recipe) }
                        )
                    }
                }

                // Section 1: Prêts à cuisiner
                if (readyOthers.isNotEmpty()) {
                    item(key = "header_ready") {
                        TierHeader(
                            tier = RecommendationTier.READY_TO_COOK,
                            count = readyOthers.size,
                            icon = Icons.Rounded.CheckCircle,
                            tint = sem.primaryDeep,
                            softBg = sem.primarySoft
                        )
                    }
                    items(readyOthers, key = { "ready_${it.recipe.id}" }) { result ->
                        CompactRecipeCard(result = result, onClick = { onOpenRecipe(result.recipe) })
                    }
                }

                // Section 2: Presque prêts
                if (almostOthers.isNotEmpty()) {
                    item(key = "header_almost") {
                        TierHeader(
                            tier = RecommendationTier.ALMOST_READY,
                            count = almostOthers.size,
                            icon = Icons.Rounded.ShoppingBasket,
                            tint = sem.warning,
                            softBg = sem.warningSoft
                        )
                    }
                    items(almostOthers, key = { "almost_${it.recipe.id}" }) { result ->
                        CompactRecipeCard(result = result, onClick = { onOpenRecipe(result.recipe) })
                    }
                }

                // Section 3: À découvrir
                if (discoverOthers.isNotEmpty()) {
                    item(key = "header_discover") {
                        TierHeader(
                            tier = RecommendationTier.TO_DISCOVER,
                            count = discoverOthers.size,
                            icon = Icons.Rounded.Explore,
                            tint = sem.protein,
                            softBg = sem.proteinSoft
                        )
                    }
                    items(discoverOthers, key = { "discover_${it.recipe.id}" }) { result ->
                        CompactRecipeCard(result = result, onClick = { onOpenRecipe(result.recipe) })
                    }
                }
            }
        }
    }
}

@Composable
private fun TierHeader(
    tier: RecommendationTier,
    count: Int,
    icon: ImageVector,
    tint: Color,
    softBg: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(shape = RoundedCornerShape(12.dp), color = softBg) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.padding(8.dp).size(18.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = tier.label,
                    style = MaterialTheme.typography.headlineSmall
                )
                Surface(shape = RoundedCornerShape(999.dp), color = softBg) {
                    Text(
                        text = "$count",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = tint,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Text(
                text = tier.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun FeaturedRecipeCard(
    result: RecipeMatchResult,
    onClick: () -> Unit
) {
    val sem = MonFrigoTheme.semantic
    val recipe = result.recipe

    StitchCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().testTag("featured_recipe_card")
    ) {
        Box {
            RecipePhoto(
                imageKey = recipe.imageKey,
                imageUrl = recipe.imageUrl,
                contentDescription = recipe.title,
                modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f)
            )
            Row(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.primary
                ) {
                    Text(
                        text = "TOP · ${result.tier.label.uppercase()}",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
                if (result.hasUrgentItems) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = sem.warning
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.Eco, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
                            Text(
                                text = "ANTI-GASPI",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(shape = RoundedCornerShape(999.dp), color = sem.subtleSurface) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Rounded.Public, contentDescription = null, modifier = Modifier.size(12.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            text = recipe.origin,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Surface(shape = RoundedCornerShape(999.dp), color = sem.primarySoft) {
                    Text(
                        text = recipe.style.label,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = sem.primaryDeep
                    )
                }
                Surface(shape = RoundedCornerShape(999.dp), color = sem.subtleSurface) {
                    Text(
                        text = recipe.budgetLevel.shortLabel,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Text(text = recipe.title, style = MaterialTheme.typography.headlineMedium)
            Text(
                text = recipe.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            MatchBar(percentage = result.matchPercentage)
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Rounded.Schedule, contentDescription = null, modifier = Modifier.size(15.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("${recipe.totalTimeMin} min", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Rounded.Restaurant, contentDescription = null, modifier = Modifier.size(15.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("${recipe.caloriesPerServing} kcal / portion", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            MacroGauge(
                proteinG = recipe.proteinPerServing,
                carbsG = recipe.carbsPerServing,
                fatG = recipe.fatPerServing
            )
        }
    }
}

@Composable
private fun CompactRecipeCard(
    result: RecipeMatchResult,
    onClick: () -> Unit
) {
    val sem = MonFrigoTheme.semantic
    val recipe = result.recipe

    StitchCard(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RecipePhoto(
                imageKey = recipe.imageKey,
                imageUrl = recipe.imageUrl,
                contentDescription = recipe.title,
                modifier = Modifier
                    .size(92.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = recipe.title,
                        style = MaterialTheme.typography.titleSmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(shape = RoundedCornerShape(999.dp), color = sem.subtleSurface) {
                        Text(
                            text = recipe.budgetLevel.shortLabel,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "${recipe.origin} · ${recipe.totalTimeMin}m · ${recipe.caloriesPerServing} kcal",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (result.hasUrgentItems) {
                        Surface(shape = RoundedCornerShape(999.dp), color = sem.warningSoft) {
                            Text(
                                text = "Anti-gaspi",
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = sem.warning
                            )
                        }
                    }
                }
                MatchBar(percentage = result.matchPercentage)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val statusText = when {
                        result.missingIngredients.isEmpty() -> "Prêt à cuisiner · ${recipe.proteinPerServing.toInt()}g prot."
                        result.partialIngredientsCount > 0 -> "${result.missingCount} manque/insuff. · ${recipe.proteinPerServing.toInt()}g prot."
                        else -> "${result.missingCount} manquant(s) · ${recipe.proteinPerServing.toInt()}g prot."
                    }
                    Text(
                        text = statusText,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = if (result.missingIngredients.isEmpty()) sem.primaryDeep else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    if (result.historyPenalty > 0) {
                        Spacer(modifier = Modifier.size(2.dp))
                        Icon(
                            Icons.Rounded.History,
                            contentDescription = "Cuisiné récemment",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }
        }
    }
}
