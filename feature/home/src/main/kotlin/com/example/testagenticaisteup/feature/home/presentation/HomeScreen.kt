package com.example.testagenticaisteup.feature.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.component.AppScaffold
import com.example.testagenticaisteup.core.designsystem.component.AppTopBar
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme
import com.example.testagenticaisteup.core.ui.EmptyContent
import com.example.testagenticaisteup.core.ui.ErrorContent
import com.example.testagenticaisteup.core.ui.LoadingContent
import com.example.testagenticaisteup.core.ui.UiText
import com.example.testagenticaisteup.feature.home.R
import com.example.testagenticaisteup.feature.home.domain.model.Article
import com.example.testagenticaisteup.feature.home.presentation.components.ArticleCard
import kotlinx.collections.immutable.persistentListOf

/** Stateless, previewable. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun HomeScreen(
    uiState: HomeUiState,
    onAction: (HomeUiAction) -> Unit,
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
) {
    AppScaffold(
        modifier = modifier,
        topBar = { AppTopBar(title = stringResource(R.string.home_title)) },
        snackbarHostState = snackbarHostState,
    ) { padding ->
        val contentModifier =
            Modifier
                .fillMaxSize()
                .padding(padding)
        when {
            uiState.isLoading && uiState.articles.isEmpty() -> {
                LoadingContent(contentModifier)
            }

            uiState.errorMessage != null -> {
                ErrorContent(
                    message = uiState.errorMessage,
                    onRetry = { onAction(HomeUiAction.Retry) },
                    modifier = contentModifier,
                )
            }

            else -> {
                PullToRefreshBox(
                    isRefreshing = uiState.isRefreshing,
                    onRefresh = { onAction(HomeUiAction.Refresh) },
                    modifier = contentModifier,
                ) {
                    if (uiState.articles.isEmpty()) {
                        EmptyContent(
                            title = stringResource(R.string.home_empty_title),
                            message = stringResource(R.string.home_empty_message),
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(AppTheme.spacing.lg),
                            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
                        ) {
                            items(uiState.articles, key = { it.id }, contentType = { "article" }) { article ->
                                ArticleCard(article = article)
                            }
                        }
                    }
                }
            }
        }
    }
}

private val previewArticles =
    persistentListOf(
        Article("1", "Clean Architecture on Android", "Layers and modules.", "Android Team", null, 2),
        Article("2", "Secure token storage", "Keystore-backed AES-GCM.", "Security Guild", null, 1),
    )

@PreviewLightDark
@Composable
private fun HomeScreenContentPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        HomeScreen(uiState = HomeUiState(articles = previewArticles), onAction = {})
    }

@PreviewLightDark
@Composable
private fun HomeScreenLoadingPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        HomeScreen(uiState = HomeUiState(isLoading = true), onAction = {})
    }

@PreviewLightDark
@Composable
private fun HomeScreenErrorPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        HomeScreen(uiState = HomeUiState(errorMessage = UiText.DynamicString("No internet connection.")), onAction = {})
    }
