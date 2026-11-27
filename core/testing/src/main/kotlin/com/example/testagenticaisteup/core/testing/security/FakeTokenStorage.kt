package com.example.testagenticaisteup.core.testing.security

import com.example.testagenticaisteup.core.security.token.AuthTokens
import com.example.testagenticaisteup.core.security.token.TokenStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** In-memory [TokenStorage] for feature and network tests. */
class FakeTokenStorage(initial: AuthTokens? = null) : TokenStorage {
    private val state = MutableStateFlow(initial)

    override val tokens: StateFlow<AuthTokens?> = state.asStateFlow()

    override suspend fun get(): AuthTokens? = state.value

    override suspend fun save(tokens: AuthTokens) {
        state.value = tokens
    }

    override suspend fun clear() {
        state.value = null
    }
}
