package ru.dedmos.fitnesstracker.presentation.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Палитра приложения. Значения — единственный источник правды для цветов бренда,
// UI берёт их из темы, а не хардкодит в компонентах.
internal val BlueAccent = Color(0xFF007AFF)
internal val VioletAccent = Color(0xFF4809F3)
internal val VioletSelectedBorder = Color(0xFF4D00FF)
internal val RedError = Color(0xFFB00020)
internal val GreyOutline = Color(0xFFE0E0E0)
internal val GreyText = Color(0xFF3C3C43)
internal val GreySurfaceVariant = Color(0xFF787880)
internal val DarkText = Color(0xFF1C1B1F)

/**
 * Токены, которых нет в Material ColorScheme, но которые нужны экранам
 * (второстепенный текст, границы выбранной карточки и т.п.).
 */
data class AppColors(
    val secondaryText: Color,
    val selectedBorder: Color,
    val unselectedBorder: Color,
    val surfaceVariant: Color
)

internal val LightAppColors = AppColors(
    secondaryText = GreyText.copy(alpha = 0.6f),
    selectedBorder = VioletSelectedBorder,
    unselectedBorder = GreyOutline,
    surfaceVariant = GreySurfaceVariant.copy(alpha = 0.16f)
)

internal val DarkAppColors = AppColors(
    secondaryText = Color.White.copy(alpha = 0.7f),
    selectedBorder = VioletSelectedBorder,
    unselectedBorder = Color.White.copy(alpha = 0.24f),
    surfaceVariant = Color.White.copy(alpha = 0.12f)
)

val LocalAppColors = staticCompositionLocalOf { LightAppColors }
