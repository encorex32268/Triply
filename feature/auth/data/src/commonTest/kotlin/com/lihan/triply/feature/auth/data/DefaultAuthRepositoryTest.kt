package com.lihan.triply.feature.auth.data

import com.lihan.triply.core.data.local.TokenStorage
import com.lihan.triply.core.domain.DataError
import com.lihan.triply.core.domain.Result
import com.lihan.triply.feature.auth.data.dto.AuthTokenResponseDto
import com.lihan.triply.feature.auth.data.dto.LoginRequestDto
import com.lihan.triply.feature.auth.data.dto.RegisterRequestDto
import com.lihan.triply.feature.auth.data.remote.AuthRemoteDataSource
import com.lihan.triply.feature.auth.data.repository.DefaultAuthRepository
import com.lihan.triply.feature.auth.domain.model.AuthTokens
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class DefaultAuthRepositoryTest {

    private class FakeAuthRemoteDataSource : AuthRemoteDataSource {
        var loginResult: Result<AuthTokenResponseDto, DataError.Network> =
            Result.Success(AuthTokenResponseDto("access_1", "refresh_1"))
        var registerResult: Result<AuthTokenResponseDto, DataError.Network> =
            Result.Success(AuthTokenResponseDto("access_2", "refresh_2"))

        override suspend fun login(request: LoginRequestDto): Result<AuthTokenResponseDto, DataError.Network> =
            loginResult

        override suspend fun register(request: RegisterRequestDto): Result<AuthTokenResponseDto, DataError.Network> =
            registerResult
    }

    private class FakeTokenStorage : TokenStorage {
        var accessToken: String? = null
        var refreshToken: String? = null
        var userEmail: String? = null

        override suspend fun saveSession(accessToken: String, refreshToken: String, email: String) {
            this.accessToken = accessToken
            this.refreshToken = refreshToken
            this.userEmail = email
        }

        override suspend fun getAccessToken(): String? = accessToken
        override suspend fun getRefreshToken(): String? = refreshToken
        override suspend fun getUserEmail(): String? = userEmail
        override suspend fun clearSession() {
            accessToken = null
            refreshToken = null
            userEmail = null
        }
    }

    @Test
    fun `login success saves tokens and email to TokenStorage`() = runTest {
        val remote = FakeAuthRemoteDataSource()
        val storage = FakeTokenStorage()
        val repository = DefaultAuthRepository(remote, storage)

        val result = repository.login("traveler@triply.app", "Triply2026")

        assertEquals(
            Result.Success(AuthTokens("access_1", "refresh_1", "traveler@triply.app")),
            result,
        )
        assertEquals("access_1", storage.accessToken)
        assertEquals("refresh_1", storage.refreshToken)
        assertEquals("traveler@triply.app", storage.userEmail)
    }

    @Test
    fun `login failure does not persist session`() = runTest {
        val remote = FakeAuthRemoteDataSource().apply {
            loginResult = Result.Error(DataError.Network.UNAUTHORIZED)
        }
        val storage = FakeTokenStorage()
        val repository = DefaultAuthRepository(remote, storage)

        val result = repository.login("traveler@triply.app", "WrongPass1")

        assertEquals(Result.Error(DataError.Network.UNAUTHORIZED), result)
        assertNull(storage.accessToken)
        assertNull(storage.refreshToken)
        assertNull(storage.userEmail)
    }

    @Test
    fun `register success saves tokens and email to TokenStorage`() = runTest {
        val remote = FakeAuthRemoteDataSource()
        val storage = FakeTokenStorage()
        val repository = DefaultAuthRepository(remote, storage)

        val result = repository.register("new@triply.app", "Triply2026", "Triply2026")

        assertEquals(
            Result.Success(AuthTokens("access_2", "refresh_2", "new@triply.app")),
            result,
        )
        assertEquals("access_2", storage.accessToken)
        assertEquals("refresh_2", storage.refreshToken)
        assertEquals("new@triply.app", storage.userEmail)
    }

    @Test
    fun `register conflict failure does not persist session`() = runTest {
        val remote = FakeAuthRemoteDataSource().apply {
            registerResult = Result.Error(DataError.Network.CONFLICT)
        }
        val storage = FakeTokenStorage()
        val repository = DefaultAuthRepository(remote, storage)

        val result = repository.register("dup@triply.app", "Triply2026", "Triply2026")

        assertEquals(Result.Error(DataError.Network.CONFLICT), result)
        assertNull(storage.accessToken)
    }
}
