package com.example.testagenticaisteup

import app.cash.turbine.test
import com.example.testagenticaisteup.core.domain.usecase.ObserveThemeModeUseCase
import com.example.testagenticaisteup.core.model.ThemeMode
import com.example.testagenticaisteup.core.security.session.SessionManager
import com.example.testagenticaisteup.core.security.token.AuthTokens
import com.example.testagenticaisteup.core.testing.MainDispatcherRule
import com.example.testagenticaisteup.core.testing.repository.FakeUserPreferencesRepository
import com.example.testagenticaisteup.core.testing.security.FakeTokenStorage
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

class MainActivityViewModelTest {
    @get:Rule val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `given logged in with dark theme then emits success`() =
        runTest {
            val sessionManager = SessionManager(FakeTokenStorage(AuthTokens("a", "r")), backgroundScope)
            val viewModel =
                MainActivityViewModel(
                    sessionManager,
                    ObserveThemeModeUseCase(FakeUserPreferencesRepository(ThemeMode.DARK)),
                )

            viewModel.uiState.test {
                assertThat(
                    awaitItem(),
                ).isEqualTo(MainActivityUiState.Success(isLoggedIn = true, themeMode = ThemeMode.DARK))
            }
        }
}
