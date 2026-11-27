package com.example.testagenticaisteup.feature.home.presentation

import androidx.compose.runtime.Immutable
import com.example.testagenticaisteup.core.ui.UiText
import com.example.testagenticaisteup.feature.home.domain.model.Article
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
internal data class HomeUiState(
    /** First load with nothing to show yet. */
    val isLoading: Boolean = false,
    /** Pull-to-refresh while content is visible. */
    val isRefreshing: Boolean = false,
    val articles: ImmutableList<Article> = persistentListOf(),
    /** Full-screen error, only when there is no content to fall back on. */
    val errorMessage: UiText? = null,
)
