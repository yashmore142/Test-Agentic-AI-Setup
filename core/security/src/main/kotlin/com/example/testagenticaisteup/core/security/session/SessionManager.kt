package com.example.testagenticaisteup.core.security.session

import com.example.testagenticaisteup.core.common.dispatcher.ApplicationScope
import com.example.testagenticaisteup.core.security.token.AuthTokens
import com.example.testagenticaisteup.core.security.token.TokenStorage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

sealed interface SessionEvent {
    data object Expired : SessionEvent
}

/** Session state for the UI. Features see only this — never the tokens themselves. */
@Singleton
class SessionManager
    @Inject
    constructor(
        private val tokenStorage: TokenStorage,
        @ApplicationScope private val appScope: CoroutineScope,
    ) {
        val isLoggedIn: Flow<Boolean> = tokenStorage.tokens.map { it != null }.distinctUntilChanged()

        private val _events = MutableSharedFlow<SessionEvent>(extraBufferCapacity = 1)
        val events: SharedFlow<SessionEvent> = _events.asSharedFlow()

        suspend fun onLogin(tokens: AuthTokens) = tokenStorage.save(tokens)

        suspend fun logout() = tokenStorage.clear()

        fun onSessionExpired() {
            appScope.launch { tokenStorage.clear() }
            _events.tryEmit(SessionEvent.Expired)
        }
    }
