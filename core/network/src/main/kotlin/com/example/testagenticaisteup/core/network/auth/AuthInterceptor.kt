package com.example.testagenticaisteup.core.network.auth

import com.example.testagenticaisteup.core.security.token.TokenStorage
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

/** Adds the bearer token. Runs on an OkHttp thread, never main, so `runBlocking` is acceptable here. */
internal class AuthInterceptor
    @Inject
    constructor(
        private val tokenStorage: TokenStorage,
    ) : Interceptor {
        override fun intercept(chain: Interceptor.Chain): Response {
            val token = runBlocking { tokenStorage.get()?.accessToken }
            val request =
                chain.request().newBuilder()
                    .apply { if (token != null) header(HEADER_AUTHORIZATION, "$BEARER_PREFIX$token") }
                    .build()
            return chain.proceed(request)
        }
    }

internal const val HEADER_AUTHORIZATION = "Authorization"
internal const val BEARER_PREFIX = "Bearer "
