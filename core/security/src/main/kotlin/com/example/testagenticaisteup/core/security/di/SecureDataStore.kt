package com.example.testagenticaisteup.core.security.di

import javax.inject.Qualifier

/** The dedicated, backup-excluded DataStore holding encrypted auth tokens. */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class SecureDataStore
