package com.lihan.triply.core.data.session

import com.lihan.triply.core.data.local.TokenStorage
import com.lihan.triply.core.domain.session.SessionRepository
import com.lihan.triply.core.domain.session.UserSession

class DefaultSessionRepository(
    private val tokenStorage: TokenStorage,
) : SessionRepository {

    override suspend fun getActiveSession(): UserSession? {
        val accessToken = tokenStorage.getAccessToken()?.takeIf { it.isNotBlank() } ?: return null
        val email = tokenStorage.getUserEmail()?.takeIf { it.isNotBlank() } ?: return null
        return UserSession(
            email = email,
            accessToken = accessToken,
        )
    }

    override suspend fun clearSession() {
        tokenStorage.clearSession()
    }
}
