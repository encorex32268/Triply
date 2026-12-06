package com.lihan.triply.feature.auth.presentation.register

sealed interface RegisterEvent {
    data class RegisterSuccess(val email: String) : RegisterEvent
}
