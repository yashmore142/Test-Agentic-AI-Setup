package com.example.testagenticaisteup.core.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

/** Generic load state for a screen section. Build it in the ViewModel from `UiState`. */
@Immutable
sealed interface ContentState<out T> {
    data object Loading : ContentState<Nothing>

    data class Error(val message: UiText) : ContentState<Nothing>

    data object Empty : ContentState<Nothing>

    data class Success<out T>(val data: T) : ContentState<T>
}

/**
 * Switches (with a crossfade) between loading / error / empty / content slots for [state].
 * Successive `Success` values do not crossfade — only changes of state kind animate.
 */
@Composable
fun <T> StatefulContent(
    state: ContentState<T>,
    onRetry: (() -> Unit)?,
    modifier: Modifier = Modifier,
    loading: @Composable () -> Unit = { LoadingContent(Modifier.fillMaxSize()) },
    error: @Composable (UiText) -> Unit = { message ->
        ErrorContent(message = message, onRetry = onRetry, modifier = Modifier.fillMaxSize())
    },
    empty: @Composable () -> Unit = {
        EmptyContent(title = stringResource(R.string.ui_empty_title), message = null, modifier = Modifier.fillMaxSize())
    },
    content: @Composable (T) -> Unit,
) {
    AnimatedContent(
        targetState = state,
        modifier = modifier,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        contentKey = { it::class },
        label = "StatefulContent",
    ) { target ->
        when (target) {
            ContentState.Loading -> loading()
            is ContentState.Error -> error(target.message)
            ContentState.Empty -> empty()
            is ContentState.Success -> content(target.data)
        }
    }
}

@PreviewLightDark
@Composable
private fun StatefulContentSuccessPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        StatefulContent(state = ContentState.Success("Loaded data"), onRetry = {}) { Text(it) }
    }

@PreviewLightDark
@Composable
private fun StatefulContentLoadingPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        StatefulContent<String>(state = ContentState.Loading, onRetry = {}) { Text(it) }
    }

@PreviewLightDark
@Composable
private fun StatefulContentErrorPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        StatefulContent<String>(
            state = ContentState.Error(UiText.StringResource(R.string.error_server)),
            onRetry = {},
        ) { Text(it) }
    }

@PreviewLightDark
@Composable
private fun StatefulContentEmptyPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        StatefulContent<String>(state = ContentState.Empty, onRetry = {}) { Text(it) }
    }
