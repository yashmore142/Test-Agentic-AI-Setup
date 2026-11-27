package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.node.DrawModifierNode
import androidx.compose.ui.node.ModifierNodeElement
import androidx.compose.ui.node.invalidateDraw
import androidx.compose.ui.platform.InspectorInfo
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme
import kotlinx.coroutines.launch

private const val SHIMMER_DURATION_MILLIS = 1_200
private const val SHIMMER_TRAVEL = 2f

/**
 * Skeleton-loading effect: replaces the drawing of the modified element with an animated gradient (the element
 * keeps its layout size). Implemented as a [Modifier.Node] — the animation runs in the node's coroutine scope and
 * is read only in the draw phase, so it never recomposes. Honors the system animator duration scale.
 * Prefer [ShimmerBox], which supplies theme colors.
 */
fun Modifier.shimmer(baseColor: Color, highlightColor: Color): Modifier =
    this then ShimmerElement(baseColor, highlightColor)

private data class ShimmerElement(
    val baseColor: Color,
    val highlightColor: Color,
) : ModifierNodeElement<ShimmerNode>() {
    override fun create() = ShimmerNode(baseColor, highlightColor)

    override fun update(node: ShimmerNode) {
        node.baseColor = baseColor
        node.highlightColor = highlightColor
        node.invalidateDraw()
    }

    override fun InspectorInfo.inspectableProperties() {
        name = "shimmer"
        properties["baseColor"] = baseColor
        properties["highlightColor"] = highlightColor
    }
}

private class ShimmerNode(
    var baseColor: Color,
    var highlightColor: Color,
) : Modifier.Node(),
    DrawModifierNode {
    private val progress = Animatable(0f)

    override fun onAttach() {
        coroutineScope.launch {
            progress.animateTo(
                targetValue = 1f,
                animationSpec =
                    infiniteRepeatable(
                        animation = tween(durationMillis = SHIMMER_DURATION_MILLIS, easing = LinearEasing),
                        repeatMode = RepeatMode.Restart,
                    ),
            )
        }
    }

    override fun ContentDrawScope.draw() {
        val width = size.width
        val startX = -width + progress.value * SHIMMER_TRAVEL * width
        drawRect(
            brush =
                Brush.linearGradient(
                    colors = listOf(baseColor, highlightColor, baseColor),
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
    Box(
        modifier =
            modifier
                .clip(shape)
                .shimmer(
                    baseColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    highlightColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ),
    )
}

@PreviewLightDark
@Composable
private fun ShimmerBoxPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
        ) {
            ShimmerBox(Modifier.fillMaxWidth().height(120.dp), shape = MaterialTheme.shapes.medium)
            ShimmerBox(Modifier.fillMaxWidth(0.7f).height(AppTheme.spacing.lg))
            ShimmerBox(Modifier.fillMaxWidth(0.4f).height(AppTheme.spacing.lg))
        }
    }
