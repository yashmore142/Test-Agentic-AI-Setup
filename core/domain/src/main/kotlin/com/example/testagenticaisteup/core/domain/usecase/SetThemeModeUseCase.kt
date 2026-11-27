package com.example.testagenticaisteup.core.domain.usecase

import com.example.testagenticaisteup.core.domain.repository.UserPreferencesRepository
import com.example.testagenticaisteup.core.model.ThemeMode
import javax.inject.Inject

class SetThemeModeUseCase
    @Inject
    constructor(
        private val userPreferencesRepository: UserPreferencesRepository,
    ) {
        suspend operator fun invoke(themeMode: ThemeMode) = userPreferencesRepository.setThemeMode(themeMode)
    }
