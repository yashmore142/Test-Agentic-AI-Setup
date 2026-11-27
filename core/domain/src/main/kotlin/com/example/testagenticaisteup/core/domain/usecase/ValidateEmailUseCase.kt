package com.example.testagenticaisteup.core.domain.usecase

import com.example.testagenticaisteup.core.domain.validation.EmailValidationError
import com.example.testagenticaisteup.core.domain.validation.ValidationResult
import javax.inject.Inject

/** Pure-Kotlin email validation (no `android.util.Patterns`, so it runs in JVM tests). */
class ValidateEmailUseCase
    @Inject
    constructor() {
        operator fun invoke(email: String): ValidationResult<EmailValidationError> {
            val trimmed = email.trim()
            return when {
                trimmed.isEmpty() -> ValidationResult.Invalid(EmailValidationError.BLANK)
                !EMAIL_REGEX.matches(trimmed) -> ValidationResult.Invalid(EmailValidationError.INVALID_FORMAT)
                else -> ValidationResult.Valid
            }
        }

        private companion object {
            val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.%-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$")
        }
    }
