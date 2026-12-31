package com.example.assignment_3.features.auth.data.datasource.api

import com.example.assignment_3.features.auth.data.models.AuthResponseDto
import com.example.assignment_3.features.auth.data.models.LoginRequestDto
import com.example.assignment_3.features.auth.data.models.RegisterRequestDto
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiClient {
    @POST("/api/v1/auth/signin")
    suspend fun loginUser(@Body request: LoginRequestDto): AuthResponseDto

    @POST("/api/v1/auth/signup")
    suspend fun registerUser(@Body request: RegisterRequestDto): AuthResponseDto
}
