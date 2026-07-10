package com.example.starterapp.domain.repository

import com.example.starterapp.domain.model.User

interface UserRespositoryNew {
    suspend fun getUserNew():List<User>
}