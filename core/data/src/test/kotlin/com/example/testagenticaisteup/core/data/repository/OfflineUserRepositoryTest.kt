package com.example.testagenticaisteup.core.data.repository

import android.database.sqlite.SQLiteFullException
import app.cash.turbine.test
import com.example.testagenticaisteup.core.common.result.AppResult
import com.example.testagenticaisteup.core.common.result.DataError
import com.example.testagenticaisteup.core.database.dao.UserDao
import com.example.testagenticaisteup.core.database.entity.UserEntity
import com.example.testagenticaisteup.core.testing.data.testUser
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class OfflineUserRepositoryTest {
    private val dao = FakeUserDao()
    private val repository = OfflineUserRepository(dao, UnconfinedTestDispatcher())

    @Test
    fun `given saved user when observing then emits mapped user`() =
        runTest {
            repository.observeCurrentUser().test {
                assertThat(awaitItem()).isNull()
                assertThat(repository.saveUser(testUser())).isEqualTo(AppResult.Success(Unit))
                assertThat(awaitItem()).isEqualTo(testUser())
                repository.clear()
                assertThat(awaitItem()).isNull()
            }
        }

    @Test
    fun `given disk full when saving then returns DISK_FULL`() =
        runTest {
            dao.failWith = SQLiteFullException()

            assertThat(repository.saveUser(testUser())).isEqualTo(AppResult.Failure(DataError.Local.DISK_FULL))
        }

    private class FakeUserDao : UserDao {
        private val user = MutableStateFlow<UserEntity?>(null)
        var failWith: Exception? = null

        override fun observeCurrentUser() = user.asStateFlow()

        override suspend fun upsert(user: UserEntity) {
            failWith?.let { throw it }
            this.user.value = user
        }

        override suspend fun deleteAll() {
            user.value = null
        }
    }
}
