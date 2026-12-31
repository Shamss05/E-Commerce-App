package com.example.assignment_3.features.auth.domain.repo

import com.example.assignment_3.core.network.Results
import com.example.assignment_3.features.auth.domain.entities.User

interface AuthRepo {
    suspend fun loginUser(email: String, password: String): Results<User>
    suspend fun registerUser(email: String, password: String, name: String, phone: String): Results<User>
    suspend fun getToken(): String?
    suspend fun logout()
}
