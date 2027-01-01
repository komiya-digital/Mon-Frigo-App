package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.Kitchen
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.IngredientEntityModel
import com.example.data.model.StorageLocation
import com.example.data.model.formatQuantity
import com.example.domain.DateUtils
import com.example.domain.ReceiptParser
import com.example.domain.ScannedReceiptItem
import com.example.ui.components.ReceiptScannerHelper
import com.example.ui.components.locationColor
import com.example.ui.theme.MonFrigoTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReceiptScannerSheet(
    catalog: List<IngredientEntityModel>,
    onDismiss: () -> Unit,
    onImportItems: (List<ScannedReceiptItem>) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val sem = MonFrigoTheme.semantic
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var isScanning by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var rawText by remember { mutableStateOf("") }
    var showPasteBox by remember { mutableStateOf(false) }
    var pendingCaptureUri by remember { mutableStateOf<Uri?>(null) }
    var scannedItems by remember { mutableStateOf<List<ScannedReceiptItem>>(emptyList()) }

    fun processImageUri(uri: Uri) {
        scope.launch {
            isScanning = true
            errorMessage = null
            ReceiptScannerHelper.recognizeTextFromUri(context, uri)
                .onSuccess { text ->
                    rawText = text
                    val parsed = ReceiptParser.parseReceiptText(text, catalog)
                    scannedItems = parsed
                    if (parsed.isEmpty()) {
                        errorMessage = "Aucun article alimentaire détecté. Essayez une photo plus nette ou collez le texte du reçu."
                        showPasteBox = true
                    } else {
                        showPasteBox = false
                    }
                }
                .onFailure {
                    errorMessage = "Impossible de lire l'image. Essayez d'importer une photo nette ou de saisir le texte."
                    showPasteBox = true
                }
            isScanning = false
        }
    }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) processImageUri(uri)
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        val uri = pendingCaptureUri
        if (success && uri != null) {
            processImageUri(uri)
        }
    }

    val selectedItems = scannedItems.filter { it.isSelected }
    val groupedByLocation = remember(scannedItems) {
        listOf(StorageLocation.FRIDGE, StorageLocation.PANTRY, StorageLocation.FREEZER)
            .map { loc -> loc to scannedItems.filter { it.location == loc } }
            .filter { it.second.isNotEmpty() }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Title bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(sem.primarySoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Rounded.DocumentScanner,
                            contentDescription = null,
                            tint = sem.primaryDeep,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = "Scanner un reçu",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Tri auto : Frigo, Placards & Congélateur",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Rounded.Close, contentDescription = "Fermer")
                }
            }

            // Capture source actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        runCatching { ReceiptScannerHelper.createTempCaptureUri(context) }
                            .onSuccess { uri ->
                                pendingCaptureUri = uri
                                cameraLauncher.launch(uri)
                            }
                            .onFailure {
                                errorMessage = "Appareil photo indisponible sur cet appareil."
                            }
                    },
                    enabled = !isScanning,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("receipt_camera_button")
                ) {
                    Icon(Icons.Rounded.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Photo", maxLines = 1)
                }

                OutlinedButton(
                    onClick = {
                        photoPickerLauncher.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                    enabled = !isScanning,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("receipt_gallery_button")
                ) {
                    Icon(Icons.Rounded.PhotoLibrary, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Galerie", maxLines = 1)
                }

                OutlinedButton(
                    onClick = { showPasteBox = !showPasteBox },
                    enabled = !isScanning,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("receipt_paste_toggle")
                ) {
                    Icon(Icons.Rounded.EditNote, contentDescription = "Coller le texte", modifier = Modifier.size(20.dp))
                }
            }

            if (isScanning) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = sem.primarySoft.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.5.dp)
                        Text(
                            text = "Analyse du ticket hors ligne en cours…",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            errorMessage?.let { msg ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = sem.warningSoft,
                    border = BorderStroke(1.dp, sem.warning.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = msg,
                        style = MaterialTheme.typography.bodySmall,
                        color = sem.warning,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            if (showPasteBox) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = rawText,
                        onValueChange = { rawText = it },
                        label = { Text("Texte du reçu (1 article par ligne)") },
                        placeholder = { Text("Ex :\n2x Yaourt nature 500g\nRiz basmati 1kg 1200 FCFA\nPoulet surgelé 800g") },
                        minLines = 3,
                        maxLines = 5,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("receipt_text_input")
                    )
                    Button(
                        onClick = {
                            errorMessage = null
                            val parsed = ReceiptParser.parseReceiptText(rawText, catalog)
                            scannedItems = parsed
                            if (parsed.isEmpty()) {
                                errorMessage = "Aucun aliment reconnu dans ce texte."
                            } else {
                                showPasteBox = false
                            }
                        },
                        enabled = rawText.isNotBlank(),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .align(Alignment.End)
                            .heightIn(min = 48.dp)
                            .testTag("receipt_parse_text_button")
                    ) {
                        Text("Analyser les lignes")
                    }
                }
            }

            if (scannedItems.isEmpty() && !isScanning && !showPasteBox) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Comment ça marche ?",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "1. Prenez en photo ou importez un ticket de caisse (100 % hors ligne sur l'appareil).",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "2. Les articles détectés sont classés automatiquement dans Frigo, Placards ou Congélateur.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "3. Ajustez un emplacement ou décochez un élément avant l'ajout au stock.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (scannedItems.isNotEmpty()) {
                // Summary bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${selectedItems.size} / ${scannedItems.size} article(s) prêt(s)",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    TextButton(
                        onClick = {
                            val allSelected = scannedItems.all { it.isSelected }
                            scannedItems = scannedItems.map { it.copy(isSelected = !allSelected) }
                        }
                    ) {
                        Text(if (scannedItems.all { it.isSelected }) "Tout décocher" else "Tout cocher")
                    }
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 320.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    groupedByLocation.forEach { (location, groupItems) ->
                        item(key = "header_${location.name}") {
                            val locColor = locationColor(location)
                            val icon = when (location) {
                                StorageLocation.FRIDGE -> Icons.Rounded.Kitchen
                                StorageLocation.PANTRY -> Icons.Rounded.Inventory2
                                StorageLocation.FREEZER -> Icons.Rounded.AcUnit
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                Icon(icon, contentDescription = null, tint = locColor, modifier = Modifier.size(18.dp))
                                Text(
                                    text = "${location.label} (${groupItems.size})",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = locColor,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        items(groupItems, key = { it.id }) { item ->
                            val matchedInfo = remember(item.ingredientId, catalog) {
                                catalog.find { it.id == item.ingredientId }
                            }
                            ScannedReceiptItemCard(
                                item = item,
                                matchedIngredient = matchedInfo,
                                onToggleSelect = {
                                    scannedItems = scannedItems.map {
                                        if (it.id == item.id) it.copy(isSelected = !it.isSelected) else it
                                    }
                                },
                                onChangeLocation = { newLoc ->
                                    val today = DateUtils.todayEpochDay()
                                    val defaultDays = when (newLoc) {
                                        StorageLocation.FREEZER -> 90L
                                        StorageLocation.FRIDGE -> catalog.find { it.id == item.ingredientId }?.shelfLifeDaysDefault?.toLong() ?: 6L
                                        StorageLocation.PANTRY -> maxOf(catalog.find { it.id == item.ingredientId }?.shelfLifeDaysDefault?.toLong() ?: 180L, 14L)
                                    }
                                    scannedItems = scannedItems.map {
                                        if (it.id == item.id) {
                                            it.copy(location = newLoc, expirationDateEpochDay = today + defaultDays)
                                        } else it
                                    }
                                }
                            )
                        }
                    }
                }

                Button(
                    onClick = { onImportItems(selectedItems) },
                    enabled = selectedItems.isNotEmpty(),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("receipt_import_button")
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Ajouter ${selectedItems.size} article(s) au stock",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun ScannedReceiptItemCard(
    item: ScannedReceiptItem,
    matchedIngredient: IngredientEntityModel? = null,
    onToggleSelect: () -> Unit,
    onChangeLocation: (StorageLocation) -> Unit
) {
    val daysLeft = DateUtils.daysUntil(item.expirationDateEpochDay)
    val subtitle = buildString {
        append("${formatQuantity(item.quantity)} ${item.unit.short} • DLC est. +${daysLeft} j")
        if (matchedIngredient != null) {
            append(" • ${matchedIngredient.caloriesPer100g.toInt()} kcal/100g")
        }
    }
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if (item.isSelected) 0.45f else 0.2f),
        border = BorderStroke(
            1.dp,
            if (item.isSelected) locationColor(item.location).copy(alpha = 0.45f)
            else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(
                    checked = item.isSelected,
                    onCheckedChange = { onToggleSelect() }
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, bottom = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                StorageLocation.entries.forEach { loc ->
                    FilterChip(
                        selected = item.location == loc,
                        onClick = { onChangeLocation(loc) },
                        label = { Text(loc.label, style = MaterialTheme.typography.labelSmall) }
                    )
                }
            }
        }
    }
}
