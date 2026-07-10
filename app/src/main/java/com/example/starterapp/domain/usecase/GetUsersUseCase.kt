package com.example.starterapp.domain.usecase

import com.example.starterapp.domain.model.User
import com.example.starterapp.domain.repository.UserRepository
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend operator fun invoke(): List<User> {
        return repository.getUsers()
    }


}
