package com.example.testagenticaisteup.feature.home.data

import app.cash.turbine.test
import com.example.testagenticaisteup.core.common.result.AppResult
import com.example.testagenticaisteup.core.common.result.DataError
import com.example.testagenticaisteup.feature.home.data.remote.ArticleApi
import com.example.testagenticaisteup.feature.home.data.repository.DefaultArticleRepository
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import okhttp3.MediaType.Companion.toMediaType
import org.junit.After
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create

@OptIn(ExperimentalCoroutinesApi::class)
class DefaultArticleRepositoryTest {
    private val server = MockWebServer()
    private lateinit var repository: DefaultArticleRepository

    @Before
    fun setUp() {
        server.start()
        val json =
            Json {
                ignoreUnknownKeys = true
                explicitNulls = false
                coerceInputValues = true
            }
        val api =
            Retrofit.Builder()
                .baseUrl(server.url("/"))
                .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
                .build()
                .create<ArticleApi>()
        repository = DefaultArticleRepository(api, UnconfinedTestDispatcher())
    }

    @After
    fun tearDown() = server.close()

    @Test
    fun `given 200 when refresh then caches mapped articles`() =
        runTest {
            server.enqueue(
                MockResponse(
                    code = 200,
                    body =
                        """
                        [{"id":"1","title":"Hello","summary":"S","author":"A",
                          "image_url":null,"published_at":5,"extra":1}]
                        """.trimIndent(),
                ),
            )

            repository.observeArticles().test {
                assertThat(awaitItem()).isEmpty()
                assertThat(repository.refresh()).isEqualTo(AppResult.Success(Unit))
                val articles = awaitItem()
                assertThat(articles.single().title).isEqualTo("Hello")
                assertThat(articles.single().publishedAtEpochMillis).isEqualTo(5)
            }
            assertThat(server.takeRequest().url.encodedPath).isEqualTo("/articles")
        }

    @Test
    fun `given 500 when refresh then server error and cache untouched`() =
        runTest {
            server.enqueue(MockResponse(code = 500))

            assertThat(repository.refresh()).isEqualTo(AppResult.Failure(DataError.Network.SERVER))
            repository.observeArticles().test { assertThat(awaitItem()).isEmpty() }
        }

    @Test
    fun `given malformed body when refresh then serialization error`() =
        runTest {
            server.enqueue(MockResponse(code = 200, body = """{"not":"a list"}"""))

            assertThat(repository.refresh()).isEqualTo(AppResult.Failure(DataError.Network.SERIALIZATION))
        }
}
