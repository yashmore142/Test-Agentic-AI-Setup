package com.example.testagenticaisteup.feature.home.data.remote

import com.example.testagenticaisteup.feature.home.data.remote.dto.ArticleDto
import retrofit2.http.GET

internal interface ArticleApi {
    @GET("articles")
    suspend fun getArticles(): List<ArticleDto>
}
