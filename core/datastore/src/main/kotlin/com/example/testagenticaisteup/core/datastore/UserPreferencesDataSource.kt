package com.example.testagenticaisteup.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.testagenticaisteup.core.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

/** Non-sensitive user preferences. Tokens never go here — see `core:security`. */
class UserPreferencesDataSource
    @Inject
    constructor(
        private val dataStore: DataStore<Preferences>,
    ) {
        val themeMode: Flow<ThemeMode> =
            dataStore.data
                .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
                .map { prefs ->
                    prefs[KEY_THEME_MODE]?.let { stored -> ThemeMode.entries.firstOrNull { it.name == stored } }
                        ?: ThemeMode.SYSTEM
                }
                .distinctUntilChanged()

        suspend fun setThemeMode(themeMode: ThemeMode) {
            dataStore.edit { it[KEY_THEME_MODE] = themeMode.name }
        }

        private companion object {
            val KEY_THEME_MODE = stringPreferencesKey("theme_mode")
        }
    }
