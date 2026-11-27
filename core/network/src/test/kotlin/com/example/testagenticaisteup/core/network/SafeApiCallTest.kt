package com.example.testagenticaisteup.core.network

import com.example.testagenticaisteup.core.common.result.AppResult
import com.example.testagenticaisteup.core.common.result.DataError
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.SerializationException
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertThrows
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import kotlin.coroutines.cancellation.CancellationException

class SafeApiCallTest {
    @Test
    fun `given call succeeds then returns success`() =
        runTest {
            assertThat(safeApiCall { 1 }).isEqualTo(AppResult.Success(1))
        }

    @Test
    fun `given exceptions then maps to network errors`() =
        runTest {
            val cases =
                mapOf<Exception, DataError.Network>(
                    httpException(401) to DataError.Network.UNAUTHORIZED,
                    httpException(404) to DataError.Network.NOT_FOUND,
                    httpException(503) to DataError.Network.SERVER,
                    UnknownHostException() to DataError.Network.NO_INTERNET,
                    SocketTimeoutException() to DataError.Network.REQUEST_TIMEOUT,
                    SerializationException("bad") to DataError.Network.SERIALIZATION,
                    IOException() to DataError.Network.NO_INTERNET,
                    IllegalStateException() to DataError.Network.UNKNOWN,
                )
            cases.forEach { (exception, expected) ->
                assertThat(safeApiCall<Unit> { throw exception }).isEqualTo(AppResult.Failure(expected))
            }
        }

    @Test
    fun `given cancellation then rethrows`() {
        assertThrows(CancellationException::class.java) {
            kotlinx.coroutines.runBlocking { safeApiCall<Unit> { throw CancellationException() } }
        }
    }

    @Test
    fun `status codes map to errors`() {
        assertThat(403.toNetworkError()).isEqualTo(DataError.Network.FORBIDDEN)
        assertThat(408.toNetworkError()).isEqualTo(DataError.Network.REQUEST_TIMEOUT)
        assertThat(409.toNetworkError()).isEqualTo(DataError.Network.CONFLICT)
        assertThat(429.toNetworkError()).isEqualTo(DataError.Network.TOO_MANY_REQUESTS)
        assertThat(418.toNetworkError()).isEqualTo(DataError.Network.UNKNOWN)
    }

    private fun httpException(code: Int) = HttpException(Response.error<Unit>(code, "".toResponseBody()))
}
