package com.example.testagenticaisteup.core.data.di

import com.example.testagenticaisteup.core.data.repository.DefaultUserPreferencesRepository
import com.example.testagenticaisteup.core.data.repository.OfflineUserRepository
import com.example.testagenticaisteup.core.domain.repository.UserPreferencesRepository
import com.example.testagenticaisteup.core.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DataModule {
    @Binds
    @Singleton
    abstract fun bindUserRepository(impl: OfflineUserRepository): UserRepository

    @Binds
    @Singleton
    abstract fun bindUserPreferencesRepository(impl: DefaultUserPreferencesRepository): UserPreferencesRepository
}
