package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = TealPrimary,
    onPrimary = Color.White,
    primaryContainer = TealContainer,
    onPrimaryContainer = OnTealContainer,
    secondary = TerracottaSecondary,
    onSecondary = Color.White,
    secondaryContainer = TerracottaContainer,
    onSecondaryContainer = OnTerracottaContainer,
    tertiary = GoldTertiary,
    onTertiary = Color.White,
    tertiaryContainer = GoldContainer,
    onTertiaryContainer = OnGoldContainer,
    background = IvoryBackground,
    onBackground = InkOnBackground,
    surface = WarmWhiteSurface,
    onSurface = InkOnBackground,
    surfaceVariant = SandstoneSurfaceVariant,
    onSurfaceVariant = MutedSlate,
    outline = WarmOutline,
    outlineVariant = SandstoneSurfaceVariant,
    error = CrimsonError,
    onError = Color.White,
    errorContainer = CrimsonErrorContainer,
    onErrorContainer = Color(0xFF4E0E0A)
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkTurquoisePrimary,
    onPrimary = DarkOnTurquoise,
    primaryContainer = DarkTurquoiseContainer,
    onPrimaryContainer = DarkOnTurquoiseContainer,
    secondary = DarkAmberSecondary,
    onSecondary = DarkOnAmber,
    secondaryContainer = DarkAmberContainer,
    onSecondaryContainer = DarkOnAmberContainer,
    tertiary = DarkGoldTertiary,
    onTertiary = Color(0xFF2E2000),
    tertiaryContainer = DarkGoldContainer,
    onTertiaryContainer = DarkOnGoldContainer,
    background = MidnightBackground,
    onBackground = WarmIvoryText,
    surface = MidnightSurface,
    onSurface = WarmIvoryText,
    surfaceVariant = MidnightSurfaceVariant,
    onSurfaceVariant = CoolMutedText,
    outline = MidnightOutline,
    outlineVariant = MidnightSurfaceVariant,
    error = DarkError,
    onError = Color(0xFF3E0805),
    errorContainer = DarkErrorContainer,
    onErrorContainer = Color(0xFFFFDAD6)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun SozTopishTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
