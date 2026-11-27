package com.example.testagenticaisteup.core.network.auth

import com.example.testagenticaisteup.core.security.token.AuthTokens
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.http.Body
import retrofit2.http.POST

/** Placeholder refresh endpoint — built on the @PublicClient Retrofit to avoid an authenticator loop. */
internal interface AuthRefreshApi {
    @POST("auth/refresh")
    suspend fun refresh(
        @Body body: RefreshRequest,
    ): RefreshResponseDto
}

@Serializable
internal data class RefreshRequest(
    @SerialName("refresh_token") val refreshToken: String,
)

@Serializable
internal data class RefreshResponseDto(
    @SerialName("access_token") val accessToken: String,
    @SerialName("refresh_token") val refreshToken: String,
    @SerialName("expires_at") val expiresAtEpochSec: Long? = null,
)

internal fun RefreshResponseDto.toAuthTokens() =
    AuthTokens(
        accessToken = accessToken,
        refreshToken = refreshToken,
        expiresAtEpochSec = expiresAtEpochSec,
    )
