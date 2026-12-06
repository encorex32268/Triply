package com.lihan.triply.feature.trips.presentation.list

sealed interface TripListEvent {
    data object LoggedOut : TripListEvent
}
