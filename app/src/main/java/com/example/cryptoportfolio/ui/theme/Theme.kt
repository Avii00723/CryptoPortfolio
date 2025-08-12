package com.example.cryptoportfolio.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Color palette matching the design
val PrimaryBlue = Color(0xFF4A4AFF)
val BackgroundDark = Color(0xFF0A0A0A)
val SurfaceDark = Color(0xFF1A1A1A)
val SurfaceVariant = Color(0xFF2A2A2A)
val OnSurfaceVariant = Color(0xFF8A8A8A)
val Success = Color(0xFF00D4AA)
val Warning = Color(0xFFFFA726)
val Error = Color(0xFFFF5252)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF3A3AEF),
    onPrimaryContainer = Color.White,

    secondary = Color(0xFF6A6AFF),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF5A5AFF),
    onSecondaryContainer = Color.White,

    tertiary = Success,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFF00B894),
    onTertiaryContainer = Color.White,

    background = BackgroundDark,
    onBackground = Color.White,

    surface = SurfaceDark,
    onSurface = Color.White,
    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = OnSurfaceVariant,

    surfaceTint = PrimaryBlue,
    inverseSurface = Color.White,
    inverseOnSurface = BackgroundDark,

    error = Error,
    onError = Color.White,
    errorContainer = Color(0xFFFF4444),
    onErrorContainer = Color.White,

    outline = Color(0xFF3A3A3A),
    outlineVariant = Color(0xFF2A2A2A),

    scrim = Color.Black.copy(alpha = 0.5f),

    inversePrimary = Color(0xFF2A2ADF),
    surfaceContainerHighest = Color(0xFF2A2A2A),
    surfaceContainerHigh = Color(0xFF252525),
    surfaceContainer = Color(0xFF1F1F1F),
    surfaceContainerLow = Color(0xFF1A1A1A),
    surfaceContainerLowest = Color(0xFF0F0F0F)
)

// Custom typography matching the modern crypto app style
private val AppTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 40.sp,
        lineHeight = 48.sp,
        letterSpacing = (-0.5).sp,
        color = Color.White
    ),
    displayMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = 0.sp,
        color = Color.White
    ),
    displaySmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 36.sp,
        letterSpacing = 0.sp,
        color = Color.White
    ),
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 32.sp,
        letterSpacing = 0.sp,
        color = Color.White
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp,
        color = Color.White
    ),
    headlineSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp,
        color = Color.White
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp,
        color = Color.White
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
        color = Color.White
    ),
    titleSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.1.sp,
        color = Color.White
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp,
        color = Color.White
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.25.sp,
        color = Color.White
    ),
    bodySmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp,
        color = OnSurfaceVariant
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
        color = Color.White
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp,
        color = Color.White
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.5.sp,
        color = OnSurfaceVariant
    )
)

@Composable
fun CryptoPortfolioTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = AppTypography,
        content = content
    )
}

// Extension functions for commonly used colors
object CryptoColors {
    val Bitcoin = Color(0xFFF7931A)
    val Ethereum = Color(0xFF627EEA)
    val Cardano = Color(0xFF0033AD)
    val Binance = Color(0xFFF3BA2F)
    val Solana = Color(0xFF00D18C)
    val Dogecoin = Color(0xFFC2A633)
    val Polygon = Color(0xFF8247E5)
    val Chainlink = Color(0xFF375BD2)

    val GreenPositive = Success
    val RedNegative = Error
    val AmberWarning = Warning

    val TextPrimary = Color.White
    val TextSecondary = OnSurfaceVariant
    val TextTertiary = Color(0xFF666666)
}