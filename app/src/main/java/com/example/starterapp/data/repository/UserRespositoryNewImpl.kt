package com.example.starterapp.data.repository

import com.example.starterapp.data.remote.ApiService
import com.example.starterapp.data.remote.dto.toUser
import com.example.starterapp.domain.model.User
import com.example.starterapp.domain.repository.UserRespositoryNew
import javax.inject.Inject

class UserRespositoryNewImpl @Inject constructor(
    private val apiService: ApiService
): UserRespositoryNew {
    override suspend fun getUserNew(): List<User> {
        return apiService.getUsersNew().map { it.toUser() }
    }


}