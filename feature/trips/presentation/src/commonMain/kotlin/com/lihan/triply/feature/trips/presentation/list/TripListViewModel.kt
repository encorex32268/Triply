package com.lihan.triply.feature.trips.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lihan.triply.core.domain.session.SessionRepository
import com.lihan.triply.feature.trips.domain.repository.TripsRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TripListViewModel(
    private val sessionRepository: SessionRepository,
    private val tripsRepository: TripsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(TripListState())
    val state = _state.asStateFlow()

    private val _events = Channel<TripListEvent>()
    val events = _events.receiveAsFlow()

    init {
        loadSession()
        observeTrips()
    }

    fun onAction(action: TripListAction) {
        when (action) {
            TripListAction.OnLogoutClick -> {
                _state.update { it.copy(showLogoutDialog = true) }
            }
            TripListAction.OnDismissLogoutDialog -> {
                _state.update { it.copy(showLogoutDialog = false) }
            }
            TripListAction.OnConfirmLogout -> confirmLogout()
        }
    }

    private fun loadSession() {
        viewModelScope.launch {
            val email = sessionRepository.getActiveSession()?.email.orEmpty()
            _state.update { it.copy(userEmail = email) }
        }
    }

    private fun observeTrips() {
        tripsRepository.observeTrips()
            .onEach { trips ->
                _state.update { it.copy(trips = trips.map { trip -> trip.toTripUi() }) }
            }
            .launchIn(viewModelScope)
    }

    private fun confirmLogout() {
        _state.update { it.copy(showLogoutDialog = false) }
        viewModelScope.launch {
            sessionRepository.clearSession()
            _events.send(TripListEvent.LoggedOut)
        }
    }
}
