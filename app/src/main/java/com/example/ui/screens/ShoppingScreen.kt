package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckBox
import androidx.compose.material.icons.rounded.CheckBoxOutlineBlank
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Kitchen
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.model.IngredientCategory
import com.example.data.model.MeasurementUnit
import com.example.data.model.ShoppingItem
import com.example.data.model.formatQuantity
import com.example.ui.MonFrigoUiState
import com.example.ui.components.StitchCard
import com.example.ui.theme.MonFrigoTheme

@Composable
fun ShoppingScreen(
    state: MonFrigoUiState,
    onAddItem: (String, Double, MeasurementUnit, IngredientCategory) -> Unit,
    onToggleItem: (ShoppingItem) -> Unit,
    onDeleteItem: (ShoppingItem) -> Unit,
    onTransferBought: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sem = MonFrigoTheme.semantic
    var newName by remember { mutableStateOf("") }
    var newQty by remember { mutableStateOf("1") }
    var newUnit by remember { mutableStateOf(MeasurementUnit.PIECE) }
    var newCategory by remember { mutableStateOf(IngredientCategory.LEGUMES) }

    val groupedItems = remember(state.shoppingItems) {
        state.shoppingItems
            .groupBy { it.category }
            .entries
            .sortedBy { it.key.order }
    }

    Box(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Column(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Liste de Courses", style = MaterialTheme.typography.headlineLarge)

                if (state.shoppingItems.isNotEmpty()) {
                    StitchCard(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            ShoppingStat(state.pendingShoppingCount.toString(), "À acheter", MaterialTheme.colorScheme.onSurface)
                            ShoppingStat(state.boughtShoppingCount.toString(), "Achetés", sem.primaryDeep)
                            ShoppingStat(state.shoppingItems.size.toString(), "Total", MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }

                // Add bar with quantity, unit & category
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = newName,
                        onValueChange = { newName = it },
                        placeholder = { Text("Ajouter un article...") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f).testTag("shopping_name_input")
                    )
                    OutlinedTextField(
                        value = newQty,
                        onValueChange = { newQty = it.filter { c -> c.isDigit() || c == '.' } },
                        placeholder = { Text("1") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.width(68.dp)
                    )
                    Surface(
                        onClick = {
                            if (newName.isNotBlank()) {
                                onAddItem(
                                    newName.trim(),
                                    newQty.toDoubleOrNull()?.takeIf { it > 0 } ?: 1.0,
                                    newUnit,
                                    newCategory
                                )
                                newName = ""
                                newQty = "1"
                            }
                        },
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(52.dp).testTag("shopping_add_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.Add, contentDescription = "Ajouter aux courses", tint = MaterialTheme.colorScheme.onPrimary)
                        }
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(MeasurementUnit.entries) { u ->
                        FilterChip(
                            selected = newUnit == u,
                            onClick = { newUnit = u },
                            label = { Text(u.short) }
                        )
                    }
                    items(IngredientCategory.entries.take(6)) { c ->
                        FilterChip(
                            selected = newCategory == c,
                            onClick = { newCategory = c },
                            label = { Text(c.label) }
                        )
                    }
                }
            }

            if (state.shoppingItems.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxWidth().weight(1f).padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Rounded.ShoppingCart,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(48.dp)
                        )
                        Text("Liste de courses vide", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "Ajoutez des articles manuellement ou depuis une recette ou votre planning.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 92.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    groupedItems.forEach { (category, itemsInCat) ->
                        item(key = "header_${category.name}") {
                            Text(
                                text = category.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = sem.primaryDeep,
                                modifier = Modifier.padding(top = 8.dp, bottom = 2.dp)
                            )
                        }
                        items(itemsInCat, key = { it.id }) { item ->
                            ShoppingItemRow(
                                item = item,
                                onToggle = { onToggleItem(item) },
                                onDelete = { onDeleteItem(item) }
                            )
                        }
                    }
                }
            }
        }

        if (state.boughtShoppingCount > 0) {
            Button(
                onClick = onTransferBought,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(54.dp)
                    .testTag("shopping_transfer_button")
            ) {
                Icon(Icons.Rounded.Kitchen, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "Ranger ${state.boughtShoppingCount} article(s) au frigo",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun ShoppingStat(value: String, label: String, color: androidx.compose.ui.graphics.Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.headlineMedium, color = color, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun ShoppingItemRow(
    item: ShoppingItem,
    onToggle: () -> Unit,
    onDelete: () -> Unit
) {
    val sem = MonFrigoTheme.semantic
    StitchCard(
        onClick = onToggle,
        containerColor = if (item.isBought) sem.primarySoft.copy(alpha = 0.5f) else MaterialTheme.colorScheme.surface,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 4.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onToggle) {
                Icon(
                    imageVector = if (item.isBought) Icons.Rounded.CheckBox else Icons.Rounded.CheckBoxOutlineBlank,
                    contentDescription = if (item.isBought) "Acheté" else "À acheter",
                    tint = if (item.isBought) sem.primaryDeep else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.customName,
                    style = MaterialTheme.typography.bodyLarge,
                    textDecoration = if (item.isBought) TextDecoration.LineThrough else null,
                    color = if (item.isBought) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${formatQuantity(item.quantity)} ${item.unit.short}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Rounded.Close,
                    contentDescription = "Supprimer ${item.customName}",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}
