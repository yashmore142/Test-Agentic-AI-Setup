package com.example.testagenticaisteup.core.testing.data

import com.example.testagenticaisteup.core.model.User

/** Test data builders — override only what the test cares about. */
fun testUser(
    id: String = "user-1",
    name: String = "Jane Doe",
    email: String = "jane@example.com",
    avatarUrl: String? = null,
) = User(id = id, name = name, email = email, avatarUrl = avatarUrl)
