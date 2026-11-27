package com.example.testagenticaisteup.feature.home.data.mapper

import com.example.testagenticaisteup.feature.home.data.remote.dto.ArticleDto
import com.example.testagenticaisteup.feature.home.domain.model.Article

internal fun ArticleDto.toDomain() =
    Article(
        id = id,
        title = title.trim(),
        summary = summary.trim(),
        author = author?.takeIf { it.isNotBlank() }.orEmpty(),
        imageUrl = imageUrl?.takeIf { it.isNotBlank() },
        publishedAtEpochMillis = publishedAtEpochMillis,
    )
