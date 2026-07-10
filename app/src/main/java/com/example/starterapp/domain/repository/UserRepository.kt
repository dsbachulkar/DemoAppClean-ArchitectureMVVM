package com.example.starterapp.domain.repository

import com.example.starterapp.domain.model.User

interface UserRepository {
    suspend fun getUsers(): List<User>
}
