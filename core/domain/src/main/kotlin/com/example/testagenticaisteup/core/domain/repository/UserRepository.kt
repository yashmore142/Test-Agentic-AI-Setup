package com.example.testagenticaisteup.core.domain.repository

import com.example.testagenticaisteup.core.common.result.DataError
import com.example.testagenticaisteup.core.common.result.EmptyResult
import com.example.testagenticaisteup.core.model.User
import kotlinx.coroutines.flow.Flow

/** Source of truth for the signed-in user (offline-first, backed by the local database). */
interface UserRepository {
    fun observeCurrentUser(): Flow<User?>

    suspend fun saveUser(user: User): EmptyResult<DataError.Local>

    suspend fun clear(): EmptyResult<DataError.Local>
}
