package com.lihan.triply.feature.trips.presentation.list

import com.lihan.triply.feature.trips.domain.model.Trip
import com.lihan.triply.feature.trips.domain.model.TripSource

data class TripUi(
    val id: String,
    val title: String,
    val destination: String,
    val departureDateLabel: String,
    val daysCount: Int,
    val stopsCount: Int,
    val source: TripSource,
)

fun Trip.toTripUi(): TripUi = TripUi(
    id = id,
    title = title,
    destination = destination,
    departureDateLabel = departureDateLabel,
    daysCount = daysCount,
    stopsCount = stopsCount,
    source = source,
)
