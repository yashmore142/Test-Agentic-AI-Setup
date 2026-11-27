package com.example.testagenticaisteup.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/** Semantic colors not covered by the Material 3 [androidx.compose.material3.ColorScheme]. */
@Immutable
data class ExtendedColors(
    val success: Color,
    val onSuccess: Color,
    val warning: Color,
    val onWarning: Color,
)

val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }
