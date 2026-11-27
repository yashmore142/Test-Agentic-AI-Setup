package com.example.testagenticaisteup.core.data.repository

import com.example.testagenticaisteup.core.common.dispatcher.IoDispatcher
import com.example.testagenticaisteup.core.common.result.DataError
import com.example.testagenticaisteup.core.common.result.EmptyResult
import com.example.testagenticaisteup.core.data.mapper.toDomain
import com.example.testagenticaisteup.core.data.mapper.toEntity
import com.example.testagenticaisteup.core.database.dao.UserDao
import com.example.testagenticaisteup.core.database.util.safeDbCall
import com.example.testagenticaisteup.core.domain.repository.UserRepository
import com.example.testagenticaisteup.core.model.User
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

/** Room is the single source of truth for the current user. Main-safe. */
internal class OfflineUserRepository
    @Inject
    constructor(
        private val userDao: UserDao,
        @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    ) : UserRepository {
        override fun observeCurrentUser(): Flow<User?> =
            userDao.observeCurrentUser().map { it?.toDomain() }.flowOn(ioDispatcher)

        override suspend fun saveUser(user: User): EmptyResult<DataError.Local> =
            withContext(ioDispatcher) {
                safeDbCall { userDao.upsert(user.toEntity()) }
            }

        override suspend fun clear(): EmptyResult<DataError.Local> =
            withContext(ioDispatcher) {
                safeDbCall { userDao.deleteAll() }
            }
    }
