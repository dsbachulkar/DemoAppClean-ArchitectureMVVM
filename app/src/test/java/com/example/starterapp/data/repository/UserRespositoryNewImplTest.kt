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

class UserRespositoryNewImplTest {

    @Mock
    private lateinit var apiService: ApiService

    private lateinit var userRepository: UserRespositoryNewImpl

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        userRepository = UserRespositoryNewImpl(apiService)
    }

    @Test
    fun `getUserNew should return list of users when api call is successful`() = runTest {
        // Given
        val userDtos = listOf(
            UserDto(1, "John Doe", "johndoe", "john@example.com", "123456789", "website.com")
        )
        val expectedUsers = listOf(
            User(1, "John Doe", "john@example.com")
        )
        `when`(apiService.getUsersNew()).thenReturn(userDtos)

        // When
        val result = userRepository.getUserNew()

        // Then
        assertEquals(expectedUsers, result)
    }
}
