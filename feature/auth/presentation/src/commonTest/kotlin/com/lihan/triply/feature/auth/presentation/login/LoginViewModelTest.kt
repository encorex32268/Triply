package com.lihan.triply.feature.auth.presentation.login

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.lihan.triply.core.domain.DataError
import com.lihan.triply.core.domain.Result
import com.lihan.triply.core.presentation.UiText
import com.lihan.triply.feature.auth.domain.model.AuthTokens
import com.lihan.triply.feature.auth.domain.repository.AuthRepository
import com.lihan.triply.feature.auth.domain.validation.EmailValidator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import triply.feature.auth.presentation.generated.resources.Res
import triply.feature.auth.presentation.generated.resources.error_empty_password
import triply.feature.auth.presentation.generated.resources.error_invalid_email
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private class FakeAuthRepository : AuthRepository {
        var loginCallCount = 0
        var lastLoginEmail: String? = null
        var loginResult: Result<AuthTokens, DataError.Network> =
            Result.Success(AuthTokens("access", "refresh", "traveler@triply.app"))

        override suspend fun login(email: String, password: String): Result<AuthTokens, DataError.Network> {
            loginCallCount++
            lastLoginEmail = email
            return loginResult
        }

        override suspend fun register(
            email: String,
            password: String,
            confirmPassword: String,
        ): Result<AuthTokens, DataError.Network> = loginResult
    }

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state restores email from SavedStateHandle`() {
        val viewModel = LoginViewModel(
            savedStateHandle = SavedStateHandle(mapOf("login_email" to "restored@triply.app")),
            emailValidator = EmailValidator(),
            authRepository = FakeAuthRepository(),
        )
        assertEquals("restored@triply.app", viewModel.state.value.email)
    }

    @Test
    fun `invalid email sets error and does not call repository`() {
        val repo = FakeAuthRepository()
        val viewModel = LoginViewModel(SavedStateHandle(), EmailValidator(), repo)

        viewModel.onAction(LoginAction.OnEmailChange("not-an-email"))
        viewModel.onAction(LoginAction.OnPasswordChange("Triply2026"))
        viewModel.onAction(LoginAction.OnLoginClick)

        assertEquals(0, repo.loginCallCount)
        val error = viewModel.state.value.error as? UiText.Resource
        assertEquals(Res.string.error_invalid_email, error?.id)
    }

    @Test
    fun `empty password sets error and does not call repository`() {
        val repo = FakeAuthRepository()
        val viewModel = LoginViewModel(SavedStateHandle(), EmailValidator(), repo)

        viewModel.onAction(LoginAction.OnEmailChange("traveler@triply.app"))
        viewModel.onAction(LoginAction.OnLoginClick)

        assertEquals(0, repo.loginCallCount)
        val error = viewModel.state.value.error as? UiText.Resource
        assertEquals(Res.string.error_empty_password, error?.id)
    }

    @Test
    fun `toggle password visibility flips flag`() {
        val viewModel = LoginViewModel(SavedStateHandle(), EmailValidator(), FakeAuthRepository())
        assertFalse(viewModel.state.value.isPasswordVisible)

        viewModel.onAction(LoginAction.OnTogglePasswordVisibility)
        assertTrue(viewModel.state.value.isPasswordVisible)

        viewModel.onAction(LoginAction.OnTogglePasswordVisibility)
        assertFalse(viewModel.state.value.isPasswordVisible)
    }

    @Test
    fun `valid login trims email calls repository and emits LoginSuccess`() = runTest {
        val repo = FakeAuthRepository()
        val viewModel = LoginViewModel(SavedStateHandle(), EmailValidator(), repo)

        viewModel.events.test {
            viewModel.onAction(LoginAction.OnEmailChange("  traveler@triply.app  "))
            viewModel.onAction(LoginAction.OnPasswordChange("Triply2026"))
            viewModel.onAction(LoginAction.OnLoginClick)

            assertEquals("traveler@triply.app", repo.lastLoginEmail)
            assertEquals(1, repo.loginCallCount)
            assertFalse(viewModel.state.value.isLoading)
            assertNull(viewModel.state.value.error)
            assertEquals(LoginEvent.LoginSuccess("traveler@triply.app"), awaitItem())
        }
    }

    @Test
    fun `repository failure sets error and stops loading`() = runTest {
        val repo = FakeAuthRepository().apply {
            loginResult = Result.Error(DataError.Network.UNAUTHORIZED)
        }
        val viewModel = LoginViewModel(SavedStateHandle(), EmailValidator(), repo)

        viewModel.onAction(LoginAction.OnEmailChange("traveler@triply.app"))
        viewModel.onAction(LoginAction.OnPasswordChange("WrongPass1"))
        viewModel.onAction(LoginAction.OnLoginClick)

        assertFalse(viewModel.state.value.isLoading)
        assertNotNull(viewModel.state.value.error)
    }
}
