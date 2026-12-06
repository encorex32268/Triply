package com.lihan.triply.feature.auth.presentation.register

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lihan.triply.core.domain.onFailure
import com.lihan.triply.core.domain.onSuccess
import com.lihan.triply.core.presentation.UiText
import com.lihan.triply.core.presentation.toUiText
import com.lihan.triply.feature.auth.domain.repository.AuthRepository
import com.lihan.triply.feature.auth.domain.validation.EmailValidator
import com.lihan.triply.feature.auth.domain.validation.PasswordValidator
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import triply.feature.auth.presentation.generated.resources.Res
import triply.feature.auth.presentation.generated.resources.error_invalid_email
import triply.feature.auth.presentation.generated.resources.error_invalid_password_rules
import triply.feature.auth.presentation.generated.resources.error_passwords_mismatch

class RegisterViewModel(
    private val savedStateHandle: SavedStateHandle,
    private val emailValidator: EmailValidator,
    private val passwordValidator: PasswordValidator,
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val initialEmail: String = savedStateHandle[KEY_EMAIL] ?: ""

    private val _state = MutableStateFlow(
        RegisterState(
            email = initialEmail,
            isEmailValid = emailValidator.isValid(initialEmail),
        ),
    )
    val state = _state.asStateFlow()

    private val _events = Channel<RegisterEvent>()
    val events = _events.receiveAsFlow()

    fun onAction(action: RegisterAction) {
        when (action) {
            is RegisterAction.OnEmailChange -> {
                savedStateHandle[KEY_EMAIL] = action.email
                _state.update {
                    it.copy(
                        email = action.email,
                        isEmailValid = emailValidator.isValid(action.email),
                        error = null,
                    )
                }
            }
            is RegisterAction.OnPasswordChange -> {
                _state.update {
                    it.copy(
                        password = action.password,
                        passwordValidation = passwordValidator.validate(action.password),
                        passwordsMatch = it.confirmPassword.isNotEmpty() && action.password == it.confirmPassword,
                        error = null,
                    )
                }
            }
            is RegisterAction.OnConfirmPasswordChange -> {
                _state.update {
                    it.copy(
                        confirmPassword = action.confirmPassword,
                        passwordsMatch = action.confirmPassword.isNotEmpty() && it.password == action.confirmPassword,
                        error = null,
                    )
                }
            }
            RegisterAction.OnTogglePasswordVisibility -> {
                _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            }
            RegisterAction.OnToggleConfirmPasswordVisibility -> {
                _state.update { it.copy(isConfirmPasswordVisible = !it.isConfirmPasswordVisible) }
            }
            RegisterAction.OnRegisterClick -> submitRegister()
        }
    }

    private fun submitRegister() {
        val current = _state.value
        if (current.isLoading) return

        val trimmedEmail = current.email.trim()
        if (!emailValidator.isValid(trimmedEmail)) {
            _state.update { it.copy(error = UiText.Resource(Res.string.error_invalid_email)) }
            return
        }
        if (!current.passwordValidation.isValid) {
            _state.update { it.copy(error = UiText.Resource(Res.string.error_invalid_password_rules)) }
            return
        }
        if (!current.passwordsMatch) {
            _state.update { it.copy(error = UiText.Resource(Res.string.error_passwords_mismatch)) }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            authRepository.register(
                email = trimmedEmail,
                password = current.password,
                confirmPassword = current.confirmPassword,
            )
                .onSuccess { tokens ->
                    _state.update { it.copy(isLoading = false) }
                    _events.send(RegisterEvent.RegisterSuccess(tokens.email))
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
        const val KEY_EMAIL = "register_email"
    }
}
