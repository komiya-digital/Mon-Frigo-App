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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.RecipeFilter
import com.example.data.model.RecipeMatchResult
import com.example.data.model.RecipeWithIngredients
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
    onOpenRecipe: (RecipeWithIngredients) -> Unit,
    modifier: Modifier = Modifier
) {
    val sem = MonFrigoTheme.semantic
    val featured = state.rankedRecipes.firstOrNull()
    val others = state.rankedRecipes.drop(1)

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
            Text(
                text = "Idées Recettes",
                style = MaterialTheme.typography.headlineLarge
            )
            Text(
                text = "Classées selon votre frigo, les urgences et votre objectif.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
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
        }

        if (state.rankedRecipes.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Aucune recette ne correspond à ce filtre.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 24.dp),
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
                if (others.isNotEmpty()) {
                    item {
                        Text(
                            text = "Autres suggestions (${others.size})",
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
                items(others, key = { it.recipe.id }) { result ->
                    CompactRecipeCard(
                        result = result,
                        onClick = { onOpenRecipe(result.recipe) }
                    )
                }
            }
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
                        text = "TOP SUGGESTION",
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
                            Icon(Icons.Rounded.Eco, contentDescription = null, tint = MaterialTheme.colorScheme.onTertiary, modifier = Modifier.size(12.dp))
                            Text(
                                text = "ANTI-GASPI",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiary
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
                contentDescription = recipe.title,
                modifier = Modifier
                    .size(86.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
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
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "${recipe.totalTimeMin} min · ${recipe.caloriesPerServing} kcal",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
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
                Text(
                    text = if (result.missingIngredients.isEmpty()) {
                        "Tous les ingrédients en stock"
                    } else {
                        "${result.missingIngredients.size} manquant(s) · ${recipe.proteinPerServing.toInt()}g prot."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = if (result.missingIngredients.isEmpty()) sem.primaryDeep else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
