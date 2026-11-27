package com.example.testagenticaisteup.core.database.util

import android.database.sqlite.SQLiteException
import android.database.sqlite.SQLiteFullException
import com.example.testagenticaisteup.core.common.result.AppResult
import com.example.testagenticaisteup.core.common.result.DataError
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Test

class SafeDbCallTest {
    @Test
    fun `given success then returns data`() =
        runTest {
            assertThat(safeDbCall { "x" }).isEqualTo(AppResult.Success("x"))
        }

    @Test
    fun `given disk full then maps to DISK_FULL`() =
        runTest {
            assertThat(safeDbCall<Unit> { throw SQLiteFullException() })
                .isEqualTo(AppResult.Failure(DataError.Local.DISK_FULL))
        }

    @Test
    fun `given other sqlite error then maps to UNKNOWN`() =
        runTest {
            assertThat(safeDbCall<Unit> { throw SQLiteException() })
                .isEqualTo(AppResult.Failure(DataError.Local.UNKNOWN))
        }
}
