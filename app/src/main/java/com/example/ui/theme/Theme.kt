package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.local.AppThemeMode
import com.example.data.local.PetAppTheme

// 1. Paw Peach (default cute sakura peach + mint + milk cream)
private val PawPeachLight = lightColorScheme(
    primary = PeachPrimaryLight,
    onPrimary = OnPeachPrimaryLight,
    primaryContainer = SakuraContainerLight,
    onPrimaryContainer = OnSakuraContainerLight,
    secondary = MintSecondaryLight,
    onSecondary = OnMintSecondaryLight,
    secondaryContainer = MintContainerLight,
    onSecondaryContainer = OnMintContainerLight,
    tertiary = ButterTertiaryLight,
    onTertiary = OnButterTertiaryLight,
    tertiaryContainer = BananaContainerLight,
    onTertiaryContainer = OnBananaContainerLight,
    error = BerryErrorLight,
    onError = OnBerryErrorLight,
    errorContainer = BerryErrorContainerLight,
    onErrorContainer = OnBerryErrorContainerLight,
    background = MilkBackgroundLight,
    onBackground = OnMilkBackgroundLight,
    surface = MarshmallowSurfaceLight,
    onSurface = OnMarshmallowSurfaceLight,
    surfaceVariant = OatSurfaceVariantLight,
    onSurfaceVariant = OnOatSurfaceVariantLight,
    outline = BlushOutlineLight,
    outlineVariant = BlushOutlineVariantLight
)

private val PawPeachDark = darkColorScheme(
    primary = PeachPrimaryDark,
    onPrimary = OnPeachPrimaryDark,
    primaryContainer = SakuraContainerDark,
    onPrimaryContainer = OnSakuraContainerDark,
    secondary = MintSecondaryDark,
    onSecondary = OnMintSecondaryDark,
    secondaryContainer = MintContainerDark,
    onSecondaryContainer = OnMintContainerDark,
    tertiary = ButterTertiaryDark,
    onTertiary = OnButterTertiaryDark,
    tertiaryContainer = BananaContainerDark,
    onTertiaryContainer = OnBananaContainerDark,
    error = BerryErrorDark,
    onError = OnBerryErrorDark,
    errorContainer = BerryErrorContainerDark,
    onErrorContainer = OnBerryErrorContainerDark,
    background = CocoaBackgroundDark,
    onBackground = OnCocoaBackgroundDark,
    surface = PlumSurfaceDark,
    onSurface = OnPlumSurfaceDark,
    surfaceVariant = CocoaSurfaceVariantDark,
    onSurfaceVariant = OnCocoaSurfaceVariantDark,
    outline = CocoaOutlineDark,
    outlineVariant = CocoaOutlineVariantDark
)

// 2. Golden Dog (sunny honey-gold + biscuit cream + soft sage leaf)
private val GoldenDogLight = lightColorScheme(
    primary = Color(0xFFC47B1B),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFEAC1),
    onPrimaryContainer = Color(0xFF563300),
    secondary = Color(0xFF5E8C61),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFDDF1DC),
    onSecondaryContainer = Color(0xFF1D4020),
    tertiary = Color(0xFFB5694C),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFBE1D6),
    onTertiaryContainer = Color(0xFF4F2313),
    error = BerryErrorLight,
    onError = OnBerryErrorLight,
    errorContainer = BerryErrorContainerLight,
    onErrorContainer = OnBerryErrorContainerLight,
    background = Color(0xFFFFFAF0),
    onBackground = Color(0xFF3A2E20),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF3A2E20),
    surfaceVariant = Color(0xFFF9EFE0),
    onSurfaceVariant = Color(0xFF6F5B45),
    outline = Color(0xFFE7D3B7),
    outlineVariant = Color(0xFFF3E4CE)
)

private val GoldenDogDark = darkColorScheme(
    primary = Color(0xFFF7C978),
    onPrimary = Color(0xFF452800),
    primaryContainer = Color(0xFF5E3B08),
    onPrimaryContainer = Color(0xFFFFEAC1),
    secondary = Color(0xFFA2D6A4),
    onSecondary = Color(0xFF123816),
    secondaryContainer = Color(0xFF284D2B),
    onSecondaryContainer = Color(0xFFDDF1DC),
    tertiary = Color(0xFFF0B49B),
    onTertiary = Color(0xFF4D2111),
    tertiaryContainer = Color(0xFF653523),
    onTertiaryContainer = Color(0xFFFBE1D6),
    error = BerryErrorDark,
    onError = OnBerryErrorDark,
    errorContainer = BerryErrorContainerDark,
    onErrorContainer = OnBerryErrorContainerDark,
    background = Color(0xFF1A1611),
    onBackground = Color(0xFFF5EBD9),
    surface = Color(0xFF251F18),
    onSurface = Color(0xFFF5EBD9),
    surfaceVariant = Color(0xFF322920),
    onSurfaceVariant = Color(0xFFCBBBA4),
    outline = Color(0xFF584835),
    outlineVariant = Color(0xFF3D3225)
)

// 3. Calico Cat (happy orange tabby tangerine + matcha mint + vanilla milk)
private val CalicoCatLight = lightColorScheme(
    primary = Color(0xFFD96B27),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE2C9),
    onPrimaryContainer = Color(0xFF602900),
    secondary = Color(0xFF4E8C7D),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD6F0E8),
    onSecondaryContainer = Color(0xFF124237),
    tertiary = Color(0xFF7D5A44),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF2E2D5),
    onTertiaryContainer = Color(0xFF3B2618),
    error = BerryErrorLight,
    onError = OnBerryErrorLight,
    errorContainer = BerryErrorContainerLight,
    onErrorContainer = OnBerryErrorContainerLight,
    background = Color(0xFFFFF8F0),
    onBackground = Color(0xFF36281F),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF36281F),
    surfaceVariant = Color(0xFFFCEEE1),
    onSurfaceVariant = Color(0xFF6E5748),
    outline = Color(0xFFE7CEB9),
    outlineVariant = Color(0xFFF4E2D3)
)

private val CalicoCatDark = darkColorScheme(
    primary = Color(0xFFFFB682),
    onPrimary = Color(0xFF4E2000),
    primaryContainer = Color(0xFF69310B),
    onPrimaryContainer = Color(0xFFFFE2C9),
    secondary = Color(0xFF93D8C6),
    onSecondary = Color(0xFF06382D),
    secondaryContainer = Color(0xFF1E4C42),
    onSecondaryContainer = Color(0xFFD6F0E8),
    tertiary = Color(0xFFDDC0AB),
    onTertiary = Color(0xFF3C2517),
    tertiaryContainer = Color(0xFF523828),
    onTertiaryContainer = Color(0xFFF2E2D5),
    error = BerryErrorDark,
    onError = OnBerryErrorDark,
    errorContainer = BerryErrorContainerDark,
    onErrorContainer = OnBerryErrorContainerDark,
    background = Color(0xFF1B1512),
    onBackground = Color(0xFFF5E6DA),
    surface = Color(0xFF271E19),
    onSurface = Color(0xFFF5E6DA),
    surfaceVariant = Color(0xFF352822),
    onSurfaceVariant = Color(0xFFCDB7A7),
    outline = Color(0xFF5A453A),
    outlineVariant = Color(0xFF403129)
)

// 4. Siamese Mint (Thai Wichien Maat — soft Siamese blue, warm cream point & cocoa)
private val SiameseMintLight = lightColorScheme(
    primary = Color(0xFF4A7FA8),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCEDFC),
    onPrimaryContainer = Color(0xFF143C5A),
    secondary = Color(0xFF46968E),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD7F2EE),
    onSecondaryContainer = Color(0xFF104641),
    tertiary = Color(0xFF9E7A60),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF5E8DD),
    onTertiaryContainer = Color(0xFF463020),
    error = BerryErrorLight,
    onError = OnBerryErrorLight,
    errorContainer = BerryErrorContainerLight,
    onErrorContainer = OnBerryErrorContainerLight,
    background = Color(0xFFF6FAFD),
    onBackground = Color(0xFF23303B),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF23303B),
    surfaceVariant = Color(0xFFEAF2F8),
    onSurfaceVariant = Color(0xFF516678),
    outline = Color(0xFFC6D8E7),
    outlineVariant = Color(0xFFDCE8F2)
)

private val SiameseMintDark = darkColorScheme(
    primary = Color(0xFF9BCBF2),
    onPrimary = Color(0xFF0A324E),
    primaryContainer = Color(0xFF1E4868),
    onPrimaryContainer = Color(0xFFDCEDFC),
    secondary = Color(0xFF8CDAD2),
    onSecondary = Color(0xFF043732),
    secondaryContainer = Color(0xFF1A4B46),
    onSecondaryContainer = Color(0xFFD7F2EE),
    tertiary = Color(0xFFDDC5B2),
    onTertiary = Color(0xFF3D2A1C),
    tertiaryContainer = Color(0xFF533C2C),
    onTertiaryContainer = Color(0xFFF5E8DD),
    error = BerryErrorDark,
    onError = OnBerryErrorDark,
    errorContainer = BerryErrorContainerDark,
    onErrorContainer = OnBerryErrorContainerDark,
    background = Color(0xFF12181D),
    onBackground = Color(0xFFE2ECF4),
    surface = Color(0xFF1C252D),
    onSurface = Color(0xFFE2ECF4),
    surfaceVariant = Color(0xFF26323C),
    onSurfaceVariant = Color(0xFFAEC0CF),
    outline = Color(0xFF405363),
    outlineVariant = Color(0xFF2D3C49)
)

fun themePreviewSwatches(theme: PetAppTheme): Triple<Color, Color, Color> = when (theme) {
    PetAppTheme.PAW_PEACH -> Triple(PeachPrimaryLight, SakuraContainerLight, MintContainerLight)
    PetAppTheme.GOLDEN_DOG -> Triple(Color(0xFFC47B1B), Color(0xFFFFEAC1), Color(0xFFDDF1DC))
    PetAppTheme.CALICO_CAT -> Triple(Color(0xFFD96B27), Color(0xFFFFE2C9), Color(0xFFD6F0E8))
    PetAppTheme.SIAMESE_MINT -> Triple(Color(0xFF4A7FA8), Color(0xFFDCEDFC), Color(0xFFD7F2EE))
}

fun resolveColorScheme(theme: PetAppTheme, darkTheme: Boolean): ColorScheme = when (theme) {
    PetAppTheme.PAW_PEACH -> if (darkTheme) PawPeachDark else PawPeachLight
    PetAppTheme.GOLDEN_DOG -> if (darkTheme) GoldenDogDark else GoldenDogLight
    PetAppTheme.CALICO_CAT -> if (darkTheme) CalicoCatDark else CalicoCatLight
    PetAppTheme.SIAMESE_MINT -> if (darkTheme) SiameseMintDark else SiameseMintLight
}

val AppShapes = Shapes(
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun MyApplicationTheme(
    appTheme: PetAppTheme = PetAppTheme.PAW_PEACH,
    themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        AppThemeMode.SYSTEM -> isSystemInDarkTheme()
        AppThemeMode.LIGHT -> false
        AppThemeMode.DARK -> true
    }

    MaterialTheme(
        colorScheme = resolveColorScheme(appTheme, darkTheme),
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
