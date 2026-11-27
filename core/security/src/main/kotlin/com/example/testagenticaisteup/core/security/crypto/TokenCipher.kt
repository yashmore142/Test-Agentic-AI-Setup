package com.example.testagenticaisteup.core.security.crypto

/** Symmetric cipher for small secrets (auth tokens). Implementations must use a random IV per call. */
interface TokenCipher {
    fun encrypt(plain: ByteArray): ByteArray

    fun decrypt(encrypted: ByteArray): ByteArray

    /** Deletes the key — used when it becomes unusable (invalidated, restored to another device). */
    fun reset()
}
