package com.example.assignment_3.features.auth.presentation.register

import com.example.assignment_3.core.base.Resources
import com.example.assignment_3.core.network.AppError
import com.example.assignment_3.features.auth.domain.entities.User

data class RegisterState(
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val password: String = "",
    val nameError: String? = null,
    val phoneError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val isPasswordVisible: Boolean = false,
    val user: Resources<User> = Resources.Initial()
)

sealed interface RegisterActions {
    data class ChangeNameAction(val name: String) : RegisterActions
    data class ChangePhoneAction(val phone: String) : RegisterActions
    data class ChangeEmailAction(val email: String) : RegisterActions
    data class ChangePasswordAction(val password: String) : RegisterActions
    data object ChangePasswordVisibilityAction : RegisterActions
    data object RegisterUserAction : RegisterActions
    data object NavigateToLoginAction : RegisterActions
}

sealed interface RegisterUIEvents {
    data object NavigateToLoginEvent : RegisterUIEvents
    data object NavigateToWishlistEvent : RegisterUIEvents
    data class ShowErrorMessage(val error: AppError) : RegisterUIEvents
}
