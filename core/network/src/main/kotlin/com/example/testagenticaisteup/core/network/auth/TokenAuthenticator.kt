package com.example.testagenticaisteup.core.network.auth

import com.example.testagenticaisteup.core.common.result.AppResult
import com.example.testagenticaisteup.core.network.safeApiCall
import com.example.testagenticaisteup.core.security.session.SessionManager
import com.example.testagenticaisteup.core.security.token.TokenStorage
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import javax.inject.Inject

/**
 * On 401: refresh once (guarded by a [Mutex] so concurrent 401s trigger a single refresh), save, retry.
 * Refresh failure → session expired (tokens cleared, UI navigates to auth). Gives up after [MAX_RETRIES].
 */
internal class TokenAuthenticator
    @Inject
    constructor(
        private val tokenStorage: TokenStorage,
        private val refreshApi: AuthRefreshApi,
        private val sessionManager: SessionManager,
    ) : Authenticator {
        private val mutex = Mutex()

        override fun authenticate(route: Route?, response: Response): Request? {
            if (response.retryCount() >= MAX_RETRIES) return null
            val failedToken = response.request.header(HEADER_AUTHORIZATION)?.removePrefix(BEARER_PREFIX)

            val newToken =
                runBlocking {
                    mutex.withLock {
                        val current = tokenStorage.get() ?: return@withLock null
                        // Another request already refreshed while we waited → just retry with the new token.
                        if (current.accessToken != failedToken) return@withLock current.accessToken

                        when (val result = safeApiCall { refreshApi.refresh(RefreshRequest(current.refreshToken)) }) {
                            is AppResult.Success -> {
                                val newTokens = result.data.toAuthTokens()
                                tokenStorage.save(newTokens)
                                newTokens.accessToken
                            }

                            is AppResult.Failure -> {
                                sessionManager.onSessionExpired()
                                null
                            }
                        }
                    }
                } ?: return null

            return response.request.newBuilder().header(HEADER_AUTHORIZATION, "$BEARER_PREFIX$newToken").build()
        }

        private fun Response.retryCount(): Int = generateSequence(priorResponse) { it.priorResponse }.count()

        private companion object {
            const val MAX_RETRIES = 2
        }
    }
