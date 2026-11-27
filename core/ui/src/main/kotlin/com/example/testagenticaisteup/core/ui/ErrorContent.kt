package com.example.testagenticaisteup.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.component.AppButton
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

/**
 * Error state: icon + title + [message] + optional retry button (hidden when [onRetry] is null).
 * Pass `Modifier.fillMaxSize()` for a full-screen state.
 */
@Composable
fun ErrorContent(
    message: UiText,
    onRetry: (() -> Unit)?,
    modifier: Modifier = Modifier,
    title: String = stringResource(R.string.ui_error_title),
) {
    Column(
        modifier = modifier.padding(AppTheme.spacing.xl),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(
            imageVector = AppIcons.ErrorOutline,
            contentDescription = null,
            modifier = Modifier.size(AppTheme.spacing.xxxl),
            tint = MaterialTheme.colorScheme.error,
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier.semantics { heading() },
        )
        Text(
            text = message.asString(),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
        )
        if (onRetry != null) {
            AppButton(
                text = stringResource(R.string.ui_retry),
                onClick = onRetry,
                leadingIcon = AppIcons.Refresh,
            )
        }
    }
}

@PreviewLightDark
@PreviewFontScale
@Composable
private fun ErrorContentPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        ErrorContent(
            message = UiText.StringResource(R.string.error_no_internet),
            onRetry = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
