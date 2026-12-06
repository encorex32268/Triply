package com.lihan.triply.feature.auth.data.remote

import com.lihan.triply.core.data.network.post
import com.lihan.triply.core.domain.DataError
import com.lihan.triply.core.domain.Result
import com.lihan.triply.feature.auth.data.dto.AuthTokenResponseDto
import com.lihan.triply.feature.auth.data.dto.LoginRequestDto
import com.lihan.triply.feature.auth.data.dto.RegisterRequestDto
import io.ktor.client.HttpClient

interface AuthRemoteDataSource {
    suspend fun login(request: LoginRequestDto): Result<AuthTokenResponseDto, DataError.Network>
    suspend fun register(request: RegisterRequestDto): Result<AuthTokenResponseDto, DataError.Network>
}

class KtorAuthRemoteDataSource(
    private val httpClient: HttpClient,
) : AuthRemoteDataSource {

    override suspend fun login(
        request: LoginRequestDto,
    ): Result<AuthTokenResponseDto, DataError.Network> {
        return httpClient.post(
            route = "/auth/login",
            body = request,
        )
    }

    override suspend fun register(
        request: RegisterRequestDto,
    ): Result<AuthTokenResponseDto, DataError.Network> {
        return httpClient.post(
            route = "/auth/register",
            body = request,
        )
    }
}
