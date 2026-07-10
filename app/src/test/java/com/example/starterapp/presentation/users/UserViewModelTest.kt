package com.example.starterapp.presentation.users

import com.example.starterapp.domain.model.User
import com.example.starterapp.domain.usecase.GetUsersUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class UserViewModelTest {

    private lateinit var viewModel: UserViewModel
    private val getUsersUseCase: GetUsersUseCase = mock()
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = UserViewModel(getUsersUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `getUsers should emit Success state when use case returns users`() = runTest {
        // Given
        val users = listOf(User(1, "John Doe", "john@example.com"))
        whenever(getUsersUseCase()).thenReturn(users)

        // When
        viewModel.getUsers()
        advanceUntilIdle()

        // Then
        val state = viewModel.uiState.value
        assert(state is UserUiState.Success)
        assertEquals(users, (state as UserUiState.Success).users)
    }

    @Test
    fun `getUsers should emit Error state when use case throws exception`() = runTest {
        // Given
        val errorMessage = "Network Error"
        whenever(getUsersUseCase()).thenThrow(RuntimeException(errorMessage))

        // When
        viewModel.getUsers()
        advanceUntilIdle()

        // Then
        val state = viewModel.uiState.value
        assert(state is UserUiState.Error)
        assertEquals(errorMessage, (state as UserUiState.Error).message)
    }
}
