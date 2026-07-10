package com.example.starterapp.data.repository

import com.example.starterapp.data.remote.ApiService
import com.example.starterapp.data.remote.dto.toUser
import com.example.starterapp.domain.model.User
import com.example.starterapp.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: ApiService
) : UserRepository {
    override suspend fun getUsers(): List<User> {
        return api.getUsers().map { it.toUser() }
    }
}
