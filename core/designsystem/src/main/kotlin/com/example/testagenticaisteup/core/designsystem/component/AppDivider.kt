package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

enum class AppDividerOrientation { Horizontal, Vertical }

/** Hairline divider in `outlineVariant`. */
@Composable
fun AppDivider(
    modifier: Modifier = Modifier,
    orientation: AppDividerOrientation = AppDividerOrientation.Horizontal,
) {
    val color = MaterialTheme.colorScheme.outlineVariant
    when (orientation) {
        AppDividerOrientation.Horizontal -> HorizontalDivider(modifier = modifier, color = color)
        AppDividerOrientation.Vertical -> VerticalDivider(modifier = modifier, color = color)
    }
}

@PreviewLightDark
@Composable
private fun AppDividerPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Column {
            Text("Above")
            AppDivider()
            Text("Below")
            Row(Modifier.height(AppTheme.spacing.xl)) {
                Text("Left")
                AppDivider(orientation = AppDividerOrientation.Vertical)
                Text("Right")
            }
        }
    }
