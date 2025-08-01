package com.portfolio.dashboard.ui.theme


import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.portfolio.dashboard.ui.theme.DarkColors
import com.portfolio.dashboard.ui.theme.LightColors
import com.portfolio.dashboard.ui.theme.AppColors


private val DarkColorScheme = darkColorScheme(
    primary = DarkColors.accentColor,
    onPrimary = DarkColors.primaryText,
    primaryContainer = DarkColors.iconBackground,
    onPrimaryContainer = DarkColors.primaryText,
    secondary = DarkColors.graphColor,
    onSecondary = DarkColors.primaryText,
    tertiary = DarkColors.neutralIndicator,
    onTertiary = DarkColors.primaryText,
    background = DarkColors.background,
    onBackground = DarkColors.primaryText,
    surface = DarkColors.cardBackground,
    onSurface = DarkColors.primaryText,
    surfaceVariant = DarkColors.cardBackground,
    onSurfaceVariant = DarkColors.secondaryText,
    outline = DarkColors.secondaryText,
    error = DarkColors.negativeIndicator,
    onError = DarkColors.primaryText

)

private val LightColorScheme = lightColorScheme(
    primary = LightColors.accentColor,
    onPrimary = LightColors.primaryText,
    primaryContainer = LightColors.iconBackground,
    onPrimaryContainer = LightColors.primaryText,
    secondary = LightColors.graphColor,
    onSecondary = LightColors.primaryText,
    tertiary = LightColors.neutralIndicator,
    onTertiary = LightColors.primaryText,
    background = LightColors.background,
    onBackground = LightColors.primaryText,
    surface = LightColors.cardBackground,
    onSurface = LightColors.primaryText,
    surfaceVariant = LightColors.cardBackground,
    onSurfaceVariant = LightColors.secondaryText,
    outline = LightColors.secondaryText,
    error = LightColors.negativeIndicator,
    onError = LightColors.primaryText
)

@Composable
fun PortfolioDashboardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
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
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

object PortfolioDashboardTheme {
    val materialColors: ColorScheme
        @Composable
        get() = MaterialTheme.colorScheme

    val appColors: AppColors
        @Composable
        get() = if (isSystemInDarkTheme()) DarkColors else LightColors

}

