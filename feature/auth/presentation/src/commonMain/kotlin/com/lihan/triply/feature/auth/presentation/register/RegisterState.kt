package com.lihan.triply.feature.auth.presentation.register

import com.lihan.triply.core.presentation.UiText
import com.lihan.triply.feature.auth.domain.validation.PasswordValidationState

data class RegisterState(
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isPasswordVisible: Boolean = false,
    val isConfirmPasswordVisible: Boolean = false,
    val isEmailValid: Boolean = false,
    val passwordValidation: PasswordValidationState = PasswordValidationState(),
    val passwordsMatch: Boolean = false,
    val isLoading: Boolean = false,
    val error: UiText? = null,
) {
    val canSubmit: Boolean
        get() = isEmailValid && passwordValidation.isValid && passwordsMatch && !isLoading
}
