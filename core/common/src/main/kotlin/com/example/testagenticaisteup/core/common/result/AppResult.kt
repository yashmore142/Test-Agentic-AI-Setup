package com.example.testagenticaisteup.core.common.result

/** Result of a one-shot operation: either [Success] with data or [Failure] with a typed [AppError]. */
sealed interface AppResult<out D, out E : AppError> {
    data class Success<out D>(val data: D) : AppResult<D, Nothing>

    data class Failure<out E : AppError>(val error: E) : AppResult<Nothing, E>
}

/** Marker for typed, domain-level errors. */
interface AppError

typealias EmptyResult<E> = AppResult<Unit, E>

inline fun <T, E : AppError, R> AppResult<T, E>.map(transform: (T) -> R): AppResult<R, E> =
    when (this) {
        is AppResult.Success -> AppResult.Success(transform(data))
        is AppResult.Failure -> this
    }

inline fun <T, E : AppError> AppResult<T, E>.onSuccess(action: (T) -> Unit): AppResult<T, E> =
    apply {
        if (this is AppResult.Success) action(data)
    }

inline fun <T, E : AppError> AppResult<T, E>.onFailure(action: (E) -> Unit): AppResult<T, E> =
    apply {
        if (this is AppResult.Failure) action(error)
    }

fun <T, E : AppError> AppResult<T, E>.asEmptyResult(): EmptyResult<E> = map { }
