package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = OnTerracottaPrimary,
    primaryContainer = TerracottaContainer,
    onPrimaryContainer = OnTerracottaContainer,
    secondary = SageSecondary,
    onSecondary = OnSageSecondary,
    secondaryContainer = SageContainer,
    onSecondaryContainer = OnSageContainer,
    tertiary = AmberTertiary,
    onTertiary = OnAmberTertiary,
    tertiaryContainer = AmberContainer,
    onTertiaryContainer = OnAmberContainer,
    background = AlabasterBackground,
    onBackground = CharcoalInk,
    surface = AlabasterBackground,
    onSurface = CharcoalInk,
    surfaceVariant = SandSurfaceVariant,
    onSurfaceVariant = MutedSlate,
    surfaceContainerLowest = PureCardSurface,
    surfaceContainerLow = PureCardSurface,
    surfaceContainer = WarmSurfaceContainer,
    surfaceContainerHigh = SandSurfaceVariant,
    outline = WarmOutline,
    outlineVariant = WarmOutlineVariant
)

private val DarkColorScheme = darkColorScheme(
    primary = CoralPrimaryDark,
    onPrimary = OnCoralPrimaryDark,
    primaryContainer = CoralContainerDark,
    onPrimaryContainer = OnCoralContainerDark,
    secondary = MintSecondaryDark,
    onSecondary = OnMintSecondaryDark,
    secondaryContainer = MintContainerDark,
    onSecondaryContainer = OnMintContainerDark,
    tertiary = GoldTertiaryDark,
    onTertiary = OnGoldTertiaryDark,
    tertiaryContainer = GoldContainerDark,
    onTertiaryContainer = OnGoldContainerDark,
    background = ObsidianBackground,
    onBackground = OffWhiteInk,
    surface = ObsidianBackground,
    onSurface = OffWhiteInk,
    surfaceVariant = SlateSurfaceVariantDark,
    onSurfaceVariant = MutedSilverDark,
    surfaceContainerLowest = SlateSurfaceDark,
    surfaceContainerLow = SlateSurfaceDark,
    surfaceContainer = SlateSurfaceVariantDark,
    surfaceContainerHigh = SlateSurfaceVariantDark,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant
)

val PulsoShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun PulsoCasaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = PulsoShapes,
        content = content
    )
}
