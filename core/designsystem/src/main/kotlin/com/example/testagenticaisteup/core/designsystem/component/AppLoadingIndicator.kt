package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.testagenticaisteup.core.designsystem.R
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

private val DefaultIndicatorSize = 40.dp
private const val STROKE_WIDTH_RATIO = 10f

/** Indeterminate circular loader announced as "Loading". */
@Composable
fun AppLoadingIndicator(
    modifier: Modifier = Modifier,
    size: Dp = DefaultIndicatorSize,
) {
    val description = stringResource(R.string.designsystem_loading)
    CircularProgressIndicator(
        modifier =
            modifier
                .size(size)
                .semantics { contentDescription = description },
        strokeWidth = size / STROKE_WIDTH_RATIO,
    )
}

@PreviewLightDark
@Composable
private fun AppLoadingIndicatorPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.lg)) {
            AppLoadingIndicator(size = AppTheme.spacing.xl)
            AppLoadingIndicator()
            AppLoadingIndicator(size = AppTheme.spacing.xxxl)
        }
    }
