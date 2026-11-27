package com.example.testagenticaisteup.core.model

/** Signed-in user, shared by several features. Pure Kotlin — no Android/serialization annotations. */
data class User(
    val id: String,
    val name: String,
    val email: String,
    val avatarUrl: String? = null,
)
