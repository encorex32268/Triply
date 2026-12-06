package com.lihan.triply.feature.auth.data.repository

import com.lihan.triply.core.data.local.TokenStorage
import com.lihan.triply.core.domain.DataError
import com.lihan.triply.core.domain.Result
import com.lihan.triply.core.domain.map
import com.lihan.triply.feature.auth.data.dto.LoginRequestDto
import com.lihan.triply.feature.auth.data.dto.RegisterRequestDto
import com.lihan.triply.feature.auth.data.dto.toAuthTokens
import com.lihan.triply.feature.auth.data.remote.AuthRemoteDataSource
import com.lihan.triply.feature.auth.domain.model.AuthTokens
import com.lihan.triply.feature.auth.domain.repository.AuthRepository

class DefaultAuthRepository(
    private val remoteDataSource: AuthRemoteDataSource,
    private val tokenStorage: TokenStorage,
) : AuthRepository {

    override suspend fun login(
        email: String,
        password: String,
    ): Result<AuthTokens, DataError.Network> {
        val result = remoteDataSource.login(LoginRequestDto(email = email, password = password))
            .map { it.toAuthTokens(email = email) }
        if (result is Result.Success) {
            tokenStorage.saveSession(
                accessToken = result.data.accessToken,
                refreshToken = result.data.refreshToken,
                email = result.data.email,
            )
        }
        return result
    }

    override suspend fun register(
        email: String,
        password: String,
        confirmPassword: String,
    ): Result<AuthTokens, DataError.Network> {
        val result = remoteDataSource.register(
            RegisterRequestDto(
                email = email,
                password = password,
                confirmPassword = confirmPassword,
            ),
        ).map { it.toAuthTokens(email = email) }
        if (result is Result.Success) {
            tokenStorage.saveSession(
                accessToken = result.data.accessToken,
                refreshToken = result.data.refreshToken,
                email = result.data.email,
            )
        }
        return result
    }
}
