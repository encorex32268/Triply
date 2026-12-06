package com.lihan.triply.feature.auth.presentation.login

sealed interface LoginEvent {
    data class LoginSuccess(val email: String) : LoginEvent
}
