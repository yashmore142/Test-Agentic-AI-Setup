package com.example.testagenticaisteup.core.security.crypto

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import org.junit.After
import org.junit.Assert.assertThrows
import org.junit.Test
import org.junit.runner.RunWith
import java.security.GeneralSecurityException

/** Runs against the real Android Keystore — requires a device/emulator. */
@RunWith(AndroidJUnit4::class)
class AndroidKeystoreCipherTest {

    private val cipher = AndroidKeystoreCipher()
    private val plain = "access-token-value".encodeToByteArray()

    @After
    fun tearDown() = cipher.reset()

    @Test
    fun encryptThenDecrypt_returnsOriginal() {
        assertThat(cipher.decrypt(cipher.encrypt(plain))).isEqualTo(plain)
    }

    @Test
    fun ciphertext_differsFromPlaintext() {
        assertThat(cipher.encrypt(plain).decodeToString()).doesNotContain("access-token-value")
    }

    @Test
    fun twoEncryptions_differBecauseOfRandomIv() {
        assertThat(cipher.encrypt(plain)).isNotEqualTo(cipher.encrypt(plain))
    }

    @Test
    fun afterReset_decryptingOldCiphertextFails() {
        val encrypted = cipher.encrypt(plain)
        cipher.reset()
        assertThrows(GeneralSecurityException::class.java) { cipher.decrypt(encrypted) }
    }
}
