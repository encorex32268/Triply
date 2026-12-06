package com.lihan.triply.feature.auth.domain.model

data class AuthTokens(
    val accessToken: String,
    val refreshToken: String,
    val email: String,
)
