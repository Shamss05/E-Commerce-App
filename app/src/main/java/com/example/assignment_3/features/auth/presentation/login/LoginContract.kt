package com.example.assignment_3.features.auth.presentation.login

import com.example.assignment_3.core.base.Resources
import com.example.assignment_3.core.network.AppError
import com.example.assignment_3.features.auth.domain.entities.User

data class LoginState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val isPasswordVisible: Boolean = false,
    val user: Resources<User> = Resources.Initial()
)

sealed interface LoginActions {
    data class ChangeEmailAction(val email: String) : LoginActions
    data class ChangePasswordAction(val password: String) : LoginActions
    data object ChangePasswordVisibilityAction : LoginActions
    data object NavigateToRegisterAction : LoginActions
    data object LoginUserAction : LoginActions
}

sealed interface LoginUIEvents {
    data object NavigateToRegisterEvent : LoginUIEvents
    data object NavigateToWishlistEvent : LoginUIEvents
    data class ShowErrorMessage(val error: AppError) : LoginUIEvents
}
