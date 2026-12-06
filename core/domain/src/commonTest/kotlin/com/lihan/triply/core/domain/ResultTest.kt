package com.lihan.triply.core.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ResultTest {

    @Test
    fun `map transforms Success data and preserves Error`() {
        val success: Result<Int, DataError.Network> = Result.Success(21)
        val mappedSuccess = success.map { it * 2 }
        assertEquals(Result.Success(42), mappedSuccess)

        val failure: Result<Int, DataError.Network> = Result.Error(DataError.Network.UNAUTHORIZED)
        val mappedFailure = failure.map { it * 2 }
        assertEquals(Result.Error(DataError.Network.UNAUTHORIZED), mappedFailure)
    }

    @Test
    fun `onSuccess invokes action only on Success and returns original Result`() {
        var captured = ""
        val success: Result<String, DataError.Local> = Result.Success("triply")
        val returned = success.onSuccess { captured = it }
        assertEquals("triply", captured)
        assertEquals(success, returned)

        var errorCalled = false
        val failure: Result<String, DataError.Local> = Result.Error(DataError.Local.DISK_FULL)
        val returnedFailure = failure.onSuccess { errorCalled = true }
        assertFalse(errorCalled)
        assertEquals(failure, returnedFailure)
    }

    @Test
    fun `onFailure invokes action only on Error and returns original Result`() {
        var capturedError: DataError? = null
        val failure: Result<String, DataError.Network> = Result.Error(DataError.Network.NO_INTERNET)
        val returned = failure.onFailure { capturedError = it }
        assertEquals(DataError.Network.NO_INTERNET, capturedError)
        assertEquals(failure, returned)

        var successCalled = false
        val success: Result<String, DataError.Network> = Result.Success("ok")
        val returnedSuccess = success.onFailure { successCalled = true }
        assertFalse(successCalled)
        assertEquals(success, returnedSuccess)
    }

    @Test
    fun `asEmptyResult converts Success to Unit and preserves Error`() {
        val success: Result<String, DataError.Network> = Result.Success("token")
        assertEquals(Result.Success(Unit), success.asEmptyResult())

        val failure: Result<String, DataError.Network> = Result.Error(DataError.Network.SERVER_ERROR)
        assertEquals(Result.Error(DataError.Network.SERVER_ERROR), failure.asEmptyResult())
    }

    @Test
    fun `chaining onSuccess onFailure asEmptyResult preserves flow`() {
        var onSuccessRan = false
        var onFailureRan = false
        val result = Result.Success("data")
            .onSuccess { onSuccessRan = true }
            .onFailure { onFailureRan = true }
            .asEmptyResult()

        assertTrue(onSuccessRan)
        assertFalse(onFailureRan)
        assertEquals(Result.Success(Unit), result)
    }
}
