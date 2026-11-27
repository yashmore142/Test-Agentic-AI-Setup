package com.example.testagenticaisteup.feature.home.domain.model

data class Article(
    val id: String,
    val title: String,
    val summary: String,
    val author: String,
    val imageUrl: String?,
    val publishedAtEpochMillis: Long,
)
