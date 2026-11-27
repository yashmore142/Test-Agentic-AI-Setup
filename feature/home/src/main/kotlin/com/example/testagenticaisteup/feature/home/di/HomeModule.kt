package com.example.testagenticaisteup.feature.home.di

import com.example.testagenticaisteup.feature.home.data.remote.ArticleApi
import com.example.testagenticaisteup.feature.home.data.remote.FakeArticleApi
import com.example.testagenticaisteup.feature.home.data.repository.DefaultArticleRepository
import com.example.testagenticaisteup.feature.home.domain.repository.ArticleRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class HomeModule {
    @Binds
    abstract fun bindArticleRepository(impl: DefaultArticleRepository): ArticleRepository

    /**
     * No backend yet → fake API. When the endpoint exists, replace this binding with:
     * ```
     * @Provides @Singleton
     * fun provideArticleApi(@AuthenticatedClient retrofit: Retrofit): ArticleApi = retrofit.create()
     * ```
     */
    @Binds
    abstract fun bindArticleApi(impl: FakeArticleApi): ArticleApi
}
