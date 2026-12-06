package com.lihan.triply.feature.trips.presentation.list

sealed interface TripListAction {
    data object OnLogoutClick : TripListAction
    data object OnDismissLogoutDialog : TripListAction
    data object OnConfirmLogout : TripListAction
}
