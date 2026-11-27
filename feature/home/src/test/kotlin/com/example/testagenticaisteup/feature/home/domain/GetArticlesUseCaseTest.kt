package com.example.testagenticaisteup.feature.home.domain

import app.cash.turbine.test
import com.example.testagenticaisteup.feature.home.FakeArticleRepository
import com.example.testagenticaisteup.feature.home.domain.usecase.GetArticlesUseCase
import com.example.testagenticaisteup.feature.home.domain.usecase.RefreshArticlesUseCase
import com.example.testagenticaisteup.feature.home.testArticle
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Test

class GetArticlesUseCaseTest {
    private val repository = FakeArticleRepository()
    private val getArticles = GetArticlesUseCase(repository)

    @Test
    fun `given unordered articles when observing then sorted newest first`() =
        runTest {
            repository.articles.value =
                listOf(
                    testArticle(id = "old", publishedAtEpochMillis = 1),
                    testArticle(id = "new", publishedAtEpochMillis = 3),
                    testArticle(id = "mid", publishedAtEpochMillis = 2),
                )

            getArticles().test {
                assertThat(awaitItem().map { it.id }).containsExactly("new", "mid", "old").inOrder()
            }
        }

    @Test
    fun `given refresh when invoked then delegates to repository`() =
        runTest {
            RefreshArticlesUseCase(repository)()

            assertThat(repository.refreshCount).isEqualTo(1)
        }
}
