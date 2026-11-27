package com.example.testagenticaisteup.core.common.result

/** Errors produced by the data layer. Mapped to user-facing text in `core:ui` (`DataError.asUiText()`). */
sealed interface DataError : AppError {
    enum class Network : DataError {
        NO_INTERNET,
        REQUEST_TIMEOUT,
        UNAUTHORIZED,
        FORBIDDEN,
        NOT_FOUND,
        CONFLICT,
        TOO_MANY_REQUESTS,
        SERVER,
        SERIALIZATION,
        UNKNOWN,
    }

    enum class Local : DataError {
        DISK_FULL,
        NOT_FOUND,
        UNKNOWN,
    }
}
