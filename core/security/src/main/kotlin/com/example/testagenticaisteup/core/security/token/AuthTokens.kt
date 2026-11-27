package com.example.testagenticaisteup.core.security.token

import kotlinx.serialization.Serializable

/**
 * Auth tokens. Only ever held inside `core:security` / `core:network` — never in UiState, logs, nav args
 * or analytics. `toString()` is redacted so tokens can't leak through accidental logging.
 */
@Serializable
data class AuthTokens(
    val accessToken: String,
    val refreshToken: String,
    val expiresAtEpochSec: Long? = null,
) {
    override fun toString(): String =
        "AuthTokens(accessToken=██, refreshToken=██, expiresAtEpochSec=$expiresAtEpochSec)"
}
