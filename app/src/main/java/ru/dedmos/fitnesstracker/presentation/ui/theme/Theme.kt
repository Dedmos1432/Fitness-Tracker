package ru.dedmos.fitnesstracker.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = BlueAccent,
    onPrimary = Color.White,
    secondary = VioletAccent,
    onSecondary = Color.White,
    error = RedError,
    onError = Color.White,
    background = Color.White,
    onBackground = DarkText,
    surface = Color.White,
    onSurface = DarkText,
    surfaceVariant = GreySurfaceVariant.copy(alpha = 0.16f),
    onSurfaceVariant = GreyText.copy(alpha = 0.6f),
    outline = GreyOutline
)

private val DarkColorScheme = darkColorScheme(
    primary = BlueAccent,
    onPrimary = Color.White,
    secondary = VioletAccent,
    onSecondary = Color.White,
    error = RedError,
    onError = Color.White
)

@Composable
fun FitnessTrackerTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme
    val appColors = if (darkTheme) DarkAppColors else LightAppColors

    CompositionLocalProvider(LocalAppColors provides appColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
