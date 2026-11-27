package com.example.testagenticaisteup.core.network.auth

import com.example.testagenticaisteup.core.security.session.SessionEvent
import com.example.testagenticaisteup.core.security.session.SessionManager
import com.example.testagenticaisteup.core.security.token.AuthTokens
import com.example.testagenticaisteup.core.testing.security.FakeTokenStorage
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.json.Json
import mockwebserver3.Dispatcher
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import mockwebserver3.RecordedRequest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import org.junit.After
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create
import java.util.concurrent.atomic.AtomicInteger

class TokenAuthenticatorTest {
    private val server = MockWebServer()
    private val tokenStorage = FakeTokenStorage()
    private val sessionManager = SessionManager(tokenStorage, CoroutineScope(Dispatchers.Unconfined))
    private val refreshCalls = AtomicInteger(0)
    private val dataCalls = AtomicInteger(0)
    private var refreshSucceeds = true

    private lateinit var client: OkHttpClient

    @Before
    fun setUp() {
        server.dispatcher =
            object : Dispatcher() {
                override fun dispatch(request: RecordedRequest): MockResponse =
                    when (request.url.encodedPath) {
                        "/auth/refresh" -> {
                            refreshCalls.incrementAndGet()
                            Thread.sleep(REFRESH_LATENCY_MS) // widen the race window for the concurrency test
                            if (refreshSucceeds) {
                                MockResponse(code = 200, body = """{"access_token":"new","refresh_token":"r2"}""")
                            } else {
                                MockResponse(code = 400)
                            }
                        }

                        else -> {
                            dataCalls.incrementAndGet()
                            if (request.headers["Authorization"] == "Bearer new") {
                                MockResponse(code = 200, body = "ok")
                            } else {
                                MockResponse(code = 401)
                            }
                        }
                    }
            }
        server.start()

        val json = Json { ignoreUnknownKeys = true }
        val refreshApi =
            Retrofit.Builder()
                .baseUrl(server.url("/"))
                .client(OkHttpClient())
                .addConverterFactory(json.asConverterFactory(JSON_MEDIA_TYPE.toMediaType()))
                .build()
                .create<AuthRefreshApi>()

        client =
            OkHttpClient.Builder()
                .addInterceptor(AuthInterceptor(tokenStorage))
                .authenticator(TokenAuthenticator(tokenStorage, refreshApi, sessionManager))
                .build()

        runBlocking { tokenStorage.save(AuthTokens(accessToken = "old", refreshToken = "r1")) }
    }

    @After
    fun tearDown() {
        server.close()
    }

    @Test
    fun `given 401 when refresh succeeds then retries with new token and saves it`() =
        runBlocking {
            val response = execute()

            assertThat(response.first).isEqualTo(200)
            assertThat(response.second).isEqualTo("ok")
            assertThat(refreshCalls.get()).isEqualTo(1)
            assertThat(tokenStorage.get()).isEqualTo(AuthTokens(accessToken = "new", refreshToken = "r2"))
        }

    @Test
    fun `given concurrent 401s when refreshing then refresh is called once`() =
        runBlocking {
            val codes = (1..CONCURRENT_REQUESTS).map { async(Dispatchers.IO) { execute().first } }.awaitAll()

            assertThat(codes).containsExactlyElementsIn(List(CONCURRENT_REQUESTS) { 200 })
            assertThat(refreshCalls.get()).isEqualTo(1)
        }

    @Test
    fun `given refresh fails then session expires and request is not retried in a loop`() =
        runBlocking {
            refreshSucceeds = false
            val expired = async(Dispatchers.Unconfined) { withTimeout(TIMEOUT_MS) { sessionManager.events.first() } }

            val response = execute()

            assertThat(response.first).isEqualTo(401)
            assertThat(refreshCalls.get()).isEqualTo(1)
            assertThat(dataCalls.get()).isEqualTo(1)
            assertThat(expired.await()).isEqualTo(SessionEvent.Expired)
            assertThat(tokenStorage.get()).isNull()
        }

    private fun execute(): Pair<Int, String> =
        client.newCall(Request.Builder().url(server.url("/data")).build()).execute().use { it.code to it.body.string() }

    private companion object {
        const val CONCURRENT_REQUESTS = 5
        const val REFRESH_LATENCY_MS = 100L
        const val TIMEOUT_MS = 5_000L
        const val JSON_MEDIA_TYPE = "application/json"
    }
}
