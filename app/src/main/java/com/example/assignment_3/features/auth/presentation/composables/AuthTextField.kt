package com.example.assignment_3.features.auth.presentation.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.example.assignment_3.core.composables.VerticalSpacing
import com.example.assignment_3.core.theme.AppColors
import com.example.assignment_3.core.theme.AppTheme
import com.example.assignment_3.core.theme.AppTypo

@Composable
fun AuthTextField(
    label: String,
    hint: String,
    value: String,
    onChange: (String) -> Unit,
    error: String? = null,
    password: Boolean = false,
    contentVisible: Boolean = true,
    onSuffixIconPress: (() -> Unit)? = null
) {
    Column {
        Text(
            text = label,
            style = AppTypo().bodyLarge.copy(color = AppColors.WHITE)
        )
        8.VerticalSpacing()
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = value,
            onValueChange = onChange,
            singleLine = true,
            placeholder = { Text(hint) },
            isError = error != null,
            trailingIcon = if (password) {
                {
                    Icon(
                        imageVector = if (contentVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = null,
                        modifier = Modifier.clickable { onSuffixIconPress?.invoke() }
                    )
                }
            } else null,
            visualTransformation = if (!password || contentVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            keyboardOptions = KeyboardOptions.Default,
            shape = AppTheme.shapes.large,
            colors = TextFieldColors(
                focusedTextColor = AppColors.TEXT,
                unfocusedTextColor = AppColors.TEXT,
                disabledTextColor = AppColors.TEXT.copy(alpha = 0.5f),
                errorTextColor = AppColors.ERROR,
                focusedContainerColor = AppColors.WHITE,
                unfocusedContainerColor = AppColors.WHITE,
                disabledContainerColor = AppColors.WHITE,
                errorContainerColor = AppColors.WHITE,
                cursorColor = AppColors.MAIN,
                errorCursorColor = AppColors.ERROR,
                textSelectionColors = TextSelectionColors(
                    handleColor = AppColors.MAIN,
                    backgroundColor = AppColors.MAIN.copy(alpha = 0.4f)
                ),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                errorIndicatorColor = AppColors.ERROR,
                focusedLeadingIconColor = AppColors.MAIN,
                unfocusedLeadingIconColor = AppColors.MAIN,
                disabledLeadingIconColor = AppColors.MAIN.copy(alpha = 0.5f),
                errorLeadingIconColor = AppColors.ERROR,
                focusedTrailingIconColor = AppColors.MAIN,
                unfocusedTrailingIconColor = AppColors.MAIN,
                disabledTrailingIconColor = AppColors.MAIN.copy(alpha = 0.5f),
                errorTrailingIconColor = AppColors.ERROR,
                focusedLabelColor = AppColors.MAIN,
                unfocusedLabelColor = AppColors.TEXT.copy(alpha = 0.7f),
                disabledLabelColor = AppColors.TEXT.copy(alpha = 0.5f),
                errorLabelColor = AppColors.ERROR,
                focusedPlaceholderColor = AppColors.TEXT.copy(alpha = 0.6f),
                unfocusedPlaceholderColor = AppColors.TEXT.copy(alpha = 0.6f),
                disabledPlaceholderColor = AppColors.TEXT.copy(alpha = 0.4f),
                errorPlaceholderColor = AppColors.ERROR.copy(alpha = 0.6f),
                focusedSupportingTextColor = AppColors.WHITE,
                unfocusedSupportingTextColor = AppColors.WHITE,
                disabledSupportingTextColor = AppColors.WHITE.copy(alpha = 0.5f),
                errorSupportingTextColor = AppColors.ERROR_CONTAINER,
                focusedPrefixColor = AppColors.TEXT,
                unfocusedPrefixColor = AppColors.TEXT,
                disabledPrefixColor = AppColors.TEXT.copy(alpha = 0.5f),
                errorPrefixColor = AppColors.ERROR,
                focusedSuffixColor = AppColors.TEXT,
                unfocusedSuffixColor = AppColors.TEXT,
                disabledSuffixColor = AppColors.TEXT.copy(alpha = 0.5f),
                errorSuffixColor = AppColors.ERROR
            ),
            supportingText = {
                if (error != null) {
                    Text(
                        text = error,
                        style = AppTypo().bodySmall.copy(color = AppColors.ERROR_CONTAINER)
                    )
                }
            }
        )
    }
}
