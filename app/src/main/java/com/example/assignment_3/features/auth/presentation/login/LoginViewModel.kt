package com.example.assignment_3.features.auth.presentation.login

import androidx.lifecycle.viewModelScope
import com.example.assignment_3.core.base.BaseViewModel
import com.example.assignment_3.core.base.Resources
import com.example.assignment_3.core.base.Status
import com.example.assignment_3.core.network.Results
import com.example.assignment_3.core.utils.isValidEmail
import com.example.assignment_3.core.utils.isValidPassword
import com.example.assignment_3.features.auth.domain.use_case.LoginUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUserUseCase: LoginUserUseCase
) : BaseViewModel<LoginState, LoginActions, LoginUIEvents>() {

    override fun createState(): LoginState = LoginState()

    override fun doAction(action: LoginActions) {
        when (action) {
            is LoginActions.ChangeEmailAction -> updateEmail(action.email)
            is LoginActions.ChangePasswordAction -> updatePassword(action.password)
            LoginActions.ChangePasswordVisibilityAction -> togglePasswordVisibility()
            LoginActions.LoginUserAction -> loginUser()
            LoginActions.NavigateToRegisterAction -> emitEvent(LoginUIEvents.NavigateToRegisterEvent)
        }
    }

    private fun updateEmail(email: String) {
        val emailError = if (!email.isValidEmail()) "Invalid email address" else null
        state.update { it.copy(email = email, emailError = emailError) }
    }

    private fun updatePassword(password: String) {
        val passwordError = if (!password.isValidPassword()) "Password must be at least 6 characters" else null
        state.update { it.copy(password = password, passwordError = passwordError) }
    }

    private fun togglePasswordVisibility() {
        state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    private fun loginUser() {
        val current = state.value
        if (current.user.status == Status.LOADING) return

        val emailError = if (!current.email.isValidEmail()) "Invalid email address" else null
        val passwordError = if (!current.password.isValidPassword()) "Password must be at least 6 characters" else null

        if (emailError != null || passwordError != null) {
            state.update { it.copy(emailError = emailError, passwordError = passwordError) }
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            state.update { it.copy(user = Resources.Loading()) }
            when (val result = loginUserUseCase(current.email, current.password)) {
                is Results.Fail -> {
                    state.update { it.copy(user = Resources.Error(result.error)) }
                    emitEvent(LoginUIEvents.ShowErrorMessage(result.error))
                }

                is Results.Success -> {
                    state.update { it.copy(user = Resources.Success(result.data)) }
                    emitEvent(LoginUIEvents.NavigateToWishlistEvent)
                }
            }
        }
    }
}
