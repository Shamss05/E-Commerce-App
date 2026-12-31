package com.example.assignment_3.features.auth.data.models

import com.google.gson.annotations.SerializedName

data class LoginRequestDto(
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String
)

data class RegisterRequestDto(
    @SerializedName("name")
    val name: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String,
    @SerializedName("rePassword")
    val rePassword: String,
    @SerializedName("phone")
    val phone: String
)

data class AuthResponseDto(
    @SerializedName("message")
    val message: String?,
    @SerializedName("statusMsg")
    val statusMsg: String?,
    @SerializedName("token")
    val token: String?,
    @SerializedName("user")
    val user: UserDto?
) {
    data class UserDto(
        @SerializedName("email")
        val email: String?,
        @SerializedName("name")
        val name: String?,
        @SerializedName("role")
        val role: String?
    )
}
