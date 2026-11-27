package com.example.testagenticaisteup.core.testing.security

import com.example.testagenticaisteup.core.security.crypto.TokenCipher
import javax.crypto.AEADBadTagException
import kotlin.experimental.xor

/** Reversible XOR "cipher" for JVM tests. Set [failOnDecrypt] to simulate an invalidated Keystore key. */
class FakeTokenCipher : TokenCipher {
    var failOnDecrypt: Boolean = false
    var resetCount: Int = 0
        private set

    override fun encrypt(plain: ByteArray): ByteArray = plain.xorred()

    override fun decrypt(encrypted: ByteArray): ByteArray {
        if (failOnDecrypt) throw AEADBadTagException("Simulated invalidated key")
        return encrypted.xorred()
    }

    override fun reset() {
        resetCount++
    }

    private fun ByteArray.xorred() = ByteArray(size) { this[it] xor KEY }

    private companion object {
        const val KEY: Byte = 0x5A
    }
}
