package com.example.testagenticaisteup.core.domain.usecase

import com.example.testagenticaisteup.core.domain.repository.UserRepository
import com.example.testagenticaisteup.core.model.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCurrentUserUseCase
    @Inject
    constructor(
        private val userRepository: UserRepository,
    ) {
        operator fun invoke(): Flow<User?> = userRepository.observeCurrentUser()
    }
