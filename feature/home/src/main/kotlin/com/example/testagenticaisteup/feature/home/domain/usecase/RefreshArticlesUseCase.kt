package com.example.testagenticaisteup.feature.home.domain.usecase

import com.example.testagenticaisteup.core.common.result.DataError
import com.example.testagenticaisteup.core.common.result.EmptyResult
import com.example.testagenticaisteup.feature.home.domain.repository.ArticleRepository
import javax.inject.Inject

internal class RefreshArticlesUseCase
    @Inject
    constructor(
        private val articleRepository: ArticleRepository,
    ) {
        suspend operator fun invoke(): EmptyResult<DataError> = articleRepository.refresh()
    }
