package com.example.testagenticaisteup.feature.home.data.repository

import com.example.testagenticaisteup.core.common.dispatcher.IoDispatcher
import com.example.testagenticaisteup.core.common.result.DataError
import com.example.testagenticaisteup.core.common.result.EmptyResult
import com.example.testagenticaisteup.core.common.result.asEmptyResult
import com.example.testagenticaisteup.core.common.result.onSuccess
import com.example.testagenticaisteup.core.network.safeApiCall
import com.example.testagenticaisteup.feature.home.data.mapper.toDomain
import com.example.testagenticaisteup.feature.home.data.remote.ArticleApi
import com.example.testagenticaisteup.feature.home.domain.model.Article
import com.example.testagenticaisteup.feature.home.domain.repository.ArticleRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Network + in-memory cache. Swap the cache for a Room DAO (offline-first) when articles must survive restarts.
 * Main-safe: switches to [ioDispatcher] internally.
 */
@Singleton
internal class DefaultArticleRepository
    @Inject
    constructor(
        private val api: ArticleApi,
        @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    ) : ArticleRepository {
        private val cache = MutableStateFlow<List<Article>>(emptyList())

        override fun observeArticles(): Flow<List<Article>> = cache.asStateFlow()

        override suspend fun refresh(): EmptyResult<DataError> =
            withContext(ioDispatcher) {
                safeApiCall { api.getArticles() }
                    .onSuccess { dtos -> cache.value = dtos.map { it.toDomain() } }
                    .asEmptyResult()
            }
    }
