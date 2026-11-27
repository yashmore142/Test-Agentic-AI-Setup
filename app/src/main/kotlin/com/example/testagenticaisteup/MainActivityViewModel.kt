package com.example.testagenticaisteup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testagenticaisteup.core.domain.usecase.ObserveThemeModeUseCase
import com.example.testagenticaisteup.core.model.ThemeMode
import com.example.testagenticaisteup.core.security.session.SessionEvent
import com.example.testagenticaisteup.core.security.session.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class MainActivityViewModel
    @Inject
    constructor(
        sessionManager: SessionManager,
        observeThemeMode: ObserveThemeModeUseCase,
    ) : ViewModel() {
        val uiState: StateFlow<MainActivityUiState> =
            combine(sessionManager.isLoggedIn, observeThemeMode()) { isLoggedIn, themeMode ->
                MainActivityUiState.Success(isLoggedIn = isLoggedIn, themeMode = themeMode)
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = MainActivityUiState.Loading,
            )

        val sessionEvents: Flow<SessionEvent> = sessionManager.events

        private companion object {
            const val STOP_TIMEOUT_MS = 5_000L
        }
    }

sealed interface MainActivityUiState {
    data object Loading : MainActivityUiState

    data class Success(val isLoggedIn: Boolean, val themeMode: ThemeMode) : MainActivityUiState
}
