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

private val LightColors = lightColorScheme(
    primary = ForestGreen,
    onPrimary = Color.White,
    primaryContainer = ForestGreenContainer,
    onPrimaryContainer = OnForestGreenContainer,
    secondary = SunsetAmber,
    onSecondary = Color.White,
    secondaryContainer = SunsetContainer,
    onSecondaryContainer = OnSunsetContainer,
    tertiary = RiverBlue,
    onTertiary = Color.White,
    tertiaryContainer = RiverBlueContainer,
    onTertiaryContainer = OnRiverBlueContainer,
    background = SandCream,
    onBackground = InkDark,
    surface = CardCream,
    onSurface = InkDark,
    surfaceVariant = SandSurfaceVariant,
    onSurfaceVariant = InkMuted,
    outline = OutlineWarm
)

private val DarkColors = darkColorScheme(
    primary = DarkForestGreen,
    onPrimary = Color(0xFF0A290C),
    primaryContainer = DarkForestContainer,
    onPrimaryContainer = Color(0xFFDDF3DC),
    secondary = DarkSunsetAmber,
    onSecondary = Color(0xFF3E1F00),
    secondaryContainer = DarkSunsetContainer,
    onSecondaryContainer = Color(0xFFFFE7C2),
    tertiary = DarkRiverBlue,
    onTertiary = Color(0xFF062745),
    tertiaryContainer = DarkRiverContainer,
    onTertiaryContainer = Color(0xFFD7ECFF),
    background = DarkBackground,
    onBackground = DarkInk,
    surface = DarkSurface,
    onSurface = DarkInk,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkInkMuted,
    outline = Color(0xFF4B4036)
)

val JelajahShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun JelajahIpasTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        typography = JelajahTypography,
        shapes = JelajahShapes,
        content = content
    )
}
