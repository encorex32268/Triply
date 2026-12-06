package com.lihan.triply.core.designsystem.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Corner radius tokens for Triply components.
 */
object TriplyRadius {
    val SmallChip = 10.dp
    val Toast = 12.dp
    val GlassInput = 14.dp
    val SectionCard = 20.dp
    val PhotoTripCard = 24.dp
    val Pill = CircleShape
}

val TriplyShapes = Shapes(
    extraSmall = RoundedCornerShape(TriplyRadius.SmallChip),
    small = RoundedCornerShape(TriplyRadius.Toast),
    medium = RoundedCornerShape(TriplyRadius.GlassInput),
    large = RoundedCornerShape(TriplyRadius.SectionCard),
    extraLarge = RoundedCornerShape(TriplyRadius.PhotoTripCard),
)
