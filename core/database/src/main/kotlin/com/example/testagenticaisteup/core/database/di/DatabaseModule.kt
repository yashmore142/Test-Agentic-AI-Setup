package com.example.testagenticaisteup.core.database.di

import android.content.Context
import androidx.room.Room
import com.example.testagenticaisteup.core.database.TestAgenticAISteupDatabase
import com.example.testagenticaisteup.core.database.dao.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context,
    ): TestAgenticAISteupDatabase =
        Room.databaseBuilder(context, TestAgenticAISteupDatabase::class.java, TestAgenticAISteupDatabase.NAME).build()

    @Provides
    fun provideUserDao(database: TestAgenticAISteupDatabase): UserDao = database.userDao()
}
