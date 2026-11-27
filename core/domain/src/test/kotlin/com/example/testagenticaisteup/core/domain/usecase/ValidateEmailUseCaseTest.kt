package com.example.testagenticaisteup.core.domain.usecase

import com.example.testagenticaisteup.core.domain.validation.EmailValidationError
import com.example.testagenticaisteup.core.domain.validation.ValidationResult
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class ValidateEmailUseCaseTest {

    private val validateEmail = ValidateEmailUseCase()

    @Test
    fun `given blank email when validate then blank error`() {
        assertThat(validateEmail("   ")).isEqualTo(ValidationResult.Invalid(EmailValidationError.BLANK))
    }

    @Test
    fun `given malformed email when validate then invalid format`() {
        listOf("a", "a@", "a@b", "@b.com", "a b@c.com").forEach {
            assertThat(validateEmail(it)).isEqualTo(ValidationResult.Invalid(EmailValidationError.INVALID_FORMAT))
        }
    }

    @Test
    fun `given valid email with surrounding spaces when validate then valid`() {
        assertThat(validateEmail(" jane.doe+test@example.co.uk ")).isEqualTo(ValidationResult.Valid)
    }
}
