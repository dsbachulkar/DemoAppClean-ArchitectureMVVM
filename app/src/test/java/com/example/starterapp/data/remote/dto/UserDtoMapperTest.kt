package com.example.starterapp.data.remote.dto

import com.example.starterapp.domain.model.User
import org.junit.Assert.assertEquals
import org.junit.Test

class UserDtoMapperTest {

    @Test
    fun `toUser should correctly map UserDto to User`() {
        // Given
        val userDto = UserDto(
            id = 1,
            name = "John Doe",
            username = "johndoe",
            email = "john@example.com",
            phone = "123456789",
            website = "website.com"
        )

        // When
        val result = userDto.toUser()

        // Then
        val expectedUser = User(
            id = 1,
            name = "John Doe",
            email = "john@example.com"
        )
        assertEquals(expectedUser, result)
    }
}
