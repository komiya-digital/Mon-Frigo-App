package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class MonFrigoSemanticColors(
    val primarySoft: Color,
    val primaryDeep: Color,
    val warning: Color,
    val warningSoft: Color,
    val danger: Color,
    val dangerSoft: Color,
    val protein: Color,
    val proteinSoft: Color,
    val carbs: Color,
    val carbsSoft: Color,
    val fat: Color,
    val fatSoft: Color,
    val subtleSurface: Color,
    val cardBorder: Color,
    val textMuted: Color,
    val fridge: Color,
    val freezer: Color,
    val pantry: Color,
)

private val LightSemanticColors = MonFrigoSemanticColors(
    primarySoft = CrispSproutLight,
    primaryDeep = CrispSproutDark,
    warning = WarmApricot,
    warningSoft = WarmApricotLight,
    danger = CoralRed,
    dangerSoft = CoralRedLight,
    protein = MacroProtein,
    proteinSoft = MacroProteinBg,
    carbs = MacroCarbs,
    carbsSoft = MacroCarbsBg,
    fat = MacroFat,
    fatSoft = MacroFatBg,
    subtleSurface = SubtleSurface,
    cardBorder = BorderLight,
    textMuted = MutedText,
    fridge = LocationFridge,
    freezer = LocationFreezer,
    pantry = LocationPantry,
)

private val DarkSemanticColors = MonFrigoSemanticColors(
    primarySoft = CrispSproutDarkBg,
    primaryDeep = CrispSprout,
    warning = WarmApricot,
    warningSoft = WarmApricotDarkBg,
    danger = CoralRed,
    dangerSoft = CoralRedDarkBg,
    protein = Color(0xFF8B8FF8),
    proteinSoft = MacroProteinDarkBg,
    carbs = WarmApricot,
    carbsSoft = MacroCarbsDarkBg,
    fat = MacroFat,
    fatSoft = MacroFatDarkBg,
    subtleSurface = DarkSurfaceSubtle,
    cardBorder = DarkBorder,
    textMuted = DarkTextSecondary,
    fridge = LocationFridge,
    freezer = Color(0xFF8B8FF8),
    pantry = WarmApricot,
)

val LocalMonFrigoColors = staticCompositionLocalOf { LightSemanticColors }

private val LightColorScheme = lightColorScheme(
    primary = CrispSprout,
    onPrimary = PureWhite,
    primaryContainer = CrispSproutLight,
    onPrimaryContainer = CrispSproutDark,
    secondary = DarkCharcoal,
    onSecondary = PureWhite,
    secondaryContainer = SubtleSurface,
    onSecondaryContainer = DarkCharcoal,
    tertiary = WarmApricot,
    onTertiary = PureWhite,
    tertiaryContainer = WarmApricotLight,
    onTertiaryContainer = Color(0xFF9A5700),
    error = CoralRed,
    onError = PureWhite,
    errorContainer = CoralRedLight,
    onErrorContainer = Color(0xFF9F1E0E),
    background = Porcelain,
    onBackground = DarkCharcoal,
    surface = PureWhite,
    onSurface = DarkCharcoal,
    surfaceVariant = SubtleSurface,
    onSurfaceVariant = SlateText,
    outline = BorderLight,
    outlineVariant = SubtleSurface,
)

private val DarkColorScheme = darkColorScheme(
    primary = CrispSprout,
    onPrimary = Color(0xFF102400),
    primaryContainer = CrispSproutDarkBg,
    onPrimaryContainer = Color(0xFFAAF075),
    secondary = DarkTextPrimary,
    onSecondary = DarkCharcoal,
    secondaryContainer = DarkSurfaceSubtle,
    onSecondaryContainer = DarkTextPrimary,
    tertiary = WarmApricot,
    onTertiary = Color(0xFF2B1800),
    tertiaryContainer = WarmApricotDarkBg,
    onTertiaryContainer = Color(0xFFFFD699),
    error = CoralRed,
    onError = Color(0xFF3A0B05),
    errorContainer = CoralRedDarkBg,
    onErrorContainer = Color(0xFFFFB4A8),
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceSubtle,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkBorder,
    outlineVariant = DarkSurfaceSubtle,
)

val MonFrigoShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun MonFrigoTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val semanticColors = if (darkTheme) DarkSemanticColors else LightSemanticColors

    CompositionLocalProvider(LocalMonFrigoColors provides semanticColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = MonFrigoTypography,
            shapes = MonFrigoShapes,
            content = content,
        )
    }
}

object MonFrigoTheme {
    val semantic: MonFrigoSemanticColors
        @Composable
        get() = LocalMonFrigoColors.current
}
