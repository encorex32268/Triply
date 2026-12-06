package com.lihan.triply.feature.auth.presentation.login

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
import com.lihan.triply.core.designsystem.components.TriplyBackButton
import com.lihan.triply.core.designsystem.components.TriplyFeedbackBanner
import com.lihan.triply.core.designsystem.components.TriplyFeedbackType
import com.lihan.triply.core.designsystem.components.TriplyPasswordTextField
import com.lihan.triply.core.designsystem.components.TriplyPrimaryButton
import com.lihan.triply.core.designsystem.components.TriplyTextButton
import com.lihan.triply.core.designsystem.components.TriplyTextField
import com.lihan.triply.core.designsystem.theme.TriplyTheme
import com.lihan.triply.core.presentation.ObserveAsEvents
import com.lihan.triply.core.presentation.UiText
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import triply.feature.auth.presentation.generated.resources.Res
import triply.feature.auth.presentation.generated.resources.field_email_label
import triply.feature.auth.presentation.generated.resources.field_email_placeholder
import triply.feature.auth.presentation.generated.resources.field_password_label
import triply.feature.auth.presentation.generated.resources.field_password_placeholder
import triply.feature.auth.presentation.generated.resources.login_action_register
import triply.feature.auth.presentation.generated.resources.login_cta
import triply.feature.auth.presentation.generated.resources.login_no_account
import triply.feature.auth.presentation.generated.resources.login_subtitle
import triply.feature.auth.presentation.generated.resources.login_title

@Composable
fun LoginRoot(
    onNavigateBack: () -> Unit,
    onNavigateToRegister: () -> Unit,
    onLoginSuccess: (String) -> Unit,
    viewModel: LoginViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is LoginEvent.LoginSuccess -> onLoginSuccess(event.email)
        }
    }

    LoginScreen(
        state = state,
        onAction = viewModel::onAction,
        onNavigateBack = onNavigateBack,
        onNavigateToRegister = onNavigateToRegister,
    )
}

@Composable
fun LoginScreen(
    state: LoginState,
    onAction: (LoginAction) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigateToRegister: () -> Unit,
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

        Spacer(modifier = Modifier.height(TriplyTheme.spacing.xl))

        Text(
            text = stringResource(Res.string.login_title),
            style = MaterialTheme.typography.headlineLarge,
            color = TriplyTheme.colors.inkPrimary,
        )

        Spacer(modifier = Modifier.height(TriplyTheme.spacing.xs))

        Text(
            text = stringResource(Res.string.login_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = TriplyTheme.colors.inkSecondary,
        )

        Spacer(modifier = Modifier.height(TriplyTheme.spacing.section))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.lg),
        ) {
            TriplyTextField(
                value = state.email,
                onValueChange = { onAction(LoginAction.OnEmailChange(it)) },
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

            TriplyPasswordTextField(
                value = state.password,
                onValueChange = { onAction(LoginAction.OnPasswordChange(it)) },
                isPasswordVisible = state.isPasswordVisible,
                onTogglePasswordVisibility = { onAction(LoginAction.OnTogglePasswordVisibility) },
                label = stringResource(Res.string.field_password_label),
                placeholder = stringResource(Res.string.field_password_placeholder),
                enabled = !state.isLoading,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done,
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                        onAction(LoginAction.OnLoginClick)
                    },
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .onFocusEvent { focusState ->
                        if (focusState.isFocused) bringCtaIntoView()
                    },
            )

            if (state.error != null) {
                TriplyFeedbackBanner(
                    message = state.error.asString(),
                    type = TriplyFeedbackType.Error,
                )
            }

            TriplyPrimaryButton(
                text = stringResource(Res.string.login_cta),
                onClick = {
                    focusManager.clearFocus()
                    onAction(LoginAction.OnLoginClick)
                },
                isLoading = state.isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .bringIntoViewRequester(ctaBringIntoViewRequester),
            )
        }

        Spacer(modifier = Modifier.weight(1f, fill = true))
        Spacer(modifier = Modifier.height(TriplyTheme.spacing.xxl))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Res.string.login_no_account),
                style = MaterialTheme.typography.labelMedium,
                color = TriplyTheme.colors.inkSecondary,
            )
            TriplyTextButton(
                text = stringResource(Res.string.login_action_register),
                onClick = onNavigateToRegister,
                emphasized = true,
            )
        }
    }
}

@Preview(name = "LoginScreen - Dark Default")
@Composable
private fun LoginScreenDarkDefaultPreview() {
    TriplyTheme(darkTheme = true) {
        LoginScreen(
            state = LoginState(),
            onAction = {},
            onNavigateBack = {},
            onNavigateToRegister = {},
        )
    }
}

@Preview(name = "LoginScreen - Light Filled")
@Composable
private fun LoginScreenLightFilledPreview() {
    TriplyTheme(darkTheme = false) {
        LoginScreen(
            state = LoginState(
                email = "traveler@triply.app",
                password = "Triply2026",
            ),
            onAction = {},
            onNavigateBack = {},
            onNavigateToRegister = {},
        )
    }
}

@Preview(name = "LoginScreen - Loading")
@Composable
private fun LoginScreenLoadingPreview() {
    TriplyTheme(darkTheme = true) {
        LoginScreen(
            state = LoginState(
                email = "traveler@triply.app",
                password = "Triply2026",
                isLoading = true,
            ),
            onAction = {},
            onNavigateBack = {},
            onNavigateToRegister = {},
        )
    }
}

@Preview(name = "LoginScreen - Error")
@Composable
private fun LoginScreenErrorPreview() {
    TriplyTheme(darkTheme = true) {
        LoginScreen(
            state = LoginState(
                email = "traveler@triply.app",
                password = "wrong",
                error = UiText.DynamicString("帳號或密碼錯誤，請重新確認。"),
            ),
            onAction = {},
            onNavigateBack = {},
            onNavigateToRegister = {},
        )
    }
}

@Preview(name = "LoginScreen - Font Scale 2x")
@Composable
private fun LoginScreenLargeFontPreview() {
    val density = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(density = density.density, fontScale = 2f),
    ) {
        TriplyTheme(darkTheme = true) {
            LoginScreen(
                state = LoginState(
                    email = "traveler@triply.app",
                    error = UiText.DynamicString("請輸入有效的電子郵件格式。"),
                ),
                onAction = {},
                onNavigateBack = {},
                onNavigateToRegister = {},
            )
        }
    }
}
