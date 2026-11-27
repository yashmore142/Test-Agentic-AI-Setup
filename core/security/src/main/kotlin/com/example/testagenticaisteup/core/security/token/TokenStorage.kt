package com.example.testagenticaisteup.core.security.token

import kotlinx.coroutines.flow.Flow

/** Encrypted persistence for [AuthTokens]. */
interface TokenStorage {
    val tokens: Flow<AuthTokens?>

    suspend fun get(): AuthTokens?

    suspend fun save(tokens: AuthTokens)

    suspend fun clear()
}
