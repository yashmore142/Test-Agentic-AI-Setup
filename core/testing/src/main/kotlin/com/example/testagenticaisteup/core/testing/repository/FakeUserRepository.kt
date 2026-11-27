package com.example.testagenticaisteup.core.testing.repository

import com.example.testagenticaisteup.core.common.result.AppResult
import com.example.testagenticaisteup.core.common.result.DataError
import com.example.testagenticaisteup.core.common.result.EmptyResult
import com.example.testagenticaisteup.core.domain.repository.UserRepository
import com.example.testagenticaisteup.core.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeUserRepository(initial: User? = null) : UserRepository {
    private val user = MutableStateFlow(initial)
    var error: DataError.Local? = null

    override fun observeCurrentUser(): Flow<User?> = user

    override suspend fun saveUser(user: User): EmptyResult<DataError.Local> =
        error?.let { AppResult.Failure(it) } ?: AppResult.Success(Unit).also { this.user.value = user }

    override suspend fun clear(): EmptyResult<DataError.Local> =
        error?.let { AppResult.Failure(it) } ?: AppResult.Success(Unit).also { user.value = null }
}
