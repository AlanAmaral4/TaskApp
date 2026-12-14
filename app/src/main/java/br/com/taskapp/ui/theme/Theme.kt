package br.com.taskapp.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    // Green: checkbox and buttons
    primary = Green,
    onPrimary = Ink,
    // Butter yellow: the FAB and the summary card
    primaryContainer = Butter,
    onPrimaryContainer = Ink,
    secondary = Green,
    secondaryContainer = GreenContainerDark,
    tertiary = Sky,
    background = InkBackgroundDark,
    onBackground = PaperDark,
    surface = InkBackgroundDark,
    onSurface = PaperDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = MutedDark,
    // Dark borders on text fields, matching the card borders
    outline = PaperDark,
    // Default container color of Card (used by TaskItemCard)
    surfaceContainerHighest = CardDark,
)

private val LightColorScheme = lightColorScheme(
    // Green: checkbox and buttons
    primary = Green,
    onPrimary = Ink,
    // Butter yellow: the FAB and the summary card
    primaryContainer = Butter,
    onPrimaryContainer = Ink,
    secondary = GreenInkLight,
    secondaryContainer = GreenContainerLight,
    tertiary = Sky,
    background = PaperLight,
    onBackground = Ink,
    surface = PaperLight,
    onSurface = Ink,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = MutedLight,
    // Dark borders on text fields, matching the card borders
    outline = Ink,
    // Default container color of Card (used by TaskItemCard)
    surfaceContainerHighest = CardLight,
)

@Composable
fun TaskAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color (Android 12+) would replace the paper and ink palette with wallpaper colors
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}