package com.example.testagenticaisteup.core.security.token

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.testagenticaisteup.core.common.dispatcher.IoDispatcher
import com.example.testagenticaisteup.core.security.crypto.TokenCipher
import com.example.testagenticaisteup.core.security.di.SecureDataStore
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.IOException
import java.security.GeneralSecurityException
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.io.encoding.Base64

/** Stores only Base64(iv + AES-GCM ciphertext) in the dedicated `secure_session` DataStore. */
@Singleton
internal class SecureTokenStorage
    @Inject
    constructor(
        @SecureDataStore private val dataStore: DataStore<Preferences>,
        private val cipher: TokenCipher,
        private val json: Json,
        @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    ) : TokenStorage {
        override val tokens: Flow<AuthTokens?> =
            dataStore.data
                .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
                .map { prefs -> prefs[KEY_TOKENS]?.let(::decode) }
                .distinctUntilChanged()
                .flowOn(ioDispatcher)

        override suspend fun get(): AuthTokens? = tokens.first()

        override suspend fun save(tokens: AuthTokens) =
            withContext(ioDispatcher) {
                val encrypted = cipher.encrypt(json.encodeToString(AuthTokens.serializer(), tokens).encodeToByteArray())
                dataStore.edit { it[KEY_TOKENS] = Base64.encode(encrypted) }
                Unit
            }

        override suspend fun clear() =
            withContext(ioDispatcher) {
                dataStore.edit { it.remove(KEY_TOKENS) }
                Unit
            }

        private fun decode(value: String): AuthTokens? =
            try {
                val plain = cipher.decrypt(Base64.decode(value))
                json.decodeFromString(AuthTokens.serializer(), plain.decodeToString())
            } catch (e: GeneralSecurityException) {
                // Key invalidated / data restored to another device → unusable. Wipe the key and force re-login.
                cipher.reset()
                null
            } catch (e: IllegalArgumentException) {
                null // corrupt Base64 / JSON (SerializationException is an IllegalArgumentException)
            }

        private companion object {
            val KEY_TOKENS = stringPreferencesKey("auth_tokens")
        }
    }
