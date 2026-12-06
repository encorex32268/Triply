package com.lihan.triply.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.lihan.triply.core.designsystem.theme.TriplyTheme

/**
 * Represents a single evaluated password rule for [TriplyPasswordStrengthIndicator].
 */
@Immutable
data class PasswordRuleItem(
    val label: String,
    val isMet: Boolean,
)

/**
 * Multi-segment password strength bar and inline rule checklist.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TriplyPasswordStrengthIndicator(
    rules: List<PasswordRuleItem>,
    modifier: Modifier = Modifier,
) {
    if (rules.isEmpty()) return

    val metCount = rules.count { it.isMet }
    val allMet = metCount == rules.size

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            rules.forEachIndexed { index, _ ->
                val segmentColor = when {
                    index >= metCount -> TriplyTheme.colors.hairline
                    allMet -> TriplyTheme.colors.success
                    else -> TriplyTheme.colors.inkPrimary
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(3.dp)
                        .clip(CircleShape)
                        .background(segmentColor),
                )
            }
        }

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            rules.forEach { rule ->
                Text(
                    text = rule.label,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = if (rule.isMet) FontWeight.SemiBold else FontWeight.Medium,
                    ),
                    color = if (rule.isMet) TriplyTheme.colors.success else TriplyTheme.colors.inkMuted,
                )
            }
        }
    }
}

@Preview(name = "PasswordStrength - 0/4 Met (Dark)")
@Composable
private fun PasswordStrengthEmptyDarkPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyPasswordStrengthIndicator(
                rules = listOf(
                    PasswordRuleItem("9+ 字元", isMet = false),
                    PasswordRuleItem("大寫", isMet = false),
                    PasswordRuleItem("小寫", isMet = false),
                    PasswordRuleItem("數字", isMet = false),
                ),
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@Preview(name = "PasswordStrength - 2/4 Met (Dark)")
@Composable
private fun PasswordStrengthPartialDarkPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyPasswordStrengthIndicator(
                rules = listOf(
                    PasswordRuleItem("9+ 字元", isMet = false),
                    PasswordRuleItem("大寫", isMet = true),
                    PasswordRuleItem("小寫", isMet = true),
                    PasswordRuleItem("數字", isMet = false),
                ),
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@Preview(name = "PasswordStrength - 4/4 Met (Light)")
@Composable
private fun PasswordStrengthCompleteLightPreview() {
    TriplyTheme(darkTheme = false) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyPasswordStrengthIndicator(
                rules = listOf(
                    PasswordRuleItem("9+ 字元", isMet = true),
                    PasswordRuleItem("大寫", isMet = true),
                    PasswordRuleItem("小寫", isMet = true),
                    PasswordRuleItem("數字", isMet = true),
                ),
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@Preview(name = "PasswordStrength - Font Scale 2x")
@Composable
private fun PasswordStrengthLargeFontPreview() {
    val density = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(density = density.density, fontScale = 2f),
    ) {
        TriplyTheme(darkTheme = true) {
            Surface(color = TriplyTheme.colors.canvas) {
                TriplyPasswordStrengthIndicator(
                    rules = listOf(
                        PasswordRuleItem("9+ 字元", isMet = true),
                        PasswordRuleItem("大寫", isMet = true),
                        PasswordRuleItem("小寫", isMet = false),
                        PasswordRuleItem("數字", isMet = false),
                    ),
                    modifier = Modifier.padding(16.dp),
                )
            }
        }
    }
}
