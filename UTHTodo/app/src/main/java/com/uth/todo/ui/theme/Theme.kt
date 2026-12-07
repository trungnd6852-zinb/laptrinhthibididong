package com.uth.todo.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Density
import androidx.core.view.WindowCompat
import com.uth.todo.data.local.ThemeMode

@Composable
fun UTHTodoTheme(
    themeMode: ThemeMode = ThemeMode.LIGHT,
    accentIndex: Int = 0,
    fontScale: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val primaryColor = AccentColors.getOrElse(accentIndex) { UTHBlue }
    val primaryContainerColor = if (isDark) {
        primaryColor.copy(alpha = 0.18f)
    } else {
        primaryColor.copy(alpha = 0.12f)
    }

    val colorScheme = if (isDark) {
        darkColorScheme(
            primary = primaryColor,
            onPrimary = UTHWhite,
            primaryContainer = primaryContainerColor,
            onPrimaryContainer = primaryColor,
            secondary = UTHDarkTextSecondary,
            onSecondary = UTHWhite,
            background = UTHDarkBackground,
            onBackground = UTHWhite,
            surface = UTHDarkSurface,
            onSurface = UTHWhite,
            surfaceVariant = UTHDarkSurfaceVariant,
            onSurfaceVariant = UTHDarkTextSecondary,
            error = UTHRed,
            onError = UTHWhite,
            outline = UTHDarkOutline
        )
    } else {
        lightColorScheme(
            primary = primaryColor,
            onPrimary = UTHWhite,
            primaryContainer = primaryContainerColor,
            onPrimaryContainer = primaryColor,
            secondary = UTHGray,
            onSecondary = UTHWhite,
            background = UTHBackground,
            onBackground = UTHBlack,
            surface = UTHSurface,
            onSurface = UTHBlack,
            surfaceVariant = UTHGrayLight,
            onSurfaceVariant = UTHGray,
            error = UTHRed,
            onError = UTHWhite,
            outline = UTHGrayMedium
        )
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = (if (isDark) UTHDarkBackground else UTHWhite).toArgb()
            window.navigationBarColor = (if (isDark) UTHDarkSurface else UTHWhite).toArgb()
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !isDark
            controller.isAppearanceLightNavigationBars = !isDark
        }
    }

    val currentDensity = LocalDensity.current
    val scaledDensity = Density(
        density = currentDensity.density,
        fontScale = currentDensity.fontScale * fontScale.coerceIn(0.85f, 1.25f)
    )

    CompositionLocalProvider(LocalDensity provides scaledDensity) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = UTHTypography,
            content = content
        )
    }
}
