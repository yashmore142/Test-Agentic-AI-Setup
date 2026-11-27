package com.example.testagenticaisteup.core.data.repository

import com.example.testagenticaisteup.core.datastore.UserPreferencesDataSource
import com.example.testagenticaisteup.core.domain.repository.UserPreferencesRepository
import com.example.testagenticaisteup.core.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class DefaultUserPreferencesRepository
    @Inject
    constructor(
        private val dataSource: UserPreferencesDataSource,
    ) : UserPreferencesRepository {
        override val themeMode: Flow<ThemeMode> = dataSource.themeMode

        override suspend fun setThemeMode(themeMode: ThemeMode) = dataSource.setThemeMode(themeMode)
    }
