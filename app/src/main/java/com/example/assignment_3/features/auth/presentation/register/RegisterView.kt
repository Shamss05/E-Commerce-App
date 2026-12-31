package com.example.assignment_3.features.auth.presentation.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.assignment_3.R
import com.example.assignment_3.core.base.Status
import com.example.assignment_3.core.composables.VerticalSpacing
import com.example.assignment_3.core.theme.AppColors
import com.example.assignment_3.core.theme.AppTheme
import com.example.assignment_3.core.theme.AppTypo
import com.example.assignment_3.features.auth.presentation.composables.AuthTextField

@Composable
fun RegisterView(
    onLoginNav: () -> Unit,
    onRegisterSuccess: () -> Unit,
    viewModel: RegisterViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val state by viewModel.stateFlow.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.uiEvents.collect { event ->
            when (event) {
                RegisterUIEvents.NavigateToLoginEvent -> onLoginNav()
                RegisterUIEvents.NavigateToWishlistEvent -> onRegisterSuccess()
                is RegisterUIEvents.ShowErrorMessage -> {
                    snackbarHostState.currentSnackbarData?.dismiss()
                    snackbarHostState.showSnackbar(message = event.error.message)
                }
            }
        }
    }

    Scaffold(
        containerColor = AppColors.MAIN,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
        ) {
            16.VerticalSpacing()
            Image(
                painter = painterResource(R.drawable.img_route_logo),
                contentDescription = null,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            24.VerticalSpacing()
            AuthTextField(
                label = "Full Name",
                hint = "Enter your full name",
                error = state.nameError,
                value = state.name,
                onChange = { viewModel.doAction(RegisterActions.ChangeNameAction(it)) }
            )
            AuthTextField(
                label = "Mobile Number",
                hint = "Enter your mobile number",
                error = state.phoneError,
                value = state.phone,
                onChange = { viewModel.doAction(RegisterActions.ChangePhoneAction(it)) }
            )
            AuthTextField(
                label = "Email",
                hint = "Enter your email",
                error = state.emailError,
                value = state.email,
                onChange = { viewModel.doAction(RegisterActions.ChangeEmailAction(it)) }
            )
            AuthTextField(
                label = "Password",
                hint = "Enter your password",
                error = state.passwordError,
                value = state.password,
                password = true,
                contentVisible = state.isPasswordVisible,
                onChange = { viewModel.doAction(RegisterActions.ChangePasswordAction(it)) },
                onSuffixIconPress = { viewModel.doAction(RegisterActions.ChangePasswordVisibilityAction) }
            )
            24.VerticalSpacing()
            Button(
                onClick = { viewModel.doAction(RegisterActions.RegisterUserAction) },
                enabled = state.user.status != Status.LOADING,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = AppTheme.shapes.large,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.WHITE,
                    contentColor = AppColors.MAIN,
                    disabledContainerColor = AppColors.WHITE.copy(alpha = 0.7f),
                    disabledContentColor = AppColors.MAIN
                )
            ) {
                if (state.user.status == Status.LOADING) {
                    CircularProgressIndicator(
                        color = AppColors.MAIN,
                        strokeWidth = 2.5.dp,
                        modifier = Modifier.size(24.dp)
                    )
                } else {
                    Text(text = "Sign Up", style = AppTypo().headlineSmall)
                }
            }
            20.VerticalSpacing()
            Text(
                text = "Already have an account? Login",
                style = AppTypo().bodyLarge.copy(color = AppColors.WHITE),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.doAction(RegisterActions.NavigateToLoginAction) }
            )
            16.VerticalSpacing()
        }
    }
}
