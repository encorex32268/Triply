package com.lihan.triply.feature.auth.data.dto

import com.lihan.triply.feature.auth.domain.model.AuthTokens
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(
    val email: String,
    val password: String,
)

@Serializable
data class RegisterRequestDto(
    val email: String,
    val password: String,
    val confirmPassword: String,
)

@Serializable
data class AuthTokenResponseDto(
    val accessToken: String,
    val refreshToken: String,
)

fun AuthTokenResponseDto.toAuthTokens(email: String): AuthTokens = AuthTokens(
    accessToken = accessToken,
    refreshToken = refreshToken,
    email = email,
)
