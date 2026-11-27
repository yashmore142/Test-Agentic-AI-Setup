package com.example.testagenticaisteup.feature.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testagenticaisteup.core.common.result.AppResult
import com.example.testagenticaisteup.core.ui.asUiText
import com.example.testagenticaisteup.feature.home.domain.usecase.GetArticlesUseCase
import com.example.testagenticaisteup.feature.home.domain.usecase.RefreshArticlesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class HomeViewModel
    @Inject
    constructor(
        getArticles: GetArticlesUseCase,
        private val refreshArticles: RefreshArticlesUseCase,
    ) : ViewModel() {
        private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
        val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

        private val _effects = Channel<HomeUiEffect>(Channel.BUFFERED)
        val effects: Flow<HomeUiEffect> = _effects.receiveAsFlow()

        private var refreshJob: Job? = null

        init {
            getArticles()
                .onEach { articles -> _uiState.update { it.copy(articles = articles.toImmutableList()) } }
                .launchIn(viewModelScope)
            refresh()
        }

        fun onAction(action: HomeUiAction) {
            when (action) {
                HomeUiAction.Refresh, HomeUiAction.Retry -> refresh()
            }
        }

        private fun refresh() {
            if (refreshJob?.isActive == true) return
            refreshJob =
                viewModelScope.launch {
                    _uiState.update { state ->
                        val hasContent = state.articles.isNotEmpty()
                        state.copy(isLoading = !hasContent, isRefreshing = hasContent, errorMessage = null)
                    }
                    val result = refreshArticles()
                    if (result is AppResult.Failure) {
                        val message = result.error.asUiText()
                        if (_uiState.value.articles.isEmpty()) {
                            _uiState.update { it.copy(errorMessage = message) }
                        } else {
                            _effects.send(HomeUiEffect.ShowSnackbar(message))
                        }
                    }
                    _uiState.update { it.copy(isLoading = false, isRefreshing = false) }
                }
        }
    }
