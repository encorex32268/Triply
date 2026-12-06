package com.lihan.triply.feature.trips.data.repository

import com.lihan.triply.core.domain.DataError
import com.lihan.triply.core.domain.Result
import com.lihan.triply.feature.trips.domain.model.Trip
import com.lihan.triply.feature.trips.domain.model.TripSource
import com.lihan.triply.feature.trips.domain.repository.TripsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MockTripsRepository : TripsRepository {

    private val trips = MutableStateFlow(
        listOf(
            Trip(
                id = "trip-kyoto-4d",
                title = "京都 4 天",
                destination = "京都",
                departureDateLabel = "10 月 14 日出發",
                daysCount = 4,
                stopsCount = 12,
                source = TripSource.AI_DRAFT,
            ),
            Trip(
                id = "trip-tokyo-3d",
                title = "東京週末漫步 3 天",
                destination = "東京",
                departureDateLabel = "11 月 2 日出發",
                daysCount = 3,
                stopsCount = 8,
                source = TripSource.MANUAL,
            ),
            Trip(
                id = "trip-taipei-2d",
                title = "台北城市散步 2 天",
                destination = "台北",
                departureDateLabel = "11 月 22 日出發",
                daysCount = 2,
                stopsCount = 6,
                source = TripSource.AI_DRAFT,
            ),
        ),
    )

    override fun observeTrips(): Flow<List<Trip>> = trips.asStateFlow()

    override suspend fun refreshTrips(): Result<Unit, DataError.Network> = Result.Success(Unit)
}
