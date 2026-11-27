package com.example.testagenticaisteup.feature.home

import com.example.testagenticaisteup.core.common.result.AppResult
import com.example.testagenticaisteup.core.common.result.DataError
import com.example.testagenticaisteup.core.common.result.EmptyResult
import com.example.testagenticaisteup.feature.home.domain.model.Article
import com.example.testagenticaisteup.feature.home.domain.repository.ArticleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

internal class FakeArticleRepository : ArticleRepository {
    val articles = MutableStateFlow<List<Article>>(emptyList())

    /** Articles published by the next successful [refresh]. */
    var remoteArticles: List<Article> = listOf(testArticle())

    /** When non-null, [refresh] fails with this error. */
    var refreshError: DataError? = null
    var refreshCount = 0
        private set

    override fun observeArticles(): Flow<List<Article>> = articles

    override suspend fun refresh(): EmptyResult<DataError> {
        refreshCount++
        refreshError?.let { return AppResult.Failure(it) }
        articles.value = remoteArticles
        return AppResult.Success(Unit)
    }
}

internal fun testArticle(
    id: String = "1",
    title: String = "Title $id",
    publishedAtEpochMillis: Long = 0L,
) = Article(
    id = id,
    title = title,
    summary = "Summary $id",
    author = "Author",
    imageUrl = null,
    publishedAtEpochMillis = publishedAtEpochMillis,
)
