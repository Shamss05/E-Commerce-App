package com.example.assignment_3.features.auth.domain.use_case

import com.example.assignment_3.features.auth.domain.repo.AuthRepo
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(
    private val repo: AuthRepo
) {
    suspend operator fun invoke(email: String, password: String) =
        repo.loginUser(email, password)
}
