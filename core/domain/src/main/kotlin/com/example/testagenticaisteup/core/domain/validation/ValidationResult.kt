package com.example.testagenticaisteup.core.domain.validation

import com.example.testagenticaisteup.core.common.result.AppError

/** Outcome of validating user input. Map [Invalid.error] to a `UiText` in the ViewModel. */
sealed interface ValidationResult<out E : ValidationError> {
    data object Valid : ValidationResult<Nothing>

    data class Invalid<out E : ValidationError>(val error: E) : ValidationResult<E>
}

interface ValidationError : AppError

enum class EmailValidationError : ValidationError {
    BLANK,
    INVALID_FORMAT,
}
