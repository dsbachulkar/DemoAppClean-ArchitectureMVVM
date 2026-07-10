package com.example.starterapp.data.remote.dto

import com.example.starterapp.domain.model.User
import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("username")
    val username: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("phone")
    val phone: String,
    @SerializedName("website")
    val website: String
)

fun UserDto.toUser(): User {
    return User(
        id = id,
        name = name,
        email = email
    )
}
