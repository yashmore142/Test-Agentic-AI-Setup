package com.example.testagenticaisteup.core.security.token

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import app.cash.turbine.test
import com.example.testagenticaisteup.core.testing.security.FakeTokenCipher
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

@OptIn(ExperimentalCoroutinesApi::class)
class SecureTokenStorageTest {
    @get:Rule val tmpFolder: TemporaryFolder = TemporaryFolder.builder().assureDeletion().build()

    private val testDispatcher = UnconfinedTestDispatcher()
    private val cipher = FakeTokenCipher()
    private val tokens = AuthTokens(accessToken = "access-1", refreshToken = "refresh-1", expiresAtEpochSec = 42)

    private fun TestScope.createStorage(file: File = File(tmpFolder.root, "secure_session.preferences_pb")) =
        PreferenceDataStoreFactory.create(scope = backgroundScope, produceFile = { file }).let { dataStore ->
            dataStore to SecureTokenStorage(dataStore, cipher, Json, testDispatcher)
        }

    @Test
    fun `given saved tokens when get then returns same tokens`() =
        runTest(testDispatcher) {
            val (_, storage) = createStorage()

            storage.save(tokens)

            assertThat(storage.get()).isEqualTo(tokens)
        }

    @Test
    fun `given saved tokens when inspecting raw store then plaintext token is not stored`() =
        runTest(testDispatcher) {
            val (dataStore, storage) = createStorage()

            storage.save(tokens)

            dataStore.data.test {
                val raw = awaitItem()[stringPreferencesKey("auth_tokens")]
                assertThat(raw).isNotNull()
                assertThat(raw).doesNotContain("access-1")
                assertThat(raw).doesNotContain("refresh-1")
            }
        }

    @Test
    fun `given saved tokens when clear then emits null`() =
        runTest(testDispatcher) {
            val (_, storage) = createStorage()
            storage.save(tokens)

            storage.tokens.test {
                assertThat(awaitItem()).isEqualTo(tokens)
                storage.clear()
                assertThat(awaitItem()).isNull()
            }
        }

    @Test
    fun `given corrupt base64 when get then returns null`() =
        runTest(testDispatcher) {
            val (dataStore, storage) = createStorage()

            dataStore.edit { it[stringPreferencesKey("auth_tokens")] = "%%% not base64 %%%" }

            assertThat(storage.get()).isNull()
            assertThat(cipher.resetCount).isEqualTo(0)
        }

    @Test
    fun `given key invalidated when get then returns null and resets key`() =
        runTest(testDispatcher) {
            val (_, storage) = createStorage()
            storage.save(tokens)

            cipher.failOnDecrypt = true

            assertThat(storage.get()).isNull()
            assertThat(cipher.resetCount).isEqualTo(1)
        }
}
