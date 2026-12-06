package com.lihan.triply.feature.trips.presentation.list

data class TripListState(
    val userEmail: String = "",
    val trips: List<TripUi> = emptyList(),
    val isLoading: Boolean = false,
    val showLogoutDialog: Boolean = false,
)
