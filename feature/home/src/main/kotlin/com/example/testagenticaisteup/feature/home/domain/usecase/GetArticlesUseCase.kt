package com.example.testagenticaisteup.feature.home.domain.usecase

import com.example.testagenticaisteup.feature.home.domain.model.Article
import com.example.testagenticaisteup.feature.home.domain.repository.ArticleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/** Articles, newest first. */
internal class GetArticlesUseCase
    @Inject
    constructor(
        private val articleRepository: ArticleRepository,
    ) {
        operator fun invoke(): Flow<List<Article>> =
            articleRepository.observeArticles().map { articles ->
                articles.sortedByDescending { it.publishedAtEpochMillis }
            }
    }
