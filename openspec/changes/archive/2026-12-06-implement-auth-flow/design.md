# Design

## Context

`:core:domain`, `:core:data`, `:core:presentation`, and `:feature:auth:{domain,data,presentation}` are currently empty module scaffolds created by `setup-kmp-module-structure`, while `:core:designsystem` already provides the Dusk Cinema / Morning Mist theme (`TriplyTheme`), `TriplyIcons`, and M3-based UI primitives (`TriplyPrimaryButton`, `TriplyGlassButton`, `TriplyTextField`, `TriplyPasswordTextField`, `TriplyPasswordStrengthIndicator`, `TriplyFeedbackBanner`, `TriplyBackButton`, `TriplyGlassPill`, `Modifier.photoDissolveScrim`). See `proposal.md` for motivation and `specs/user-auth/spec.md` for behavioral contracts.

## Goals / Non-Goals

**Goals:**
- Establish reusable KMP core foundations (`Result`/`DataError` in `:core:domain`, Ktor `HttpClient` + `platformSafeCall` + DataStore `TokenStorage` in `:core:data`, `UiText` + `ObserveAsEvents` + `DataError.toUiText()` in `:core:presentation`) following the repository's KMP skills.
- Deliver Intro, Login, and Register screens in `:feature:auth` with MVI (`State`/`Action`/`Event`), `SavedStateHandle` form survival, IME push-up behavior, type-safe Navigation, Koin DI, and `commonTest` unit tests.
- Provide a temporary `HomePlaceholderScreen` in `:composeApp` so login/registration completion can be verified end-to-end before `:feature:home` exists.

**Non-Goals:**
- Forgot-password UI or API flow (explicitly excluded by Notion `Triply Spec`).
- Home trip list, logout confirmation dialog, and AI Chat screens (deferred to subsequent feature changes).
- Ktor Bearer auto-refresh interceptor for authenticated endpoints (tokens are persisted now; `Auth` bearer refresh wiring will be added when protected endpoints are introduced).

## Decisions

### 1. Core Foundations Layout
- **`:core:domain`** (`com.lihan.triply.core.domain`):
  - `Result.kt`: `interface Error`, `sealed interface Result<out D, out E : Error>`, `typealias EmptyResult<E> = Result<Unit, E>`, `map`, `onSuccess`, `onFailure`, `asEmptyResult`.
  - `DataError.kt`: `sealed interface DataError : Error` with `enum class Network` (`BAD_REQUEST`, `REQUEST_TIMEOUT`, `UNAUTHORIZED`, `FORBIDDEN`, `NOT_FOUND`, `CONFLICT`, `TOO_MANY_REQUESTS`, `NO_INTERNET`, `PAYLOAD_TOO_LARGE`, `SERVER_ERROR`, `SERVICE_UNAVAILABLE`, `SERIALIZATION`, `UNKNOWN`) and `enum class Local` (`DISK_FULL`, `NOT_FOUND`, `UNKNOWN`).
- **`:core:data`** (`com.lihan.triply.core.data`):
  - `network/PlatformSafeCall.kt`: `expect suspend fun <T> platformSafeCall(...)` (`androidMain` catching `UnknownHostException`, `UnresolvedAddressException`, `ConnectException`, `SocketTimeoutException`, `HttpRequestTimeoutException`, `SerializationException`; `iosMain` catching `DarwinHttpRequestException` mapped via `NSURLErrorDomain`, `UnresolvedAddressException`, `HttpRequestTimeoutException`, `SerializationException`).
  - `network/HttpClientExt.kt`: `safeCall`, `responseToResult`, `HttpClient.get`, `HttpClient.post`, `constructRoute(route, baseUrl)`.
  - `network/HttpClientFactory.kt`: Ktor `HttpClient(engine)` with `ContentNegotiation` (`Json { ignoreUnknownKeys = true; encodeDefaults = true }`), `Logging`, and `defaultRequest { contentType(ContentType.Application.Json) }`.
  - `network/BaseUrl.kt`: `expect val defaultBaseUrl: String` (`http://10.0.2.2:8080` in `androidMain` for Android emulator host loopback; `http://localhost:8080` in `iosMain` for iOS simulator).
  - `local/TokenStorage.kt`: interface + `DataStoreTokenStorage(dataStore: DataStore<Preferences>)` storing `accessToken`, `refreshToken`, and `userEmail`, plus `expect fun createDataStore(...)` / `createAuthDataStore`.
  - `di/CoreDataModule.kt`: `coreDataModule` + `expect val coreDataPlatformModule: Module`.
- **`:core:presentation`** (`com.lihan.triply.core.presentation`):
  - `UiText.kt`: `DynamicString`, `Resource(id: StringResource, args: Array<Any>)`, `asString()`, `asStringAsync()`.
  - `ObserveAsEvents.kt`: `LaunchedEffect(flow, lifecycleOwner)` collecting with `repeatOnLifecycle(Lifecycle.State.STARTED)` on `Dispatchers.Main.immediate`.
  - `DataErrorToUiText.kt`: `fun DataError.toUiText(): UiText` backed by `core/presentation/src/commonMain/composeResources/values/strings.xml` (+ `values-zh-rTW/strings.xml`).

**Alternative considered**: Putting `TokenStorage` inside `:feature:auth:data` only. Putting it in `:core:data` allows future `:feature:home` / Ktor `Auth` plugin to read tokens and clear session on logout without cross-feature dependencies.

### 2. Auth Feature Architecture (`:feature:auth`)
- **`:feature:auth:domain`**:
  - `model/AuthTokens.kt`: `data class AuthTokens(val accessToken: String, val refreshToken: String, val email: String)`
  - `validation/EmailValidator.kt`: trims and validates standard email format (`^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$`).
  - `validation/PasswordValidator.kt`: evaluates `hasMinLength` (`>= 9`), `hasUppercase`, `hasLowercase`, `hasDigit` into `PasswordValidationState(hasMinLength, hasUppercase, hasLowercase, hasDigit, isValid)`.
  - `repository/AuthRepository.kt`: `suspend fun login(email: String, password: String): Result<AuthTokens, DataError.Network>` and `suspend fun register(email: String, password: String, confirmPassword: String): Result<AuthTokens, DataError.Network>`.
- **`:feature:auth:data`**:
  - `dto/`: `@Serializable` `LoginRequestDto(email, password)`, `RegisterRequestDto(email, password, confirmPassword)`, `AuthTokenResponseDto(accessToken, refreshToken)`.
  - `remote/KtorAuthRemoteDataSource.kt`: calls `httpClient.post<LoginRequestDto, AuthTokenResponseDto>("/auth/login", ...)` and `httpClient.post<RegisterRequestDto, AuthTokenResponseDto>("/auth/register", ...)`.
  - `repository/DefaultAuthRepository.kt`: coordinates `AuthRemoteDataSource` and `TokenStorage.saveSession(...)`, returning `Result<AuthTokens, DataError.Network>`.
  - `di/AuthDataModule.kt`: `val authDataModule = module { singleOf(::KtorAuthRemoteDataSource); singleOf(::DefaultAuthRepository) { bind<AuthRepository>() } }`.
- **`:feature:auth:presentation`**:
  - `navigation/AuthRoutes.kt`: `@Serializable object AuthGraphRoute`, `IntroRoute`, `LoginRoute`, `RegisterRoute`, and `fun NavGraphBuilder.authGraph(navController: NavController, onAuthSuccess: (String) -> Unit)`.
  - **Intro**: `IntroScreen.kt` (no ViewModel; pure stateless UI with local bundled dusk-cityscape hero image + `Modifier.photoDissolveScrim(TriplyTheme.colors.canvas)` + `TriplyGlassPill` + `TriplyPrimaryButton("開始使用")` + `TriplyTextButton("登入")`).
  - **Login**: `LoginState` (`email`, `password`, `isPasswordVisible`, `isLoading`, `error: UiText?`), `LoginAction`, `LoginEvent` (`LoginSuccess(email)`), `LoginViewModel(savedStateHandle, emailValidator, authRepository)` persisting `email` in `SavedStateHandle`, `LoginScreen.kt` (`LoginRoot` + `LoginScreen` + multi-state `@Preview`s). No forgot-password UI per Notion spec.
  - **Register**: `RegisterState` (`email`, `password`, `confirmPassword`, `isPasswordVisible`, `isConfirmPasswordVisible`, `passwordValidation`, `isEmailValid`, `passwordsMatch`, `canSubmit`, `isLoading`, `error: UiText?`), `RegisterAction`, `RegisterEvent` (`RegisterSuccess(email)`), `RegisterViewModel(savedStateHandle, emailValidator, passwordValidator, authRepository)`, `RegisterScreen.kt` (`RegisterRoot` + `RegisterScreen` + multi-state `@Preview`s).
  - `di/AuthPresentationModule.kt`: `viewModelOf(::LoginViewModel)`, `viewModelOf(::RegisterViewModel)`.

### 3. Keyboard-Aware Form Layout (IME Push-Up)
Both `LoginScreen` and `RegisterScreen` must push/scroll upward when an input is focused so the user can immediately tap the submit button:
- Android `AndroidManifest.xml`: `android:windowSoftInputMode="adjustResize"` on `MainActivity`.
- Shared Compose layout: wrap screen content in `Scaffold` (or `Surface` with `TriplyTheme.colors.canvas`) + `Column(modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing).imePadding().verticalScroll(rememberScrollState()).padding(horizontal = TriplyTheme.spacing.formHorizontal))`.
- Use `BringIntoViewRequester` / `onFocusEvent` on text fields and `ImeAction.Next` / `ImeAction.Done` (`KeyboardActions(onDone = { onSubmit() })`) so focusing any field smoothly brings the field and primary CTA into view above the software keyboard on both Android and iOS.

### 4. Temporary Home Placeholder & Koin App Wiring
- In `:composeApp`:
  - `di/InitKoin.kt`: `fun initKoin(config: KoinAppDeclaration? = null)` assembling `coreDataModule`, `authDataModule`, and `authPresentationModule`.
  - `App.kt`: `NavHost(navController, startDestination = AuthGraphRoute)` with `authGraph(navController, onAuthSuccess = { email -> navController.navigate(HomePlaceholderRoute(email)) { popUpTo<AuthGraphRoute> { inclusive = true } } })` and `composable<HomePlaceholderRoute>` rendering a clean Dusk Cinema `HomePlaceholderScreen` displaying the signed-in email.
- Platform entry points:
  - `:androidApp`: `TriplyApplication : Application()` calling `initKoin { androidContext(this@TriplyApplication) }`, registered in `AndroidManifest.xml` with `android.permission.INTERNET` and `android:usesCleartextTraffic="true"` (for local `http://10.0.2.2:8080` dev server).
  - `iosApp`: `iOSApp.swift` calling `InitKoinKt.doInitKoin(config: nil)` in `init()`, and `Info.plist` adding `NSAppTransportSecurity -> NSAllowsLocalNetworking = true`.

## Risks / Trade-offs

- **Live Swagger schema differences (`http://localhost:8080/swagger-ui/index.html`)** → `AuthTokenResponseDto` uses `ignoreUnknownKeys = true` and clean `accessToken` / `refreshToken` fields matching `design/design-system.html`; if the live backend uses different field names or error payloads, only `:feature:auth:data` DTOs need adjustment.
- **Ktor / DataStore dependency resolution in Gradle 9 KMP** → Add exact compatible versions in `gradle/libs.versions.toml` and verify both `:androidApp:assembleDebug testAndroidHostTest` and `:composeApp:linkDebugFrameworkIosSimulatorArm64` pass.
- **Bundled Intro hero image** → Use a lightweight local JPEG/PNG drawable in `feature/auth/presentation/src/commonMain/composeResources/drawable/` so the Intro screen renders reliably offline without adding an image-loading dependency in this change.
