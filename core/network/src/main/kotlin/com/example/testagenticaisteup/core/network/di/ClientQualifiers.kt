package com.example.testagenticaisteup.core.network.di

import javax.inject.Qualifier

/** No auth: login, register, token refresh. */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class PublicClient

/** Adds `Authorization: Bearer …` and refreshes on 401. Use for every API that needs a signed-in user. */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AuthenticatedClient
