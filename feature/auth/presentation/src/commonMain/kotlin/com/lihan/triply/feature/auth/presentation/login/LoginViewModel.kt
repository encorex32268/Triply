package com.lihan.triply.feature.auth.presentation.login

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lihan.triply.core.domain.onFailure
import com.lihan.triply.core.domain.onSuccess
import com.lihan.triply.core.presentation.UiText
import com.lihan.triply.core.presentation.toUiText
import com.lihan.triply.feature.auth.domain.repository.AuthRepository
import com.lihan.triply.feature.auth.domain.validation.EmailValidator
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import triply.feature.auth.presentation.generated.resources.Res
import triply.feature.auth.presentation.generated.resources.error_empty_password
import triply.feature.auth.presentation.generated.resources.error_invalid_email

class LoginViewModel(
    private val savedStateHandle: SavedStateHandle,
    private val emailValidator: EmailValidator,
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(
        LoginState(
            email = savedStateHandle[KEY_EMAIL] ?: "",
        ),
    )
    val state = _state.asStateFlow()

    private val _events = Channel<LoginEvent>()
    val events = _events.receiveAsFlow()

    fun onAction(action: LoginAction) {
        when (action) {
            is LoginAction.OnEmailChange -> {
                savedStateHandle[KEY_EMAIL] = action.email
                _state.update { it.copy(email = action.email, error = null) }
            }
            is LoginAction.OnPasswordChange -> {
                _state.update { it.copy(password = action.password, error = null) }
            }
            LoginAction.OnTogglePasswordVisibility -> {
                _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            }
            LoginAction.OnLoginClick -> submitLogin()
        }
    }

    private fun submitLogin() {
        val current = _state.value
        if (current.isLoading) return

        val trimmedEmail = current.email.trim()
        if (!emailValidator.isValid(trimmedEmail)) {
            _state.update { it.copy(error = UiText.Resource(Res.string.error_invalid_email)) }
            return
        }
        if (current.password.isEmpty()) {
            _state.update { it.copy(error = UiText.Resource(Res.string.error_empty_password)) }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            authRepository.login(email = trimmedEmail, password = current.password)
                .onSuccess { tokens ->
                    _state.update { it.copy(isLoading = false) }
                    _events.send(LoginEvent.LoginSuccess(tokens.email))
                }
                .onFailure { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = error.toUiText(),
                        )
                    }
                }
        }
    }

    private companion object {
        const val KEY_EMAIL = "login_email"
    }
}
