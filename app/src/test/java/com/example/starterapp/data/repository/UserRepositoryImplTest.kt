package com.example.starterapp.data.repository

import com.example.starterapp.data.remote.ApiService
import com.example.starterapp.data.remote.dto.UserDto
import com.example.starterapp.domain.model.User
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

class UserRepositoryImplTest {

    @Mock
    private lateinit var apiService: ApiService

    private lateinit var userRepository: UserRepositoryImpl

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        userRepository = UserRepositoryImpl(apiService)
    }

    @Test
    fun `getUsers should return list of users when api call is successful`() = runTest {
        // Given
        val userDtos = listOf(
            UserDto(1, "John Doe", "johndoe", "john@example.com", "123456789", "website.com"),
            UserDto(2, "Jane Doe", "janedoe", "jane@example.com", "987654321", "another.com")
        )
        val expectedUsers = listOf(
            User(1, "John Doe", "john@example.com"),
            User(2, "Jane Doe", "jane@example.com")
        )
        `when`(apiService.getUsers()).thenReturn(userDtos)

        // When
        val result = userRepository.getUsers()

        // Then
        assertEquals(expectedUsers, result)
    }

    @Test(expected = Exception::class)
    fun `getUsers should throw exception when api call fails`() = runTest {
        // Given
        `when`(apiService.getUsers()).thenThrow(RuntimeException("API Error"))

        // When
        userRepository.getUsers()
    }
}
