package com.example.starterapp.presentation.users

import com.example.starterapp.domain.model.User

sealed interface UserUiState {
    data object Loading : UserUiState
    data class Success(val users: List<User>) : UserUiState
    data class Error(val message: String) : UserUiState
}
