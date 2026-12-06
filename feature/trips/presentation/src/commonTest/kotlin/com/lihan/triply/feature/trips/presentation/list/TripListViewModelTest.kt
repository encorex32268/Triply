package com.lihan.triply.feature.trips.presentation.list

import app.cash.turbine.test
import com.lihan.triply.core.domain.DataError
import com.lihan.triply.core.domain.Result
import com.lihan.triply.core.domain.session.SessionRepository
import com.lihan.triply.core.domain.session.UserSession
import com.lihan.triply.feature.trips.domain.model.Trip
import com.lihan.triply.feature.trips.domain.model.TripSource
import com.lihan.triply.feature.trips.domain.repository.TripsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class TripListViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private class FakeSessionRepository(
        private var session: UserSession? = UserSession(
            email = "traveler@triply.app",
            accessToken = "token-123",
        ),
    ) : SessionRepository {
        var clearSessionCount = 0

        override suspend fun getActiveSession(): UserSession? = session

        override suspend fun clearSession() {
            clearSessionCount++
            session = null
        }
    }

    private class FakeTripsRepository(
        initialTrips: List<Trip> = emptyList(),
    ) : TripsRepository {
        val tripsFlow = MutableStateFlow(initialTrips)

        override fun observeTrips(): Flow<List<Trip>> = tripsFlow

        override suspend fun refreshTrips(): Result<Unit, DataError.Network> = Result.Success(Unit)
    }

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `init loads active session email and observes trips`() = runTest {
        val sampleTrip = Trip(
            id = "trip-1",
            title = "京都 4 天",
            destination = "京都",
            departureDateLabel = "10 月 14 日出發",
            daysCount = 4,
            stopsCount = 12,
            source = TripSource.AI_DRAFT,
        )
        val viewModel = TripListViewModel(
            sessionRepository = FakeSessionRepository(),
            tripsRepository = FakeTripsRepository(listOf(sampleTrip)),
        )

        assertEquals("traveler@triply.app", viewModel.state.value.userEmail)
        assertEquals(listOf(sampleTrip.toTripUi()), viewModel.state.value.trips)
        assertFalse(viewModel.state.value.showLogoutDialog)
    }

    @Test
    fun `init handles empty trips list`() = runTest {
        val viewModel = TripListViewModel(
            sessionRepository = FakeSessionRepository(),
            tripsRepository = FakeTripsRepository(emptyList()),
        )

        assertTrue(viewModel.state.value.trips.isEmpty())
    }

    @Test
    fun `logout click opens dialog and dismiss closes it without clearing session`() = runTest {
        val sessionRepository = FakeSessionRepository()
        val viewModel = TripListViewModel(
            sessionRepository = sessionRepository,
            tripsRepository = FakeTripsRepository(),
        )

        viewModel.onAction(TripListAction.OnLogoutClick)
        assertTrue(viewModel.state.value.showLogoutDialog)

        viewModel.onAction(TripListAction.OnDismissLogoutDialog)
        assertFalse(viewModel.state.value.showLogoutDialog)
        assertEquals(0, sessionRepository.clearSessionCount)
    }

    @Test
    fun `confirm logout closes dialog clears session and emits LoggedOut event`() = runTest {
        val sessionRepository = FakeSessionRepository()
        val viewModel = TripListViewModel(
            sessionRepository = sessionRepository,
            tripsRepository = FakeTripsRepository(),
        )

        viewModel.events.test {
            viewModel.onAction(TripListAction.OnLogoutClick)
            assertTrue(viewModel.state.value.showLogoutDialog)

            viewModel.onAction(TripListAction.OnConfirmLogout)

            assertFalse(viewModel.state.value.showLogoutDialog)
            assertEquals(1, sessionRepository.clearSessionCount)
            assertEquals(TripListEvent.LoggedOut, awaitItem())
        }
    }
}
