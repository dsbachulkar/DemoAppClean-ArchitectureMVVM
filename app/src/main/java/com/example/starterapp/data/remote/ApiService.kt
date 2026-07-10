package com.example.starterapp.data.remote

import com.example.starterapp.data.remote.dto.UserDto
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<UserDto>


    @GET("users")
    suspend fun getUsersNew(): List<UserDto>
}
