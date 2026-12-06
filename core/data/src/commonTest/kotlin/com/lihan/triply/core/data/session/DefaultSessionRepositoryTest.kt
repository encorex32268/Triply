package com.lihan.triply.core.data.session

import com.lihan.triply.core.data.local.TokenStorage
import com.lihan.triply.core.domain.session.UserSession
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class DefaultSessionRepositoryTest {

    private class FakeTokenStorage(
        private var accessToken: String? = null,
        private var refreshToken: String? = null,
        private var email: String? = null,
    ) : TokenStorage {
        var clearCallCount = 0

        override suspend fun saveSession(accessToken: String, refreshToken: String, email: String) {
            this.accessToken = accessToken
            this.refreshToken = refreshToken
            this.email = email
        }

        override suspend fun getAccessToken(): String? = accessToken

        override suspend fun getRefreshToken(): String? = refreshToken

        override suspend fun getUserEmail(): String? = email

        override suspend fun clearSession() {
            clearCallCount++
            accessToken = null
            refreshToken = null
            email = null
        }
    }

    @Test
    fun `getActiveSession returns UserSession when token and email are present`() = runTest {
        val repository = DefaultSessionRepository(
            FakeTokenStorage(
                accessToken = "jwt-access-token",
                refreshToken = "jwt-refresh-token",
                email = "traveler@triply.app",
            ),
        )

        val session = repository.getActiveSession()

        assertEquals(
            UserSession(email = "traveler@triply.app", accessToken = "jwt-access-token"),
            session,
        )
    }

    @Test
    fun `getActiveSession returns null when accessToken is null or blank`() = runTest {
        val nullTokenRepo = DefaultSessionRepository(
            FakeTokenStorage(accessToken = null, email = "traveler@triply.app"),
        )
        val blankTokenRepo = DefaultSessionRepository(
            FakeTokenStorage(accessToken = "   ", email = "traveler@triply.app"),
        )

        assertNull(nullTokenRepo.getActiveSession())
        assertNull(blankTokenRepo.getActiveSession())
    }

    @Test
    fun `getActiveSession returns null when email is null or blank`() = runTest {
        val nullEmailRepo = DefaultSessionRepository(
            FakeTokenStorage(accessToken = "jwt-access-token", email = null),
        )
        val blankEmailRepo = DefaultSessionRepository(
            FakeTokenStorage(accessToken = "jwt-access-token", email = ""),
        )

        assertNull(nullEmailRepo.getActiveSession())
        assertNull(blankEmailRepo.getActiveSession())
    }

    @Test
    fun `clearSession clears stored session so getActiveSession returns null`() = runTest {
        val storage = FakeTokenStorage(
            accessToken = "jwt-access-token",
            refreshToken = "jwt-refresh-token",
            email = "traveler@triply.app",
        )
        val repository = DefaultSessionRepository(storage)

        repository.clearSession()

        assertEquals(1, storage.clearCallCount)
        assertNull(repository.getActiveSession())
    }
}
