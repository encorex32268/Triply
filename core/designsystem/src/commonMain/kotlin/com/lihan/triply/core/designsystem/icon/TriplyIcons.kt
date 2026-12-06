package com.lihan.triply.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import org.jetbrains.compose.resources.painterResource
import triply.core.designsystem.generated.resources.Res
import triply.core.designsystem.generated.resources.ic_alert_circle
import triply.core.designsystem.generated.resources.ic_calendar
import triply.core.designsystem.generated.resources.ic_check
import triply.core.designsystem.generated.resources.ic_chevron_left
import triply.core.designsystem.generated.resources.ic_clock
import triply.core.designsystem.generated.resources.ic_compass
import triply.core.designsystem.generated.resources.ic_eye
import triply.core.designsystem.generated.resources.ic_eye_off
import triply.core.designsystem.generated.resources.ic_log_out
import triply.core.designsystem.generated.resources.ic_map_pin
import triply.core.designsystem.generated.resources.ic_moon
import triply.core.designsystem.generated.resources.ic_plane
import triply.core.designsystem.generated.resources.ic_plus
import triply.core.designsystem.generated.resources.ic_search
import triply.core.designsystem.generated.resources.ic_sparkles
import triply.core.designsystem.generated.resources.ic_sun

/**
 * Centralized 16-icon vector registry for Triply.
 */
object TriplyIcons {
    val ChevronLeft: Painter @Composable get() = painterResource(Res.drawable.ic_chevron_left)
    val Eye: Painter @Composable get() = painterResource(Res.drawable.ic_eye)
    val EyeOff: Painter @Composable get() = painterResource(Res.drawable.ic_eye_off)
    val Sparkles: Painter @Composable get() = painterResource(Res.drawable.ic_sparkles)
    val Plus: Painter @Composable get() = painterResource(Res.drawable.ic_plus)
    val Compass: Painter @Composable get() = painterResource(Res.drawable.ic_compass)
    val MapPin: Painter @Composable get() = painterResource(Res.drawable.ic_map_pin)
    val Calendar: Painter @Composable get() = painterResource(Res.drawable.ic_calendar)
    val Clock: Painter @Composable get() = painterResource(Res.drawable.ic_clock)
    val Plane: Painter @Composable get() = painterResource(Res.drawable.ic_plane)
    val Search: Painter @Composable get() = painterResource(Res.drawable.ic_search)
    val Check: Painter @Composable get() = painterResource(Res.drawable.ic_check)
    val AlertCircle: Painter @Composable get() = painterResource(Res.drawable.ic_alert_circle)
    val LogOut: Painter @Composable get() = painterResource(Res.drawable.ic_log_out)
    val Sun: Painter @Composable get() = painterResource(Res.drawable.ic_sun)
    val Moon: Painter @Composable get() = painterResource(Res.drawable.ic_moon)
}
