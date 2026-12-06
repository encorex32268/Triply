package com.lihan.triply

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.lihan.triply.core.designsystem.components.TriplyCard
import com.lihan.triply.core.designsystem.components.TriplyGlassPill
import com.lihan.triply.core.designsystem.icon.TriplyIcons
import com.lihan.triply.core.designsystem.theme.TriplyTheme
import kotlinx.serialization.Serializable

@Serializable
data class HomePlaceholderRoute(val email: String)

@Composable
fun HomePlaceholderScreen(
    email: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TriplyTheme.colors.canvas)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(
                horizontal = TriplyTheme.spacing.xxl,
                vertical = TriplyTheme.spacing.xxl,
            ),
        verticalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.lg),
    ) {
        Text(
            text = email,
            style = MaterialTheme.typography.labelMedium,
            color = TriplyTheme.colors.inkSecondary,
        )

        Text(
            text = "準備好下一段旅程了嗎？",
            style = MaterialTheme.typography.headlineMedium,
            color = TriplyTheme.colors.inkPrimary,
        )

        TriplyCard(modifier = Modifier.fillMaxWidth()) {
            TriplyGlassPill(
                text = "Auth 已完成",
                leadingIcon = TriplyIcons.Check,
            )
            Text(
                text = "已成功登入 Triply，Home 與 AI 行程規劃模組將於後續階段接入。",
                style = MaterialTheme.typography.bodyMedium,
                color = TriplyTheme.colors.inkSecondary,
                modifier = Modifier.padding(top = TriplyTheme.spacing.md),
            )
        }
    }
}

@Preview(name = "HomePlaceholder - Dark")
@Composable
private fun HomePlaceholderDarkPreview() {
    TriplyTheme(darkTheme = true) {
        HomePlaceholderScreen(email = "traveler@triply.app")
    }
}

@Preview(name = "HomePlaceholder - Light")
@Composable
private fun HomePlaceholderLightPreview() {
    TriplyTheme(darkTheme = false) {
        HomePlaceholderScreen(email = "traveler@triply.app")
    }
}
