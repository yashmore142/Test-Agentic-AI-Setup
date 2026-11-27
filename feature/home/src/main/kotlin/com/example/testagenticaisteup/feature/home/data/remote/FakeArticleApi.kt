package com.example.testagenticaisteup.feature.home.data.remote

import com.example.testagenticaisteup.feature.home.data.remote.dto.ArticleDto
import kotlinx.coroutines.delay
import javax.inject.Inject

/**
 * Stand-in for the backend until one exists (see `HomeModule`). Returns canned articles after a short delay
 * so loading states are visible.
 */
internal class FakeArticleApi
    @Inject
    constructor() : ArticleApi {
        override suspend fun getArticles(): List<ArticleDto> {
            delay(SIMULATED_LATENCY_MS)
            return SAMPLE_ARTICLES
        }

        private companion object {
            const val SIMULATED_LATENCY_MS = 600L
            const val BASE_TIME = 1_764_000_000_000L
            const val HOUR_MS = 3_600_000L

            val SAMPLE_ARTICLES =
                listOf(
                    ArticleDto(
                        id = "1",
                        title = "Clean Architecture on Android",
                        summary = "How domain, data and presentation layers fit together in a modular Compose app.",
                        author = "Android Team",
                        publishedAtEpochMillis = BASE_TIME,
                    ),
                    ArticleDto(
                        id = "2",
                        title = "Secure token storage with the Android Keystore",
                        summary = "AES-256-GCM keys that never leave secure hardware, with ciphertext in DataStore.",
                        author = "Security Guild",
                        publishedAtEpochMillis = BASE_TIME - HOUR_MS,
                    ),
                    ArticleDto(
                        id = "3",
                        title = "Unidirectional data flow in Compose",
                        summary = "One immutable UiState, one onAction, and one-off effects through a Channel.",
                        author = "UI Team",
                        publishedAtEpochMillis = BASE_TIME - 2 * HOUR_MS,
                    ),
                    ArticleDto(
                        id = "4",
                        title = "Type-safe navigation",
                        summary = "Serializable routes and NavGraphBuilder extensions keep features decoupled.",
                        author = null,
                        publishedAtEpochMillis = BASE_TIME - 3 * HOUR_MS,
                    ),
                )
        }
    }
