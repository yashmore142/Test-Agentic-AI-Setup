package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

private const val ShimmerDurationMillis = 1_200
private const val ShimmerTravel = 2f

/**
 * Skeleton-loading effect. Replaces the drawing of the modified element with an animated gradient
 * (the element still takes its layout size). The animation value is read in the draw phase only, so it
 * never triggers recomposition. Honors the system animator duration scale (reduced motion).
 */
fun Modifier.shimmer(): Modifier = composed {
    val base = MaterialTheme.colorScheme.surfaceContainerHighest
    val highlight = MaterialTheme.colorScheme.surfaceContainerLow
    val transition = rememberInfiniteTransition(label = "shimmer")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = ShimmerDurationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "shimmerProgress",
    )
    drawWithContent {
        val width = size.width
        val startX = -width + progress * ShimmerTravel * width
        drawRect(
            brush = Brush.linearGradient(
                colors = listOf(base, highlight, base),
                start = Offset(startX, 0f),
                end = Offset(startX + width, size.height),
            ),
        )
    }
}

/** Placeholder block for skeleton screens. Size it with [modifier]. */
@Composable
fun ShimmerBox(
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.small,
) {
    Box(modifier = modifier.clip(shape).shimmer())
}

@PreviewLightDark
@Composable
private fun ShimmerBoxPreview() = TestAgenticAISteupTheme(dynamicColor = false) {
    Column(
        modifier = Modifier.padding(AppTheme.spacing.lg),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
    ) {
        ShimmerBox(Modifier.fillMaxWidth().height(120.dp), shape = MaterialTheme.shapes.medium)
        ShimmerBox(Modifier.fillMaxWidth(0.7f).height(AppTheme.spacing.lg))
        ShimmerBox(Modifier.fillMaxWidth(0.4f).height(AppTheme.spacing.lg))
    }
}
