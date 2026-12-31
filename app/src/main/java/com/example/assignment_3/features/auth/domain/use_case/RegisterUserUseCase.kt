package com.example.assignment_3.features.auth.domain.use_case

import com.example.assignment_3.features.auth.domain.repo.AuthRepo
import javax.inject.Inject

class RegisterUserUseCase @Inject constructor(
    private val repo: AuthRepo
) {
    suspend operator fun invoke(
        name: String,
        email: String,
        phone: String,
        password: String
    ) = repo.registerUser(email = email, password = password, name = name, phone = phone)
}
