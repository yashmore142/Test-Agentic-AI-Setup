package com.example.testagenticaisteup.core.data.mapper

import com.example.testagenticaisteup.core.database.entity.UserEntity
import com.example.testagenticaisteup.core.testing.data.testUser
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class UserMapperTest {

    @Test
    fun `given entity when toDomain then maps every field`() {
        val entity = UserEntity(id = "1", name = "Jane", email = "jane@example.com", avatarUrl = "https://a/b.png")

        val user = entity.toDomain()

        assertThat(user.id).isEqualTo("1")
        assertThat(user.name).isEqualTo("Jane")
        assertThat(user.email).isEqualTo("jane@example.com")
        assertThat(user.avatarUrl).isEqualTo("https://a/b.png")
    }

    @Test
    fun `given user when round tripped then equal`() {
        val user = testUser()

        assertThat(user.toEntity().toDomain()).isEqualTo(user)
    }
}
