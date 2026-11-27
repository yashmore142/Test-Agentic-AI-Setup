package com.example.testagenticaisteup.core.database.util

import android.database.sqlite.SQLiteException
import android.database.sqlite.SQLiteFullException
import com.example.testagenticaisteup.core.common.result.AppResult
import com.example.testagenticaisteup.core.common.result.DataError
import kotlin.coroutines.cancellation.CancellationException

/** Runs a database call and maps failures to [DataError.Local]. Always rethrows [CancellationException]. */
suspend inline fun <T> safeDbCall(crossinline call: suspend () -> T): AppResult<T, DataError.Local> =
    try {
        AppResult.Success(call())
    } catch (e: CancellationException) {
        throw e
    } catch (e: SQLiteFullException) {
        AppResult.Failure(DataError.Local.DISK_FULL)
    } catch (e: SQLiteException) {
        AppResult.Failure(DataError.Local.UNKNOWN)
    }
