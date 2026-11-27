package com.example.testagenticaisteup.core.network

import com.example.testagenticaisteup.core.common.result.AppResult
import com.example.testagenticaisteup.core.common.result.DataError
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import kotlin.coroutines.cancellation.CancellationException

/** Runs a network call and maps every failure to [DataError.Network]. Always rethrows [CancellationException]. */
@Suppress("TooGenericExceptionCaught")
suspend inline fun <T> safeApiCall(crossinline call: suspend () -> T): AppResult<T, DataError.Network> =
    try {
        AppResult.Success(call())
    } catch (e: CancellationException) {
        throw e
    } catch (e: HttpException) {
        AppResult.Failure(e.code().toNetworkError())
    } catch (e: UnknownHostException) {
        AppResult.Failure(DataError.Network.NO_INTERNET)
    } catch (e: SocketTimeoutException) {
        AppResult.Failure(DataError.Network.REQUEST_TIMEOUT)
    } catch (e: SerializationException) {
        AppResult.Failure(DataError.Network.SERIALIZATION)
    } catch (e: IOException) {
        AppResult.Failure(DataError.Network.NO_INTERNET)
    } catch (e: Exception) {
        AppResult.Failure(DataError.Network.UNKNOWN)
    }

@Suppress("MagicNumber")
fun Int.toNetworkError(): DataError.Network =
    when (this) {
        401 -> DataError.Network.UNAUTHORIZED
        403 -> DataError.Network.FORBIDDEN
        404 -> DataError.Network.NOT_FOUND
        408 -> DataError.Network.REQUEST_TIMEOUT
        409 -> DataError.Network.CONFLICT
        429 -> DataError.Network.TOO_MANY_REQUESTS
        in 500..599 -> DataError.Network.SERVER
        else -> DataError.Network.UNKNOWN
    }
