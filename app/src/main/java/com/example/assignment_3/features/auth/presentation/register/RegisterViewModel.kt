package com.example.assignment_3.features.auth.presentation.register

import androidx.lifecycle.viewModelScope
import com.example.assignment_3.core.base.BaseViewModel
import com.example.assignment_3.core.base.Resources
import com.example.assignment_3.core.base.Status
import com.example.assignment_3.core.network.Results
import com.example.assignment_3.core.utils.isValidEmail
import com.example.assignment_3.core.utils.isValidName
import com.example.assignment_3.core.utils.isValidPassword
import com.example.assignment_3.core.utils.isValidPhone
import com.example.assignment_3.features.auth.domain.use_case.RegisterUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUserUseCase: RegisterUserUseCase
) : BaseViewModel<RegisterState, RegisterActions, RegisterUIEvents>() {

    override fun createState(): RegisterState = RegisterState()

    override fun doAction(action: RegisterActions) {
        when (action) {
            is RegisterActions.ChangeNameAction -> {
                val error = if (!action.name.isValidName()) "Name must be at least 3 characters" else null
                state.update { it.copy(name = action.name, nameError = error) }
            }

            is RegisterActions.ChangePhoneAction -> {
                val error = if (!action.phone.isValidPhone()) "Enter a valid Egyptian phone number" else null
                state.update { it.copy(phone = action.phone, phoneError = error) }
            }

            is RegisterActions.ChangeEmailAction -> {
                val error = if (!action.email.isValidEmail()) "Invalid email address" else null
                state.update { it.copy(email = action.email, emailError = error) }
            }

            is RegisterActions.ChangePasswordAction -> {
                val error = if (!action.password.isValidPassword()) "Password must be at least 6 characters" else null
                state.update { it.copy(password = action.password, passwordError = error) }
            }

            RegisterActions.ChangePasswordVisibilityAction -> {
                state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            }

            RegisterActions.RegisterUserAction -> registerUser()
            RegisterActions.NavigateToLoginAction -> emitEvent(RegisterUIEvents.NavigateToLoginEvent)
        }
    }

    private fun registerUser() {
        val current = state.value
        if (current.user.status == Status.LOADING) return

        val nameError = if (!current.name.isValidName()) "Name must be at least 3 characters" else null
        val phoneError = if (!current.phone.isValidPhone()) "Enter a valid Egyptian phone number" else null
        val emailError = if (!current.email.isValidEmail()) "Invalid email address" else null
        val passwordError = if (!current.password.isValidPassword()) "Password must be at least 6 characters" else null

        if (nameError != null || phoneError != null || emailError != null || passwordError != null) {
            state.update {
                it.copy(
                    nameError = nameError,
                    phoneError = phoneError,
                    emailError = emailError,
                    passwordError = passwordError
                )
            }
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            state.update { it.copy(user = Resources.Loading()) }
            when (
                val result = registerUserUseCase(
                    name = current.name,
                    email = current.email,
                    phone = current.phone,
                    password = current.password
                )
            ) {
                is Results.Fail -> {
                    state.update { it.copy(user = Resources.Error(result.error)) }
                    emitEvent(RegisterUIEvents.ShowErrorMessage(result.error))
                }

                is Results.Success -> {
                    state.update { it.copy(user = Resources.Success(result.data)) }
                    emitEvent(RegisterUIEvents.NavigateToWishlistEvent)
                }
            }
        }
    }
}
