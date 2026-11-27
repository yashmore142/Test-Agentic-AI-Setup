package com.example.testagenticaisteup.core.designsystem.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// The ONLY place in the codebase where raw color literals are allowed.
// Palette generated from the app's seed colors (Purple40 / PurpleGrey40 / Pink40 and their 80 tones).

// region Light palette
private val PrimaryLight = Color(0xFF6650A4)
private val OnPrimaryLight = Color(0xFFFFFFFF)
private val PrimaryContainerLight = Color(0xFFEADDFF)
private val OnPrimaryContainerLight = Color(0xFF21005D)
private val SecondaryLight = Color(0xFF625B71)
private val OnSecondaryLight = Color(0xFFFFFFFF)
private val SecondaryContainerLight = Color(0xFFE8DEF8)
private val OnSecondaryContainerLight = Color(0xFF1D192B)
private val TertiaryLight = Color(0xFF7D5260)
private val OnTertiaryLight = Color(0xFFFFFFFF)
private val TertiaryContainerLight = Color(0xFFFFD8E4)
private val OnTertiaryContainerLight = Color(0xFF31111D)
private val ErrorLight = Color(0xFFB3261E)
private val OnErrorLight = Color(0xFFFFFFFF)
private val ErrorContainerLight = Color(0xFFF9DEDC)
private val OnErrorContainerLight = Color(0xFF410E0B)
private val BackgroundLight = Color(0xFFFEF7FF)
private val OnBackgroundLight = Color(0xFF1D1B20)
private val SurfaceLight = Color(0xFFFEF7FF)
private val OnSurfaceLight = Color(0xFF1D1B20)
private val SurfaceVariantLight = Color(0xFFE7E0EC)
private val OnSurfaceVariantLight = Color(0xFF49454F)
private val OutlineLight = Color(0xFF79747E)
private val OutlineVariantLight = Color(0xFFCAC4D0)
private val ScrimLight = Color(0xFF000000)
private val InverseSurfaceLight = Color(0xFF322F35)
private val InverseOnSurfaceLight = Color(0xFFF5EFF7)
private val InversePrimaryLight = Color(0xFFD0BCFF)
private val SurfaceDimLight = Color(0xFFDED8E1)
private val SurfaceBrightLight = Color(0xFFFEF7FF)
private val SurfaceContainerLowestLight = Color(0xFFFFFFFF)
private val SurfaceContainerLowLight = Color(0xFFF7F2FA)
private val SurfaceContainerLight = Color(0xFFF3EDF7)
private val SurfaceContainerHighLight = Color(0xFFECE6F0)
private val SurfaceContainerHighestLight = Color(0xFFE6E0E9)
// endregion

// region Dark palette
private val PrimaryDark = Color(0xFFD0BCFF)
private val OnPrimaryDark = Color(0xFF381E72)
private val PrimaryContainerDark = Color(0xFF4F378B)
private val OnPrimaryContainerDark = Color(0xFFEADDFF)
private val SecondaryDark = Color(0xFFCCC2DC)
private val OnSecondaryDark = Color(0xFF332D41)
private val SecondaryContainerDark = Color(0xFF4A4458)
private val OnSecondaryContainerDark = Color(0xFFE8DEF8)
private val TertiaryDark = Color(0xFFEFB8C8)
private val OnTertiaryDark = Color(0xFF492532)
private val TertiaryContainerDark = Color(0xFF633B48)
private val OnTertiaryContainerDark = Color(0xFFFFD8E4)
private val ErrorDark = Color(0xFFF2B8B5)
private val OnErrorDark = Color(0xFF601410)
private val ErrorContainerDark = Color(0xFF8C1D18)
private val OnErrorContainerDark = Color(0xFFF9DEDC)
private val BackgroundDark = Color(0xFF141218)
private val OnBackgroundDark = Color(0xFFE6E0E9)
private val SurfaceDark = Color(0xFF141218)
private val OnSurfaceDark = Color(0xFFE6E0E9)
private val SurfaceVariantDark = Color(0xFF49454F)
private val OnSurfaceVariantDark = Color(0xFFCAC4D0)
private val OutlineDark = Color(0xFF938F99)
private val OutlineVariantDark = Color(0xFF49454F)
private val ScrimDark = Color(0xFF000000)
private val InverseSurfaceDark = Color(0xFFE6E0E9)
private val InverseOnSurfaceDark = Color(0xFF322F35)
private val InversePrimaryDark = Color(0xFF6650A4)
private val SurfaceDimDark = Color(0xFF141218)
private val SurfaceBrightDark = Color(0xFF3B383E)
private val SurfaceContainerLowestDark = Color(0xFF0F0D13)
private val SurfaceContainerLowDark = Color(0xFF1D1B20)
private val SurfaceContainerDark = Color(0xFF211F26)
private val SurfaceContainerHighDark = Color(0xFF2B2930)
private val SurfaceContainerHighestDark = Color(0xFF36343B)
// endregion

// region Extended (semantic) palette
private val SuccessLight = Color(0xFF2E7D32)
private val OnSuccessLight = Color(0xFFFFFFFF)
private val WarningLight = Color(0xFF8B5000)
private val OnWarningLight = Color(0xFFFFFFFF)
private val SuccessDark = Color(0xFF81C784)
private val OnSuccessDark = Color(0xFF00390A)
private val WarningDark = Color(0xFFFFB870)
private val OnWarningDark = Color(0xFF4A2800)
// endregion

internal val AppLightColorScheme: ColorScheme =
    lightColorScheme(
        primary = PrimaryLight,
        onPrimary = OnPrimaryLight,
        primaryContainer = PrimaryContainerLight,
        onPrimaryContainer = OnPrimaryContainerLight,
        inversePrimary = InversePrimaryLight,
        secondary = SecondaryLight,
        onSecondary = OnSecondaryLight,
        secondaryContainer = SecondaryContainerLight,
        onSecondaryContainer = OnSecondaryContainerLight,
        tertiary = TertiaryLight,
        onTertiary = OnTertiaryLight,
        tertiaryContainer = TertiaryContainerLight,
        onTertiaryContainer = OnTertiaryContainerLight,
        background = BackgroundLight,
        onBackground = OnBackgroundLight,
        surface = SurfaceLight,
        onSurface = OnSurfaceLight,
        surfaceVariant = SurfaceVariantLight,
        onSurfaceVariant = OnSurfaceVariantLight,
        inverseSurface = InverseSurfaceLight,
        inverseOnSurface = InverseOnSurfaceLight,
        error = ErrorLight,
        onError = OnErrorLight,
        errorContainer = ErrorContainerLight,
        onErrorContainer = OnErrorContainerLight,
        outline = OutlineLight,
        outlineVariant = OutlineVariantLight,
        scrim = ScrimLight,
        surfaceBright = SurfaceBrightLight,
        surfaceContainer = SurfaceContainerLight,
        surfaceContainerHigh = SurfaceContainerHighLight,
        surfaceContainerHighest = SurfaceContainerHighestLight,
        surfaceContainerLow = SurfaceContainerLowLight,
        surfaceContainerLowest = SurfaceContainerLowestLight,
        surfaceDim = SurfaceDimLight,
    )

internal val AppDarkColorScheme: ColorScheme =
    darkColorScheme(
        primary = PrimaryDark,
        onPrimary = OnPrimaryDark,
        primaryContainer = PrimaryContainerDark,
        onPrimaryContainer = OnPrimaryContainerDark,
        inversePrimary = InversePrimaryDark,
        secondary = SecondaryDark,
        onSecondary = OnSecondaryDark,
        secondaryContainer = SecondaryContainerDark,
        onSecondaryContainer = OnSecondaryContainerDark,
        tertiary = TertiaryDark,
        onTertiary = OnTertiaryDark,
        tertiaryContainer = TertiaryContainerDark,
        onTertiaryContainer = OnTertiaryContainerDark,
        background = BackgroundDark,
        onBackground = OnBackgroundDark,
        surface = SurfaceDark,
        onSurface = OnSurfaceDark,
        surfaceVariant = SurfaceVariantDark,
        onSurfaceVariant = OnSurfaceVariantDark,
        inverseSurface = InverseSurfaceDark,
        inverseOnSurface = InverseOnSurfaceDark,
        error = ErrorDark,
        onError = OnErrorDark,
        errorContainer = ErrorContainerDark,
        onErrorContainer = OnErrorContainerDark,
        outline = OutlineDark,
        outlineVariant = OutlineVariantDark,
        scrim = ScrimDark,
        surfaceBright = SurfaceBrightDark,
        surfaceContainer = SurfaceContainerDark,
        surfaceContainerHigh = SurfaceContainerHighDark,
        surfaceContainerHighest = SurfaceContainerHighestDark,
        surfaceContainerLow = SurfaceContainerLowDark,
        surfaceContainerLowest = SurfaceContainerLowestDark,
        surfaceDim = SurfaceDimDark,
    )

internal val LightExtendedColors =
    ExtendedColors(
        success = SuccessLight,
        onSuccess = OnSuccessLight,
        warning = WarningLight,
        onWarning = OnWarningLight,
    )

internal val DarkExtendedColors =
    ExtendedColors(
        success = SuccessDark,
        onSuccess = OnSuccessDark,
        warning = WarningDark,
        onWarning = OnWarningDark,
    )
