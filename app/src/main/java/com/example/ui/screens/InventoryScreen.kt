package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.Kitchen
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.FridgeItem
import com.example.data.model.IngredientEntityModel
import com.example.data.model.MeasurementUnit
import com.example.data.model.StorageLocation
import com.example.data.model.formatQuantity
import com.example.domain.DateUtils
import com.example.domain.ScannedReceiptItem
import com.example.ui.MonFrigoUiState
import com.example.ui.components.ExpiryBadge
import com.example.ui.components.StitchCard
import com.example.ui.components.locationColor
import com.example.ui.theme.MonFrigoTheme

@Composable
fun InventoryScreen(
    state: MonFrigoUiState,
    onSelectLocation: (StorageLocation?) -> Unit,
    onSearchChange: (String) -> Unit,
    onAddItem: (String?, String, Double, MeasurementUnit, StorageLocation, Long) -> Unit,
    onImportScannedItems: (List<ScannedReceiptItem>) -> Unit = {},
    onUpdateItem: (FridgeItem) -> Unit,
    onAdjustQuantity: (FridgeItem, Double) -> Unit,
    onMarkConsumed: (FridgeItem) -> Unit,
    onMarkWasted: (FridgeItem) -> Unit,
    onDeleteItem: (FridgeItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val sem = MonFrigoTheme.semantic
    var showAddSheet by remember { mutableStateOf(false) }
    var showReceiptScanner by remember { mutableStateOf(false) }
    var editingItem by remember { mutableStateOf<FridgeItem?>(null) }
    var pendingDelete by remember { mutableStateOf<FridgeItem?>(null) }

    val filteredItems = remember(
        state.availableFridgeItems,
        state.selectedLocation,
        state.inventorySearch
    ) {
        state.availableFridgeItems
            .filter { item ->
                val matchLoc = state.selectedLocation == null || item.location == state.selectedLocation
                val q = state.inventorySearch.trim()
                val matchSearch = q.isEmpty() || item.customName.contains(q, ignoreCase = true)
                matchLoc && matchSearch
            }
            .sortedBy { it.expirationDateEpochDay }
    }

    val urgentCount = state.availableFridgeItems.count { DateUtils.daysUntil(it.expirationDateEpochDay) <= 2 }

    Box(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Mon Stock",
                            style = MaterialTheme.typography.headlineLarge
                        )
                        Text(
                            text = "${filteredItems.size} aliment(s)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Surface(
                        onClick = { showReceiptScanner = true },
                        shape = RoundedCornerShape(14.dp),
                        color = sem.primarySoft,
                        border = BorderStroke(1.dp, sem.primaryDeep.copy(alpha = 0.25f)),
                        modifier = Modifier.testTag("inventory_scan_receipt_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                Icons.Rounded.DocumentScanner,
                                contentDescription = "Scanner un reçu de caisse",
                                tint = sem.primaryDeep,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Scanner reçu",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = sem.primaryDeep
                            )
                        }
                    }
                }

                if (urgentCount > 0) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = sem.warningSoft,
                        border = BorderStroke(1.dp, sem.warning.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = sem.warning, modifier = Modifier.size(18.dp))
                            Text(
                                text = "$urgentCount aliment(s) à cuisiner dans les 48 heures",
                                style = MaterialTheme.typography.labelMedium,
                                color = sem.warning
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = state.inventorySearch,
                    onValueChange = onSearchChange,
                    placeholder = { Text("Rechercher un aliment...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (state.inventorySearch.isNotEmpty()) {
                            IconButton(onClick = { onSearchChange("") }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Effacer la recherche")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().testTag("inventory_search_input")
                )

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = state.selectedLocation == null,
                            onClick = { onSelectLocation(null) },
                            label = { Text("Tous (${state.availableFridgeItems.size})") }
                        )
                    }
                    items(StorageLocation.entries) { loc ->
                        val count = state.availableFridgeItems.count { it.location == loc }
                        FilterChip(
                            selected = state.selectedLocation == loc,
                            onClick = { onSelectLocation(loc) },
                            label = { Text("${loc.label} ($count)") }
                        )
                    }
                }
            }

            if (filteredItems.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Rounded.Kitchen,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(48.dp)
                        )
                        Text(
                            text = "Aucun aliment trouvé",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Ajoutez des produits avec le bouton + pour obtenir des idées de recettes.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredItems, key = { it.id }) { item ->
                        InventoryItemCard(
                            item = item,
                            onEdit = { editingItem = item },
                            onDecrement = { onAdjustQuantity(item, -1.0) },
                            onIncrement = { onAdjustQuantity(item, 1.0) },
                            onDelete = { pendingDelete = item }
                        )
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = { showAddSheet = true },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .testTag("inventory_add_fab")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(Icons.Rounded.Add, contentDescription = null)
                Text("Ajouter", fontWeight = FontWeight.Bold)
            }
        }
    }

    if (showAddSheet) {
        FridgeItemEditorSheet(
            existingItem = null,
            catalog = state.ingredients,
            onDismiss = { showAddSheet = false },
            onSaveNew = { ingId, name, qty, unit, loc, expDay ->
                onAddItem(ingId, name, qty, unit, loc, expDay)
                showAddSheet = false
            },
            onSaveEdit = {},
            onMarkConsumed = null,
            onMarkWasted = null
        )
    }

    if (showReceiptScanner) {
        ReceiptScannerSheet(
            catalog = state.ingredients,
            onDismiss = { showReceiptScanner = false },
            onImportItems = { scanned ->
                onImportScannedItems(scanned)
                showReceiptScanner = false
            }
        )
    }

    editingItem?.let { current ->
        FridgeItemEditorSheet(
            existingItem = current,
            catalog = state.ingredients,
            onDismiss = { editingItem = null },
            onSaveNew = { _, _, _, _, _, _ -> },
            onSaveEdit = { updated ->
                onUpdateItem(updated)
                editingItem = null
            },
            onMarkConsumed = {
                onMarkConsumed(current)
                editingItem = null
            },
            onMarkWasted = {
                onMarkWasted(current)
                editingItem = null
            }
        )
    }

    pendingDelete?.let { item ->
        AlertDialog(
            onDismissRequest = { pendingDelete = null },
            title = { Text("Supprimer « ${item.customName} » ?") },
            text = { Text("Cet aliment sera retiré définitivement de votre stock.") },
            confirmButton = {
                TextButton(onClick = {
                    onDeleteItem(item)
                    pendingDelete = null
                }) {
                    Text("Supprimer", color = sem.danger)
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingDelete = null }) { Text("Annuler") }
            }
        )
    }
}

@Composable
private fun InventoryItemCard(
    item: FridgeItem,
    onEdit: () -> Unit,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit,
    onDelete: () -> Unit
) {
    val locColor = locationColor(item.location)
    val locIcon = when (item.location) {
        StorageLocation.FRIDGE -> Icons.Rounded.Kitchen
        StorageLocation.FREEZER -> Icons.Rounded.AcUnit
        StorageLocation.PANTRY -> Icons.Rounded.Inventory2
    }

    StitchCard(onClick = onEdit, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, top = 10.dp, bottom = 10.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(locColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(locIcon, contentDescription = item.location.label, tint = locColor, modifier = Modifier.size(20.dp))
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = item.customName,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ExpiryBadge(expirationEpochDay = item.expirationDateEpochDay)
                    Text(
                        text = item.location.label,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Accessible 48.dp touch targets for stepper and delete
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onDecrement) {
                    Icon(Icons.Rounded.Remove, contentDescription = "Diminuer quantité", modifier = Modifier.size(18.dp))
                }
                Text(
                    text = "${formatQuantity(item.quantity)} ${item.unit.short}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
                IconButton(onClick = onIncrement) {
                    Icon(Icons.Rounded.Add, contentDescription = "Augmenter quantité", modifier = Modifier.size(18.dp))
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Rounded.DeleteOutline,
                        contentDescription = "Supprimer ${item.customName}",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FridgeItemEditorSheet(
    existingItem: FridgeItem?,
    catalog: List<IngredientEntityModel>,
    onDismiss: () -> Unit,
    onSaveNew: (String?, String, Double, MeasurementUnit, StorageLocation, Long) -> Unit,
    onSaveEdit: (FridgeItem) -> Unit,
    onMarkConsumed: (() -> Unit)?,
    onMarkWasted: (() -> Unit)?
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val today = remember { DateUtils.todayEpochDay() }
    val sem = MonFrigoTheme.semantic

    var name by remember { mutableStateOf(existingItem?.customName ?: "") }
    var selectedIngredientId by remember { mutableStateOf(existingItem?.ingredientId) }
    var quantityText by remember {
        mutableStateOf(existingItem?.let { formatQuantity(it.quantity).replace(",", ".") } ?: "1")
    }
    var unit by remember { mutableStateOf(existingItem?.unit ?: MeasurementUnit.PIECE) }
    var location by remember { mutableStateOf(existingItem?.location ?: StorageLocation.FRIDGE) }
    var expirationEpochDay by remember {
        mutableLongStateOf(existingItem?.expirationDateEpochDay ?: (today + 7))
    }
    var showDatePicker by remember { mutableStateOf(false) }

    val autocompleteMatches = remember(name, catalog, selectedIngredientId) {
        if (existingItem != null || name.isBlank()) {
            emptyList()
        } else {
            catalog
                .filter { it.name.contains(name.trim(), ignoreCase = true) }
                .take(8)
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = if (existingItem == null) "Ajouter au stock" else "Modifier l'aliment",
                style = MaterialTheme.typography.headlineMedium
            )

            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                    selectedIngredientId = null
                },
                label = { Text("Nom de l'aliment") },
                placeholder = { Text("Ex : Tomates, Saumon, Riz...") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().testTag("item_name_input")
            )

            // Real autocomplete over the 370-ingredient offline reference catalog
            if (autocompleteMatches.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = sem.subtleSurface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        autocompleteMatches.forEachIndexed { idx, ing ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        name = ing.name
                                        selectedIngredientId = ing.id
                                        unit = ing.defaultUnit
                                        location = ing.category.defaultLocation
                                        expirationEpochDay = today + ing.shelfLifeDaysDefault
                                    }
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                    Text(
                                        ing.name,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Medium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        "${ing.caloriesPer100g.toInt()} kcal/100g · ${ing.prepStateLabel}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Text(
                                    "+${ing.shelfLifeDaysDefault}j",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = sem.primaryDeep,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            if (idx < autocompleteMatches.lastIndex) {
                                HorizontalDivider(color = sem.cardBorder)
                            }
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = quantityText,
                    onValueChange = { quantityText = it.filter { c -> c.isDigit() || c == '.' } },
                    label = { Text("Quantité") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.width(120.dp)
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(MeasurementUnit.entries) { u ->
                        FilterChip(
                            selected = unit == u,
                            onClick = { unit = u },
                            label = { Text(u.short) }
                        )
                    }
                }
            }

            Text("Emplacement", style = MaterialTheme.typography.titleSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StorageLocation.entries.forEach { loc ->
                    FilterChip(
                        selected = location == loc,
                        onClick = { location = loc },
                        label = { Text(loc.label) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Text("Date de péremption", style = MaterialTheme.typography.titleSmall)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { showDatePicker = true },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Rounded.CalendarToday, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(DateUtils.formatShortDate(expirationEpochDay))
                }
                listOf(2L to "+2j", 5L to "+5j", 14L to "+14j").forEach { (days, label) ->
                    FilterChip(
                        selected = expirationEpochDay == today + days,
                        onClick = { expirationEpochDay = today + days },
                        label = { Text(label) }
                    )
                }
            }

            if (existingItem != null && onMarkConsumed != null && onMarkWasted != null) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = onMarkConsumed,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = sem.primaryDeep, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Consommé", color = sem.primaryDeep)
                    }
                    OutlinedButton(
                        onClick = onMarkWasted,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Gaspillé", color = sem.danger)
                    }
                }
            }

            Button(
                onClick = {
                    val qty = quantityText.toDoubleOrNull()?.takeIf { it > 0 } ?: 1.0
                    if (name.isNotBlank()) {
                        if (existingItem == null) {
                            onSaveNew(selectedIngredientId, name.trim(), qty, unit, location, expirationEpochDay)
                        } else {
                            onSaveEdit(
                                existingItem.copy(
                                    ingredientId = selectedIngredientId,
                                    customName = name.trim(),
                                    quantity = qty,
                                    unit = unit,
                                    location = location,
                                    expirationDateEpochDay = expirationEpochDay
                                )
                            )
                        }
                    }
                },
                enabled = name.isNotBlank(),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("save_fridge_item_button")
            ) {
                Text(
                    text = if (existingItem == null) "Enregistrer dans le stock" else "Mettre à jour",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = DateUtils.epochDayToMillis(expirationEpochDay)
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        expirationEpochDay = DateUtils.millisToEpochDay(it)
                    }
                    showDatePicker = false
                }) { Text("Valider") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Annuler") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
