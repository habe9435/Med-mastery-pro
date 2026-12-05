package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val MedDarkColorScheme = darkColorScheme(
    primary = LuminousTeal,
    onPrimary = SlateNavy,
    primaryContainer = DarkTealContainer,
    onPrimaryContainer = SoftTealContainer,
    secondary = AuditAmber,
    onSecondary = SlateNavy,
    secondaryContainer = DarkAmberContainer,
    onSecondaryContainer = SoftAmberContainer,
    tertiary = EmeraldHigh,
    onTertiary = Color.White,
    tertiaryContainer = DarkEmeraldContainer,
    onTertiaryContainer = SoftEmeraldContainer,
    error = Color(0xFFF87171),
    onError = DarkCrimsonContainer,
    errorContainer = DarkCrimsonContainer,
    onErrorContainer = SoftCrimsonContainer,
    background = DarkCanvas,
    onBackground = DarkInkPrimary,
    surface = DarkCard,
    onSurface = DarkInkPrimary,
    surfaceVariant = ElevatedNavy,
    onSurfaceVariant = DarkInkSecondary,
    outline = DarkOutline
)

private val MedLightColorScheme = lightColorScheme(
    primary = SurgicalTeal,
    onPrimary = Color.White,
    primaryContainer = SoftTealContainer,
    onPrimaryContainer = Color(0xFF042F2E),
    secondary = AuditAmber,
    onSecondary = Color.White,
    secondaryContainer = SoftAmberContainer,
    onSecondaryContainer = Color(0xFF451A03),
    tertiary = EmeraldHigh,
    onTertiary = Color.White,
    tertiaryContainer = SoftEmeraldContainer,
    onTertiaryContainer = Color(0xFF022C22),
    error = AlertCrimson,
    onError = Color.White,
    errorContainer = SoftCrimsonContainer,
    onErrorContainer = Color(0xFF450A0A),
    background = ClinicalAlabaster,
    onBackground = InkPrimary,
    surface = CardPaper,
    onSurface = InkPrimary,
    surfaceVariant = Color(0xFFE8EEF5),
    onSurfaceVariant = InkSecondary,
    outline = SoftOutlineLight
)

val MedMasteryShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun MedMasteryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> MedDarkColorScheme
        else -> MedLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MedMasteryTypography,
        shapes = MedMasteryShapes,
        content = content
    )
}
