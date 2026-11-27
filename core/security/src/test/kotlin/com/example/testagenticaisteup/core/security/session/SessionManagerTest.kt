package com.example.testagenticaisteup.core.security.session

import app.cash.turbine.test
import com.example.testagenticaisteup.core.security.token.AuthTokens
import com.example.testagenticaisteup.core.testing.security.FakeTokenStorage
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SessionManagerTest {
    private val tokenStorage = FakeTokenStorage()
    private val tokens = AuthTokens("a", "r")

    @Test
    fun `given login then logout when observing isLoggedIn then emits false true false`() =
        runTest {
            val sessionManager = SessionManager(tokenStorage, backgroundScope)

            sessionManager.isLoggedIn.test {
                assertThat(awaitItem()).isFalse()
                sessionManager.onLogin(tokens)
                assertThat(awaitItem()).isTrue()
                sessionManager.logout()
                assertThat(awaitItem()).isFalse()
            }
        }

    @Test
    fun `given logged in when session expires then emits Expired and clears tokens`() =
        runTest(UnconfinedTestDispatcher()) {
            val sessionManager = SessionManager(tokenStorage, backgroundScope)
            sessionManager.onLogin(tokens)

            sessionManager.events.test {
                sessionManager.onSessionExpired()
                assertThat(awaitItem()).isEqualTo(SessionEvent.Expired)
            }
            assertThat(tokenStorage.get()).isNull()
        }

    @Test
    fun `auth tokens toString never contains secrets`() {
        assertThat(AuthTokens("secret-access", "secret-refresh").toString()).doesNotContain("secret")
    }
}
