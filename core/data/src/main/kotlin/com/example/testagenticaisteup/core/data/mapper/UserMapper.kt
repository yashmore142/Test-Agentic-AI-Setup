package com.example.testagenticaisteup.core.data.mapper

import com.example.testagenticaisteup.core.database.entity.UserEntity
import com.example.testagenticaisteup.core.model.User

internal fun UserEntity.toDomain() = User(id = id, name = name, email = email, avatarUrl = avatarUrl)

internal fun User.toEntity() = UserEntity(id = id, name = name, email = email, avatarUrl = avatarUrl)
