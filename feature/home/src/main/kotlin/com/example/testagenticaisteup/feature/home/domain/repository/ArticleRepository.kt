package com.example.testagenticaisteup.feature.home.domain.repository

import com.example.testagenticaisteup.core.common.result.DataError
import com.example.testagenticaisteup.core.common.result.EmptyResult
import com.example.testagenticaisteup.feature.home.domain.model.Article
import kotlinx.coroutines.flow.Flow

internal interface ArticleRepository {
    fun observeArticles(): Flow<List<Article>>

    suspend fun refresh(): EmptyResult<DataError>
}
