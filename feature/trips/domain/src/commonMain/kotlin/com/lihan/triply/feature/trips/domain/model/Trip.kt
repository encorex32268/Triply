package com.lihan.triply.feature.trips.domain.model

enum class TripSource {
    AI_DRAFT,
    MANUAL,
}

data class Trip(
    val id: String,
    val title: String,
    val destination: String,
    val departureDateLabel: String,
    val daysCount: Int,
    val stopsCount: Int,
    val source: TripSource,
)
