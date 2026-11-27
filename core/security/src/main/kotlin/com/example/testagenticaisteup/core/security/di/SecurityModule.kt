package com.example.testagenticaisteup.core.security.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import com.example.testagenticaisteup.core.security.crypto.AndroidKeystoreCipher
import com.example.testagenticaisteup.core.security.crypto.TokenCipher
import com.example.testagenticaisteup.core.security.token.SecureTokenStorage
import com.example.testagenticaisteup.core.security.token.TokenStorage
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/** File name is excluded from backup in app `backup_rules.xml` / `data_extraction_rules.xml`. */
internal const val SECURE_SESSION_FILE = "secure_session"

@Module
@InstallIn(SingletonComponent::class)
internal object SecureDataStoreModule {
    @Provides
    @Singleton
    @SecureDataStore
    fun provideSecureDataStore(
        @ApplicationContext context: Context,
    ): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(produceFile = { context.preferencesDataStoreFile(SECURE_SESSION_FILE) })
}

@Module
@InstallIn(SingletonComponent::class)
internal abstract class SecurityBindsModule {
    @Binds
    @Singleton
    abstract fun bindTokenCipher(impl: AndroidKeystoreCipher): TokenCipher

    @Binds
    @Singleton
    abstract fun bindTokenStorage(impl: SecureTokenStorage): TokenStorage
}
