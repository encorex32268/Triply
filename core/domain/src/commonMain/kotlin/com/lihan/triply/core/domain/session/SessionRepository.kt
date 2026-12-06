package com.lihan.triply.core.domain.session

data class UserSession(
    val email: String,
    val accessToken: String,
)

interface SessionRepository {
    suspend fun getActiveSession(): UserSession?
    suspend fun clearSession()
}
