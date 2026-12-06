package com.lihan.triply.core.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.lihan.triply.core.designsystem.icon.TriplyIcons
import com.lihan.triply.core.designsystem.theme.TriplyTheme
import org.jetbrains.compose.resources.stringResource
import triply.core.designsystem.generated.resources.Res
import triply.core.designsystem.generated.resources.cd_hide_password
import triply.core.designsystem.generated.resources.cd_show_password

/**
 * Glass-styled Material 3 OutlinedTextField for Triply forms.
 */
@Composable
fun TriplyTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    errorText: String? = null,
    enabled: Boolean = true,
    singleLine: Boolean = true,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
) {
    val isError = errorText != null
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.sm),
    ) {
        if (label != null) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = TriplyTheme.colors.inkSecondary,
            )
        }
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = singleLine,
            isError = isError,
            textStyle = MaterialTheme.typography.bodyLarge,
            placeholder = if (placeholder != null) {
                {
                    Text(
                        text = placeholder,
                        style = MaterialTheme.typography.bodyLarge,
                        color = TriplyTheme.colors.inkMuted,
                    )
                }
            } else {
                null
            },
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            visualTransformation = visualTransformation,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = TriplyTheme.colors.glassFill,
                unfocusedContainerColor = TriplyTheme.colors.glassFill,
                disabledContainerColor = TriplyTheme.colors.glassFill.copy(alpha = 0.5f),
                errorContainerColor = TriplyTheme.colors.glassFill,
                focusedTextColor = TriplyTheme.colors.inkPrimary,
                unfocusedTextColor = TriplyTheme.colors.inkPrimary,
                disabledTextColor = TriplyTheme.colors.inkMuted,
                errorTextColor = TriplyTheme.colors.inkPrimary,
                cursorColor = TriplyTheme.colors.inkPrimary,
                focusedBorderColor = TriplyTheme.colors.inkPrimary,
                unfocusedBorderColor = TriplyTheme.colors.hairline,
                disabledBorderColor = TriplyTheme.colors.hairline.copy(alpha = 0.5f),
                errorBorderColor = TriplyTheme.colors.danger,
            ),
        )
        if (errorText != null) {
            Text(
                text = errorText,
                style = MaterialTheme.typography.labelSmall,
                color = TriplyTheme.colors.danger,
            )
        }
    }
}

/**
 * Glass-styled password input field with state-hoisted visibility toggle.
 */
@Composable
fun TriplyPasswordTextField(
    value: String,
    onValueChange: (String) -> Unit,
    isPasswordVisible: Boolean,
    onTogglePasswordVisibility: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    errorText: String? = null,
    enabled: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    TriplyTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        errorText = errorText,
        enabled = enabled,
        singleLine = true,
        visualTransformation = if (isPasswordVisible) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        trailingIcon = {
            IconButton(
                onClick = onTogglePasswordVisibility,
                enabled = enabled,
            ) {
                Icon(
                    painter = if (isPasswordVisible) TriplyIcons.EyeOff else TriplyIcons.Eye,
                    contentDescription = stringResource(
                        if (isPasswordVisible) Res.string.cd_hide_password
                        else Res.string.cd_show_password
                    ),
                    tint = TriplyTheme.colors.inkSecondary,
                    modifier = Modifier.size(18.dp),
                )
            }
        },
    )
}

@Preview(name = "TextField - Dark Empty")
@Composable
private fun TriplyTextFieldDarkEmptyPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyTextField(
                value = "",
                onValueChange = {},
                label = "電子郵件",
                placeholder = "name@example.com",
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "TextField - Light Filled")
@Composable
private fun TriplyTextFieldLightFilledPreview() {
    TriplyTheme(darkTheme = false) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyTextField(
                value = "traveler@triply.app",
                onValueChange = {},
                label = "電子郵件",
                placeholder = "name@example.com",
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "TextField - Error")
@Composable
private fun TriplyTextFieldErrorPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyTextField(
                value = "invalid-email",
                onValueChange = {},
                label = "電子郵件",
                errorText = "請輸入有效的電子郵件格式。",
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "TextField - Disabled")
@Composable
private fun TriplyTextFieldDisabledPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyTextField(
                value = "traveler@triply.app",
                onValueChange = {},
                label = "電子郵件",
                enabled = false,
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "PasswordField - Hidden")
@Composable
private fun TriplyPasswordTextFieldHiddenPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyPasswordTextField(
                value = "Triply2026",
                onValueChange = {},
                isPasswordVisible = false,
                onTogglePasswordVisibility = {},
                label = "密碼",
                placeholder = "輸入密碼",
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "PasswordField - Visible Light")
@Composable
private fun TriplyPasswordTextFieldVisibleLightPreview() {
    TriplyTheme(darkTheme = false) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyPasswordTextField(
                value = "Triply2026",
                onValueChange = {},
                isPasswordVisible = true,
                onTogglePasswordVisibility = {},
                label = "密碼",
                placeholder = "輸入密碼",
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "TextField - Font Scale 2x")
@Composable
private fun TriplyTextFieldLargeFontPreview() {
    val density = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(density = density.density, fontScale = 2f),
    ) {
        TriplyTheme(darkTheme = true) {
            Surface(color = TriplyTheme.colors.canvas) {
                TriplyPasswordTextField(
                    value = "Triply2026",
                    onValueChange = {},
                    isPasswordVisible = true,
                    onTogglePasswordVisibility = {},
                    label = "密碼",
                    errorText = "密碼需至少 9 碼且含大小寫與數字。",
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                )
            }
        }
    }
}
