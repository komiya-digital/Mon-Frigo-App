package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.StorageLocation
import com.example.domain.DateUtils
import com.example.ui.theme.MonFrigoTheme
import kotlin.math.max
import kotlin.math.roundToInt

@Composable
fun StitchCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    borderColor: Color = MonFrigoTheme.semantic.cardBorder,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(22.dp)
    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier,
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            border = BorderStroke(1.dp, borderColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            content = content
        )
    } else {
        Card(
            modifier = modifier,
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            border = BorderStroke(1.dp, borderColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            content = content
        )
    }
}

@Composable
fun CalorieDial(
    currentCalories: Int,
    targetCalories: Int,
    antiWasteScore: Int,
    modifier: Modifier = Modifier,
    size: Dp = 148.dp
) {
    val primary = MaterialTheme.colorScheme.primary
    val track = MonFrigoTheme.semantic.subtleSurface
    val warning = MonFrigoTheme.semantic.warning
    val progress = (currentCalories.toFloat() / max(targetCalories, 1).toFloat()).coerceIn(0f, 1f)
    val ringColor = if (currentCalories > targetCalories) warning else primary

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 12.dp.toPx()
            val inset = strokeWidth / 2f
            val arcSize = Size(this.size.width - strokeWidth, this.size.height - strokeWidth)
            val topLeft = Offset(inset, inset)

            drawArc(
                color = track,
                startAngle = 135f,
                sweepAngle = 270f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
            drawArc(
                color = ringColor,
                startAngle = 135f,
                sweepAngle = 270f * progress,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$currentCalories",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "/ $targetCalories kcal",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = MonFrigoTheme.semantic.primarySoft
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Eco,
                        contentDescription = null,
                        tint = MonFrigoTheme.semantic.primaryDeep,
                        modifier = Modifier.size(11.dp)
                    )
                    Text(
                        text = "$antiWasteScore%",
                        style = MaterialTheme.typography.labelSmall,
                        color = MonFrigoTheme.semantic.primaryDeep
                    )
                }
            }
        }
    }
}

@Composable
fun ExpiryBadge(
    expirationEpochDay: Long,
    modifier: Modifier = Modifier
) {
    val days = DateUtils.daysUntil(expirationEpochDay)
    val sem = MonFrigoTheme.semantic
    val (bg, fg, label) = when {
        days < 0 -> Triple(sem.dangerSoft, sem.danger, "Expiré (${-days}j)")
        days == 0 -> Triple(sem.dangerSoft, sem.danger, "Aujourd'hui")
        days == 1 -> Triple(sem.dangerSoft, sem.danger, "Demain")
        days <= 3 -> Triple(sem.warningSoft, sem.warning, "${days}j restants")
        days <= 14 -> Triple(sem.primarySoft, sem.primaryDeep, "${days}j")
        else -> Triple(sem.subtleSurface, MaterialTheme.colorScheme.onSurfaceVariant, DateUtils.formatShortDate(expirationEpochDay))
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = bg
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun MacroGauge(
    proteinG: Double,
    carbsG: Double,
    fatG: Double,
    modifier: Modifier = Modifier
) {
    val sem = MonFrigoTheme.semantic
    val total = max(proteinG + carbsG + fatG, 1.0)
    val pWeight = (proteinG / total).toFloat().coerceAtLeast(0.05f)
    val cWeight = (carbsG / total).toFloat().coerceAtLeast(0.05f)
    val fWeight = (fatG / total).toFloat().coerceAtLeast(0.05f)

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(sem.subtleSurface),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Box(modifier = Modifier.weight(pWeight).height(8.dp).background(sem.protein))
            Box(modifier = Modifier.weight(cWeight).height(8.dp).background(sem.carbs))
            Box(modifier = Modifier.weight(fWeight).height(8.dp).background(sem.fat))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            MacroDotLabel("Protéines", "${proteinG.roundToInt()}g", sem.protein)
            MacroDotLabel("Glucides", "${carbsG.roundToInt()}g", sem.carbs)
            MacroDotLabel("Lipides", "${fatG.roundToInt()}g", sem.fat)
        }
    }
}

@Composable
private fun MacroDotLabel(label: String, value: String, color: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(color))
        Text(
            text = "$value $label",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1
        )
    }
}

@Composable
fun MatchBar(
    percentage: Int,
    modifier: Modifier = Modifier
) {
    val sem = MonFrigoTheme.semantic
    val clamped = percentage.coerceIn(0, 100)
    val barColor = when {
        clamped >= 75 -> MaterialTheme.colorScheme.primary
        clamped >= 45 -> sem.warning
        else -> sem.danger
    }
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(7.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(sem.subtleSurface)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(clamped / 100f)
                    .height(7.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(barColor)
            )
        }
        Text(
            text = "$clamped% match",
            style = MaterialTheme.typography.labelMedium,
            color = barColor,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun RecipePhoto(
    imageKey: String,
    contentDescription: String,
    modifier: Modifier = Modifier,
    imageUrl: String? = null
) {
    val resId = when (imageKey) {
        "omelette" -> R.drawable.img_recipe_omelette_1798726783536
        "mediterranean" -> R.drawable.img_recipe_mediterranean_1798726782712
        "hero" -> R.drawable.img_hero_kitchen_1798726782138
        else -> R.drawable.img_recipe_bowl_1798726782463
    }
    val fallbackPainter = painterResource(resId)
    val model: Any = if (!LocalInspectionMode.current && !imageUrl.isNullOrBlank()) {
        imageUrl
    } else {
        resId
    }
    AsyncImage(
        model = model,
        contentDescription = contentDescription,
        placeholder = fallbackPainter,
        error = fallbackPainter,
        fallback = fallbackPainter,
        contentScale = ContentScale.Crop,
        modifier = modifier
    )
}

@Composable
fun locationColor(location: StorageLocation): Color = when (location) {
    StorageLocation.FRIDGE -> MonFrigoTheme.semantic.fridge
    StorageLocation.FREEZER -> MonFrigoTheme.semantic.freezer
    StorageLocation.PANTRY -> MonFrigoTheme.semantic.pantry
}

@Composable
fun SectionHeader(
    title: String,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground
        )
        if (actionLabel != null && onActionClick != null) {
            Surface(
                onClick = onActionClick,
                color = Color.Transparent,
                shape = RoundedCornerShape(999.dp)
            ) {
                Text(
                    text = actionLabel,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
                    style = MaterialTheme.typography.labelLarge,
                    color = MonFrigoTheme.semantic.primaryDeep
                )
            }
        }
    }
}
