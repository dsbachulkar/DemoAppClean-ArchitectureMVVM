package com.example.starterapp.domain.usecase

import com.example.starterapp.domain.model.User
import com.example.starterapp.domain.repository.UserRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

class GetUsersUseCaseTest {

    @Mock
    private lateinit var userRepository: UserRepository

    private lateinit var getUsersUseCase: GetUsersUseCase

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        getUsersUseCase = GetUsersUseCase(userRepository)
    }

    @Test
    fun `invoke should return list of users from repository`() = runTest {
        // Given
        val expectedUsers = listOf(
            User(1, "John Doe", "john@example.com"),
            User(2, "Jane Doe", "jane@example.com")
        )
        `when`(userRepository.getUsers()).thenReturn(expectedUsers)

        // When
        val result = getUsersUseCase()

        // Then
        assertEquals(expectedUsers, result)
    }
}
