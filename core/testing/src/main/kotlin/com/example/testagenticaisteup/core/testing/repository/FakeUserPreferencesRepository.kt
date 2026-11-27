package com.example.testagenticaisteup.core.testing.repository

import com.example.testagenticaisteup.core.domain.repository.UserPreferencesRepository
import com.example.testagenticaisteup.core.model.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow

class FakeUserPreferencesRepository(initial: ThemeMode = ThemeMode.SYSTEM) : UserPreferencesRepository {
    override val themeMode = MutableStateFlow(initial)

    override suspend fun setThemeMode(themeMode: ThemeMode) {
        this.themeMode.value = themeMode
    }
}
