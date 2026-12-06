package com.lihan.triply.feature.auth.presentation.login

import com.lihan.triply.core.presentation.UiText

data class LoginState(
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val error: UiText? = null,
)
