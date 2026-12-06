package com.lihan.triply.feature.auth.presentation.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusEvent
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lihan.triply.core.designsystem.components.PasswordRuleItem
import com.lihan.triply.core.designsystem.components.TriplyBackButton
import com.lihan.triply.core.designsystem.components.TriplyFeedbackBanner
import com.lihan.triply.core.designsystem.components.TriplyFeedbackType
import com.lihan.triply.core.designsystem.components.TriplyPasswordStrengthIndicator
import com.lihan.triply.core.designsystem.components.TriplyPasswordTextField
import com.lihan.triply.core.designsystem.components.TriplyPrimaryButton
import com.lihan.triply.core.designsystem.components.TriplyTextButton
import com.lihan.triply.core.designsystem.components.TriplyTextField
import com.lihan.triply.core.designsystem.theme.TriplyTheme
import com.lihan.triply.core.presentation.ObserveAsEvents
import com.lihan.triply.core.presentation.UiText
import com.lihan.triply.feature.auth.domain.validation.PasswordValidationState
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import triply.feature.auth.presentation.generated.resources.Res
import triply.feature.auth.presentation.generated.resources.field_confirm_password_label
import triply.feature.auth.presentation.generated.resources.field_confirm_password_placeholder
import triply.feature.auth.presentation.generated.resources.field_email_label
import triply.feature.auth.presentation.generated.resources.field_email_placeholder
import triply.feature.auth.presentation.generated.resources.field_password_label
import triply.feature.auth.presentation.generated.resources.field_set_password_placeholder
import triply.feature.auth.presentation.generated.resources.pw_match_error
import triply.feature.auth.presentation.generated.resources.pw_match_ok
import triply.feature.auth.presentation.generated.resources.pw_rule_digit
import triply.feature.auth.presentation.generated.resources.pw_rule_lowercase
import triply.feature.auth.presentation.generated.resources.pw_rule_min_length
import triply.feature.auth.presentation.generated.resources.pw_rule_uppercase
import triply.feature.auth.presentation.generated.resources.register_action_login
import triply.feature.auth.presentation.generated.resources.register_already_have_account
import triply.feature.auth.presentation.generated.resources.register_cta
import triply.feature.auth.presentation.generated.resources.register_subtitle
import triply.feature.auth.presentation.generated.resources.register_title

@Composable
fun RegisterRoot(
    onNavigateBack: () -> Unit,
    onNavigateToLogin: () -> Unit,
    onRegisterSuccess: (String) -> Unit,
    viewModel: RegisterViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is RegisterEvent.RegisterSuccess -> onRegisterSuccess(event.email)
        }
    }

    RegisterScreen(
        state = state,
        onAction = viewModel::onAction,
        onNavigateBack = onNavigateBack,
        onNavigateToLogin = onNavigateToLogin,
    )
}

@Composable
fun RegisterScreen(
    state: RegisterState,
    onAction: (RegisterAction) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigateToLogin: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()
    val ctaBringIntoViewRequester = remember { BringIntoViewRequester() }
    val scope = rememberCoroutineScope()

    val bringCtaIntoView: () -> Unit = {
        scope.launch {
            ctaBringIntoViewRequester.bringIntoView()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TriplyTheme.colors.canvas)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .imePadding()
            .verticalScroll(scrollState)
            .padding(
                horizontal = TriplyTheme.spacing.formHorizontal,
                vertical = TriplyTheme.spacing.lg,
            ),
    ) {
        TriplyBackButton(
            onClick = onNavigateBack,
            modifier = Modifier.offset(x = (-12).dp),
        )

        Spacer(modifier = Modifier.height(TriplyTheme.spacing.md))

        Text(
            text = stringResource(Res.string.register_title),
            style = MaterialTheme.typography.headlineLarge,
            color = TriplyTheme.colors.inkPrimary,
        )

        Spacer(modifier = Modifier.height(TriplyTheme.spacing.xs))

        Text(
            text = stringResource(Res.string.register_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = TriplyTheme.colors.inkSecondary,
        )

        Spacer(modifier = Modifier.height(TriplyTheme.spacing.xxl))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.md),
        ) {
            TriplyTextField(
                value = state.email,
                onValueChange = { onAction(RegisterAction.OnEmailChange(it)) },
                label = stringResource(Res.string.field_email_label),
                placeholder = stringResource(Res.string.field_email_placeholder),
                enabled = !state.isLoading,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .onFocusEvent { focusState ->
                        if (focusState.isFocused) bringCtaIntoView()
                    },
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.sm),
            ) {
                TriplyPasswordTextField(
                    value = state.password,
                    onValueChange = { onAction(RegisterAction.OnPasswordChange(it)) },
                    isPasswordVisible = state.isPasswordVisible,
                    onTogglePasswordVisibility = { onAction(RegisterAction.OnTogglePasswordVisibility) },
                    label = stringResource(Res.string.field_password_label),
                    placeholder = stringResource(Res.string.field_set_password_placeholder),
                    enabled = !state.isLoading,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Next,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .onFocusEvent { focusState ->
                            if (focusState.isFocused) bringCtaIntoView()
                        },
                )

                TriplyPasswordStrengthIndicator(
                    rules = listOf(
                        PasswordRuleItem(
                            label = stringResource(Res.string.pw_rule_min_length),
                            isMet = state.passwordValidation.hasMinLength,
                        ),
                        PasswordRuleItem(
                            label = stringResource(Res.string.pw_rule_uppercase),
                            isMet = state.passwordValidation.hasUppercase,
                        ),
                        PasswordRuleItem(
                            label = stringResource(Res.string.pw_rule_lowercase),
                            isMet = state.passwordValidation.hasLowercase,
                        ),
                        PasswordRuleItem(
                            label = stringResource(Res.string.pw_rule_digit),
                            isMet = state.passwordValidation.hasDigit,
                        ),
                    ),
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.xs),
            ) {
                TriplyPasswordTextField(
                    value = state.confirmPassword,
                    onValueChange = { onAction(RegisterAction.OnConfirmPasswordChange(it)) },
                    isPasswordVisible = state.isConfirmPasswordVisible,
                    onTogglePasswordVisibility = { onAction(RegisterAction.OnToggleConfirmPasswordVisibility) },
                    label = stringResource(Res.string.field_confirm_password_label),
                    placeholder = stringResource(Res.string.field_confirm_password_placeholder),
                    enabled = !state.isLoading,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done,
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            focusManager.clearFocus()
                            if (state.canSubmit) {
                                onAction(RegisterAction.OnRegisterClick)
                            }
                        },
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .onFocusEvent { focusState ->
                            if (focusState.isFocused) bringCtaIntoView()
                        },
                )

                if (state.confirmPassword.isNotEmpty()) {
                    Text(
                        text = stringResource(
                            if (state.passwordsMatch) Res.string.pw_match_ok
                            else Res.string.pw_match_error
                        ),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (state.passwordsMatch) TriplyTheme.colors.success else TriplyTheme.colors.danger,
                    )
                }
            }

            if (state.error != null) {
                TriplyFeedbackBanner(
                    message = state.error.asString(),
                    type = TriplyFeedbackType.Error,
                )
            }

            Spacer(modifier = Modifier.height(TriplyTheme.spacing.xs))

            TriplyPrimaryButton(
                text = stringResource(Res.string.register_cta),
                onClick = {
                    focusManager.clearFocus()
                    onAction(RegisterAction.OnRegisterClick)
                },
                enabled = state.canSubmit,
                isLoading = state.isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .bringIntoViewRequester(ctaBringIntoViewRequester),
            )
        }

        Spacer(modifier = Modifier.weight(1f, fill = true))
        Spacer(modifier = Modifier.height(TriplyTheme.spacing.xl))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Res.string.register_already_have_account),
                style = MaterialTheme.typography.labelMedium,
                color = TriplyTheme.colors.inkSecondary,
            )
            TriplyTextButton(
                text = stringResource(Res.string.register_action_login),
                onClick = onNavigateToLogin,
                emphasized = true,
            )
        }
    }
}

@Preview(name = "RegisterScreen - Empty Dark")
@Composable
private fun RegisterScreenEmptyDarkPreview() {
    TriplyTheme(darkTheme = true) {
        RegisterScreen(
            state = RegisterState(),
            onAction = {},
            onNavigateBack = {},
            onNavigateToLogin = {},
        )
    }
}

@Preview(name = "RegisterScreen - Partial Rules Dark")
@Composable
private fun RegisterScreenPartialDarkPreview() {
    TriplyTheme(darkTheme = true) {
        RegisterScreen(
            state = RegisterState(
                email = "traveler@triply.app",
                password = "Tri",
                confirmPassword = "Tr",
                isEmailValid = true,
                passwordValidation = PasswordValidationState(
                    hasMinLength = false,
                    hasUppercase = true,
                    hasLowercase = true,
                    hasDigit = false,
                ),
                passwordsMatch = false,
            ),
            onAction = {},
            onNavigateBack = {},
            onNavigateToLogin = {},
        )
    }
}

@Preview(name = "RegisterScreen - Valid Light")
@Composable
private fun RegisterScreenValidLightPreview() {
    TriplyTheme(darkTheme = false) {
        RegisterScreen(
            state = RegisterState(
                email = "traveler@triply.app",
                password = "Triply2026",
                confirmPassword = "Triply2026",
                isEmailValid = true,
                passwordValidation = PasswordValidationState(
                    hasMinLength = true,
                    hasUppercase = true,
                    hasLowercase = true,
                    hasDigit = true,
                ),
                passwordsMatch = true,
            ),
            onAction = {},
            onNavigateBack = {},
            onNavigateToLogin = {},
        )
    }
}

@Preview(name = "RegisterScreen - Error")
@Composable
private fun RegisterScreenErrorPreview() {
    TriplyTheme(darkTheme = true) {
        RegisterScreen(
            state = RegisterState(
                email = "traveler@triply.app",
                password = "Triply2026",
                confirmPassword = "Triply2026",
                isEmailValid = true,
                passwordValidation = PasswordValidationState(true, true, true, true),
                passwordsMatch = true,
                error = UiText.DynamicString("此電子郵件已被註冊。"),
            ),
            onAction = {},
            onNavigateBack = {},
            onNavigateToLogin = {},
        )
    }
}

@Preview(name = "RegisterScreen - Font Scale 2x")
@Composable
private fun RegisterScreenLargeFontPreview() {
    val density = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(density = density.density, fontScale = 2f),
    ) {
        TriplyTheme(darkTheme = true) {
            RegisterScreen(
                state = RegisterState(
                    email = "traveler@triply.app",
                    password = "Triply2026",
                    confirmPassword = "Triply2026",
                    isEmailValid = true,
                    passwordValidation = PasswordValidationState(true, true, true, true),
                    passwordsMatch = true,
                ),
                onAction = {},
                onNavigateBack = {},
                onNavigateToLogin = {},
            )
        }
    }
}
