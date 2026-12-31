package com.example.assignment_3.features.auth.data.repo

import com.example.assignment_3.core.network.Results
import com.example.assignment_3.core.network.safeCall
import com.example.assignment_3.features.auth.data.datasource.api.AuthApiClient
import com.example.assignment_3.features.auth.data.datasource.local_datasource.AuthLocalDatasource
import com.example.assignment_3.features.auth.data.mapper.toUser
import com.example.assignment_3.features.auth.data.models.LoginRequestDto
import com.example.assignment_3.features.auth.data.models.RegisterRequestDto
import com.example.assignment_3.features.auth.domain.entities.User
import com.example.assignment_3.features.auth.domain.repo.AuthRepo
import javax.inject.Inject

class AuthRepoImpl @Inject constructor(
    private val authApiClient: AuthApiClient,
    private val authLocalDatasource: AuthLocalDatasource
) : AuthRepo {

    override suspend fun loginUser(email: String, password: String): Results<User> = safeCall {
        val response = authApiClient.loginUser(LoginRequestDto(email.trim(), password))
        response.token?.let { authLocalDatasource.saveToken(it) }
        response.user?.let { authLocalDatasource.saveUser(it) }
        Results.Success(response.toUser())
    }

    override suspend fun registerUser(
        email: String,
        password: String,
        name: String,
        phone: String
    ): Results<User> = safeCall {
        val response = authApiClient.registerUser(
            RegisterRequestDto(
                name = name.trim(),
                email = email.trim(),
                password = password,
                rePassword = password,
                phone = phone.trim()
            )
        )
        response.token?.let { authLocalDatasource.saveToken(it) }
        response.user?.let { authLocalDatasource.saveUser(it) }
        Results.Success(response.toUser())
    }

    override suspend fun getToken(): String? = authLocalDatasource.getToken()

    override suspend fun logout() {
        authLocalDatasource.clearSession()
    }
}
