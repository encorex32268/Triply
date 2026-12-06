package com.lihan.triply.feature.auth.domain.repository

import com.lihan.triply.core.domain.DataError
import com.lihan.triply.core.domain.Result
import com.lihan.triply.feature.auth.domain.model.AuthTokens

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<AuthTokens, DataError.Network>
    suspend fun register(
        email: String,
        password: String,
        confirmPassword: String,
    ): Result<AuthTokens, DataError.Network>
}
