package com.lihan.triply.feature.trips.domain.repository

import com.lihan.triply.core.domain.DataError
import com.lihan.triply.core.domain.Result
import com.lihan.triply.feature.trips.domain.model.Trip
import kotlinx.coroutines.flow.Flow

interface TripsRepository {
    fun observeTrips(): Flow<List<Trip>>
    suspend fun refreshTrips(): Result<Unit, DataError.Network>
}
