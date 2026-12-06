package com.lihan.triply.core.data.network

import com.lihan.triply.core.domain.DataError
import com.lihan.triply.core.domain.Result
import io.ktor.client.statement.HttpResponse

expect suspend fun <T> platformSafeCall(
    execute: suspend () -> HttpResponse,
    handleResponse: suspend (HttpResponse) -> Result<T, DataError.Network>,
): Result<T, DataError.Network>
