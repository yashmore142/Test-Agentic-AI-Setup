package com.example.testagenticaisteup.core.datastore

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import app.cash.turbine.test
import com.example.testagenticaisteup.core.model.ThemeMode
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class UserPreferencesDataSourceTest {
    @get:Rule val tmpFolder: TemporaryFolder = TemporaryFolder.builder().assureDeletion().build()

    private fun TestScope.dataSource() =
        UserPreferencesDataSource(
            PreferenceDataStoreFactory.create(
                scope = backgroundScope,
                produceFile = { File(tmpFolder.root, "user_preferences.preferences_pb") },
            ),
        )

    @Test
    fun `given nothing stored when observing then defaults to SYSTEM`() =
        runTest {
            dataSource().themeMode.test { assertThat(awaitItem()).isEqualTo(ThemeMode.SYSTEM) }
        }

    @Test
    fun `given dark set when observing then emits DARK`() =
        runTest {
            val dataSource = dataSource()
            dataSource.themeMode.test {
                assertThat(awaitItem()).isEqualTo(ThemeMode.SYSTEM)
                dataSource.setThemeMode(ThemeMode.DARK)
                assertThat(awaitItem()).isEqualTo(ThemeMode.DARK)
            }
        }
}
