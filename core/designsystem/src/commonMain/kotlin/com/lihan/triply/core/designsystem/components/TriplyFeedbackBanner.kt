package com.lihan.triply.core.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.lihan.triply.core.designsystem.icon.TriplyIcons
import com.lihan.triply.core.designsystem.theme.TriplyTheme

/**
 * Semantic severity variants for [TriplyFeedbackBanner].
 */
enum class TriplyFeedbackType {
    Error,
    Info,
    Success,
    Warning,
}

/**
 * Inline semantic feedback banner for validation errors, status tips, and confirmations.
 */
@Composable
fun TriplyFeedbackBanner(
    message: String,
    type: TriplyFeedbackType,
    modifier: Modifier = Modifier,
) {
    val colors = TriplyTheme.colors
    val (containerColor, contentColor) = when (type) {
        TriplyFeedbackType.Error -> colors.dangerContainer to colors.danger
        TriplyFeedbackType.Info -> colors.infoContainer to colors.info
        TriplyFeedbackType.Success -> colors.successContainer to colors.success
        TriplyFeedbackType.Warning -> colors.warningContainer to colors.warning
    }
    val icon = when (type) {
        TriplyFeedbackType.Success -> TriplyIcons.Check
        TriplyFeedbackType.Error,
        TriplyFeedbackType.Info,
        TriplyFeedbackType.Warning,
        -> TriplyIcons.AlertCircle
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        color = containerColor,
        contentColor = contentColor,
        border = BorderStroke(1.dp, contentColor.copy(alpha = 0.25f)),
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = TriplyTheme.spacing.md,
                vertical = 10.dp,
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.sm),
        ) {
            Icon(
                painter = icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = message,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Preview(name = "FeedbackBanner - Error Dark")
@Composable
private fun TriplyFeedbackBannerErrorDarkPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyFeedbackBanner(
                message = "請輸入有效的電子郵件格式。",
                type = TriplyFeedbackType.Error,
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@Preview(name = "FeedbackBanner - Info Light")
@Composable
private fun TriplyFeedbackBannerInfoLightPreview() {
    TriplyTheme(darkTheme = false) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyFeedbackBanner(
                message = "已將重設密碼說明寄至你的信箱。",
                type = TriplyFeedbackType.Info,
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@Preview(name = "FeedbackBanner - Success Dark")
@Composable
private fun TriplyFeedbackBannerSuccessDarkPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyFeedbackBanner(
                message = "帳號建立成功，歡迎加入 Triply！",
                type = TriplyFeedbackType.Success,
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@Preview(name = "FeedbackBanner - Warning Dark")
@Composable
private fun TriplyFeedbackBannerWarningDarkPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyFeedbackBanner(
                message = "目前為離線模式，變更將在連線後同步。",
                type = TriplyFeedbackType.Warning,
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@Preview(name = "FeedbackBanner - Font Scale 2x")
@Composable
private fun TriplyFeedbackBannerLargeFontPreview() {
    val density = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(density = density.density, fontScale = 2f),
    ) {
        TriplyTheme(darkTheme = true) {
            Surface(color = TriplyTheme.colors.canvas) {
                TriplyFeedbackBanner(
                    message = "密碼需至少 9 碼且含大小寫英文字母與數字。",
                    type = TriplyFeedbackType.Error,
                    modifier = Modifier.padding(16.dp),
                )
            }
        }
    }
}
