package com.example.testagenticaisteup.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.component.AppButton
import com.example.testagenticaisteup.core.designsystem.component.AppButtonSize
import com.example.testagenticaisteup.core.designsystem.component.AppButtonVariant
import com.example.testagenticaisteup.core.designsystem.component.AppLoadingIndicator
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

/** Append state of a paginated list (independent of Paging 3; map `LoadState` to this if you use it). */
@Immutable
sealed interface PagingFooterState {
    data object Loading : PagingFooterState

    data class Error(val message: UiText) : PagingFooterState

    data object End : PagingFooterState
}

/** Last item of a paginated list: loader, inline error with retry, or end-of-list marker. */
@Composable
fun PagingFooter(
    loadState: PagingFooterState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(horizontal = AppTheme.spacing.lg, vertical = AppTheme.spacing.md),
        contentAlignment = Alignment.Center,
    ) {
        when (loadState) {
            PagingFooterState.Loading -> {
                AppLoadingIndicator(size = AppTheme.spacing.xl)
            }

            is PagingFooterState.Error -> {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = loadState.message.asString(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    AppButton(
                        text = stringResource(R.string.ui_retry),
                        onClick = onRetry,
                        variant = AppButtonVariant.Text,
                        size = AppButtonSize.Small,
                    )
                }
            }

            PagingFooterState.End -> {
                Text(
                    text = stringResource(R.string.ui_paging_end),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun PagingFooterPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Column {
            PagingFooter(loadState = PagingFooterState.Loading, onRetry = {})
            PagingFooter(
                loadState = PagingFooterState.Error(UiText.StringResource(R.string.error_no_internet)),
                onRetry = {},
            )
            PagingFooter(loadState = PagingFooterState.End, onRetry = {})
        }
    }
