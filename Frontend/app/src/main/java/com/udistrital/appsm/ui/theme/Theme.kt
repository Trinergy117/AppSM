package com.udistrital.appsm.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = ElectricLime,
    onPrimary = DeepDark,
    primaryContainer = RoyalBlue,
    onPrimaryContainer = LightText,

    secondary = RoyalBlue,
    onSecondary = LightText,
    secondaryContainer = DarkContainer,
    onSecondaryContainer = ElectricLime,

    tertiary = ElectricLime,
    onTertiary = DeepDark,

    background = DeepDark,
    onBackground = LightText,

    surface = DarkContainer,
    onSurface = LightText,

    surfaceVariant = DarkContainer,
    onSurfaceVariant = LightText,

    outline = RoyalBlue,
    outlineVariant = DarkContainer
)

private val LightColorScheme = lightColorScheme(
    primary = DeepNavy,
    onPrimary = Color.White,
    primaryContainer = ElectricYellow,
    onPrimaryContainer = CharcoalText,

    secondary = DeepNavy,
    onSecondary = Color.White,
    secondaryContainer = LightCardVariant,
    onSecondaryContainer = CharcoalText,

    tertiary = ElectricYellow,
    onTertiary = CharcoalText,

    background = LightBgSky,
    onBackground = CharcoalText,

    surface = LightSurface,
    onSurface = CharcoalText,

    surfaceVariant = LightSurface,
    onSurfaceVariant = CharcoalText,

    outline = DeepNavy,
    outlineVariant = LightCardVariant
)

@Composable
fun AppSMTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
