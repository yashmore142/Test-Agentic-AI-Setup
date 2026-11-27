package com.example.testagenticaisteup.core.domain.usecase

import com.example.testagenticaisteup.core.domain.repository.UserPreferencesRepository
import com.example.testagenticaisteup.core.model.ThemeMode
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test

class ThemeModeUseCasesTest {
    private val repository =
        object : UserPreferencesRepository {
            override val themeMode = MutableStateFlow(ThemeMode.SYSTEM)

            override suspend fun setThemeMode(themeMode: ThemeMode) {
                this.themeMode.value = themeMode
            }
        }

    @Test
    fun `given dark selected when observe then emits dark`() =
        runTest {
            SetThemeModeUseCase(repository)(ThemeMode.DARK)

            assertThat(ObserveThemeModeUseCase(repository)().first()).isEqualTo(ThemeMode.DARK)
        }
}
