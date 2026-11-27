package com.example.testagenticaisteup.core.common.result

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class AppResultTest {

    @Test
    fun `given success when map then transforms data`() {
        val result: AppResult<Int, DataError> = AppResult.Success(2)

        assertThat(result.map { it * 2 }).isEqualTo(AppResult.Success(4))
    }

    @Test
    fun `given failure when map then keeps error`() {
        val result: AppResult<Int, DataError> = AppResult.Failure(DataError.Network.SERVER)

        assertThat(result.map { it * 2 }).isEqualTo(AppResult.Failure(DataError.Network.SERVER))
    }

    @Test
    fun `given success when onSuccess and onFailure then only success action runs`() {
        var success: Int? = null
        var failure: DataError? = null

        AppResult.Success(1).onSuccess { success = it }.onFailure { failure = it }

        assertThat(success).isEqualTo(1)
        assertThat(failure).isNull()
    }

    @Test
    fun `given failure when onFailure then error action runs`() {
        var failure: DataError? = null

        val result: AppResult<Int, DataError> = AppResult.Failure(DataError.Local.DISK_FULL)
        result.onFailure { failure = it }

        assertThat(failure).isEqualTo(DataError.Local.DISK_FULL)
    }

    @Test
    fun `given success when asEmptyResult then data is Unit`() {
        assertThat(AppResult.Success("x").asEmptyResult<String, DataError>()).isEqualTo(AppResult.Success(Unit))
    }
}
