package com.lihan.triply.feature.auth.presentation.register

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.lihan.triply.core.domain.DataError
import com.lihan.triply.core.domain.Result
import com.lihan.triply.feature.auth.domain.model.AuthTokens
import com.lihan.triply.feature.auth.domain.repository.AuthRepository
import com.lihan.triply.feature.auth.domain.validation.EmailValidator
import com.lihan.triply.feature.auth.domain.validation.PasswordValidator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class RegisterViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private class FakeAuthRepository : AuthRepository {
        var registerCallCount = 0
        var lastRegisterEmail: String? = null
        var registerResult: Result<AuthTokens, DataError.Network> =
            Result.Success(AuthTokens("access", "refresh", "new@triply.app"))

        override suspend fun login(email: String, password: String): Result<AuthTokens, DataError.Network> =
            registerResult

        override suspend fun register(
            email: String,
            password: String,
            confirmPassword: String,
        ): Result<AuthTokens, DataError.Network> {
            registerCallCount++
            lastRegisterEmail = email
            return registerResult
        }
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
    fun `initial state restores email and evaluates validity`() {
        val viewModel = RegisterViewModel(
            savedStateHandle = SavedStateHandle(mapOf("register_email" to "saved@triply.app")),
            emailValidator = EmailValidator(),
            passwordValidator = PasswordValidator(),
            authRepository = FakeAuthRepository(),
        )
        assertEquals("saved@triply.app", viewModel.state.value.email)
        assertTrue(viewModel.state.value.isEmailValid)
        assertFalse(viewModel.state.value.canSubmit)
    }

    @Test
    fun `canSubmit stays false until email, all 4 password rules, and confirm match pass`() {
        val viewModel = RegisterViewModel(
            SavedStateHandle(),
            EmailValidator(),
            PasswordValidator(),
            FakeAuthRepository(),
        )

        viewModel.onAction(RegisterAction.OnEmailChange("new@triply.app"))
        assertFalse(viewModel.state.value.canSubmit)

        viewModel.onAction(RegisterAction.OnPasswordChange("Triply2026"))
        assertTrue(viewModel.state.value.passwordValidation.isValid)
        assertFalse(viewModel.state.value.passwordsMatch)
        assertFalse(viewModel.state.value.canSubmit)

        viewModel.onAction(RegisterAction.OnConfirmPasswordChange("Triply202"))
        assertFalse(viewModel.state.value.passwordsMatch)
        assertFalse(viewModel.state.value.canSubmit)

        viewModel.onAction(RegisterAction.OnConfirmPasswordChange("Triply2026"))
        assertTrue(viewModel.state.value.passwordsMatch)
        assertTrue(viewModel.state.value.canSubmit)
    }

    @Test
    fun `changing password after confirm password updates passwordsMatch`() {
        val viewModel = RegisterViewModel(
            SavedStateHandle(),
            EmailValidator(),
            PasswordValidator(),
            FakeAuthRepository(),
        )

        viewModel.onAction(RegisterAction.OnPasswordChange("Triply2026"))
        viewModel.onAction(RegisterAction.OnConfirmPasswordChange("Triply2026"))
        assertTrue(viewModel.state.value.passwordsMatch)

        viewModel.onAction(RegisterAction.OnPasswordChange("Triply2027"))
        assertFalse(viewModel.state.value.passwordsMatch)
    }

    @Test
    fun `valid registration trims email calls repository and emits RegisterSuccess`() = runTest {
        val repo = FakeAuthRepository()
        val viewModel = RegisterViewModel(
            SavedStateHandle(),
            EmailValidator(),
            PasswordValidator(),
            repo,
        )

        viewModel.events.test {
            viewModel.onAction(RegisterAction.OnEmailChange("  new@triply.app  "))
            viewModel.onAction(RegisterAction.OnPasswordChange("Triply2026"))
            viewModel.onAction(RegisterAction.OnConfirmPasswordChange("Triply2026"))
            viewModel.onAction(RegisterAction.OnRegisterClick)

            assertEquals("new@triply.app", repo.lastRegisterEmail)
            assertEquals(1, repo.registerCallCount)
            assertFalse(viewModel.state.value.isLoading)
            assertEquals(RegisterEvent.RegisterSuccess("new@triply.app"), awaitItem())
        }
    }

    @Test
    fun `repository conflict error sets error and keeps loading false`() = runTest {
        val repo = FakeAuthRepository().apply {
            registerResult = Result.Error(DataError.Network.CONFLICT)
        }
        val viewModel = RegisterViewModel(
            SavedStateHandle(),
            EmailValidator(),
            PasswordValidator(),
            repo,
        )

        viewModel.onAction(RegisterAction.OnEmailChange("new@triply.app"))
        viewModel.onAction(RegisterAction.OnPasswordChange("Triply2026"))
        viewModel.onAction(RegisterAction.OnConfirmPasswordChange("Triply2026"))
        viewModel.onAction(RegisterAction.OnRegisterClick)

        assertFalse(viewModel.state.value.isLoading)
        assertNotNull(viewModel.state.value.error)
    }
}
