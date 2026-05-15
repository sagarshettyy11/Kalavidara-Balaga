package com.kalavidarabalaga.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val KalavidaraColorScheme = lightColorScheme(
    primary = Saffron,
    onPrimary = White,
    primaryContainer = PaleSaffron,
    onPrimaryContainer = DeepSaffron,
    secondary = DeepMaroon,
    onSecondary = White,
    secondaryContainer = LightMaroon,
    onSecondaryContainer = DeepMaroon,
    tertiary = TealGreen,
    onTertiary = White,
    tertiaryContainer = LightTeal,
    onTertiaryContainer = TealGreen,
    background = NeutralLight,
    onBackground = TextPrimary,
    surface = SurfaceCard,
    onSurface = TextPrimary,
    surfaceVariant = PaleSaffron,
    onSurfaceVariant = TextSecondary,
    error = ErrorRed,
    onError = White,
    outline = TextSecondary,
    outlineVariant = LightSaffron
)

@Composable
fun KalavidaraTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = KalavidaraColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Saffron.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
