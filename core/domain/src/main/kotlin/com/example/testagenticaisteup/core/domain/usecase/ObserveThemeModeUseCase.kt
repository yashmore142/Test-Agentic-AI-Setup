package com.example.testagenticaisteup.core.domain.usecase

import com.example.testagenticaisteup.core.domain.repository.UserPreferencesRepository
import com.example.testagenticaisteup.core.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveThemeModeUseCase
    @Inject
    constructor(
        private val userPreferencesRepository: UserPreferencesRepository,
    ) {
        operator fun invoke(): Flow<ThemeMode> = userPreferencesRepository.themeMode
    }
