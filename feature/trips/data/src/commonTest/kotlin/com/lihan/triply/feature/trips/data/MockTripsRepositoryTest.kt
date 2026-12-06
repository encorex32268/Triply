package com.lihan.triply.feature.trips.data

import com.lihan.triply.core.domain.Result
import com.lihan.triply.feature.trips.data.repository.MockTripsRepository
import com.lihan.triply.feature.trips.domain.model.TripSource
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class MockTripsRepositoryTest {

    @Test
    fun `observeTrips emits seeded AI and manual sample trips`() = runTest {
        val repository = MockTripsRepository()

        val trips = repository.observeTrips().first()

        assertTrue(trips.isNotEmpty())
        assertTrue(trips.any { it.source == TripSource.AI_DRAFT })
        assertTrue(trips.any { it.source == TripSource.MANUAL })
    }

    @Test
    fun `refreshTrips returns Result Success`() = runTest {
        val repository = MockTripsRepository()

        val result = repository.refreshTrips()

        assertEquals(Result.Success(Unit), result)
    }
}
