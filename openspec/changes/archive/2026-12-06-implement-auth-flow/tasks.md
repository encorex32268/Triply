# Tasks

## 1. Dependencies & Core Domain

- [x] 1.1 Add Ktor (`ktor-client-core`, `ktor-client-okhttp`, `ktor-client-darwin`, `ktor-client-content-negotiation`, `ktor-serialization-kotlinx-json`, `ktor-client-logging`), DataStore (`datastore-preferences-core`), `okio`, `kotlinx-coroutines-test`, and `turbine` to `gradle/libs.versions.toml` and verify Gradle sync resolves dependencies cleanly
- [x] 1.2 Implement `Result.kt` (`Error`, `Result`, `EmptyResult`, `map`, `onSuccess`, `onFailure`, `asEmptyResult`) and `DataError.kt` (`Network`, `Local`) in `core/domain/src/commonMain/kotlin/com/lihan/triply/core/domain/` with `commonTest` unit tests for all `Result` helpers; verify `./gradlew :core:domain:testAndroidHostTest` passes

## 2. Core Data & Presentation

- [x] 2.1 Implement Ktor `HttpClientFactory.kt`, `HttpClientExt.kt` (`safeCall`, `responseToResult`, `get`, `post`), `PlatformSafeCall.kt` (`expect`/`actual` for `androidMain` and `iosMain`), and `BaseUrl.kt` (`10.0.2.2:8080` / `localhost:8080`) in `:core:data` and verify `:core:data:compileAndroidMain` passes
- [x] 2.2 Implement `TokenStorage` + `DataStoreTokenStorage` + platform `createDataStore` (`androidMain` / `iosMain`) and `coreDataModule` / `coreDataPlatformModule` in `:core:data` and verify `:core:data:compileAndroidMain` passes
- [x] 2.3 Implement `UiText.kt`, `ObserveAsEvents.kt`, and `DataErrorToUiText.kt` with localized error strings (`values/strings.xml` and `values-zh-rTW/strings.xml`) in `:core:presentation` and verify `:core:presentation:compileAndroidMain` passes

## 3. Auth Domain & Data

- [x] 3.1 Implement `AuthTokens.kt`, `EmailValidator.kt`, `PasswordValidator.kt` (`PasswordValidationState` for 9+ chars, uppercase, lowercase, digit), and `AuthRepository.kt` in `:feature:auth:domain` with `commonTest` unit tests for `EmailValidator` and `PasswordValidator`; verify `./gradlew :feature:auth:domain:testAndroidHostTest` passes
- [x] 3.2 Implement `LoginRequestDto`, `RegisterRequestDto`, `AuthTokenResponseDto`, mappers, `KtorAuthRemoteDataSource`, `DefaultAuthRepository`, and `authDataModule` in `:feature:auth:data` with `commonTest` unit tests using fakes; verify `./gradlew :feature:auth:data:testAndroidHostTest` passes

## 4. Auth Presentation — Intro & Navigation

- [x] 4.1 Add localized Auth strings (`values/strings.xml` + `values-zh-rTW/strings.xml`) and a bundled dusk-cityscape hero image in `feature/auth/presentation/src/commonMain/composeResources/`
- [x] 4.2 Implement `AuthRoutes.kt` (`AuthGraphRoute`, `IntroRoute`, `LoginRoute`, `RegisterRoute`), `NavGraphBuilder.authGraph(...)`, and `authPresentationModule` in `:feature:auth:presentation`
- [x] 4.3 Implement `IntroScreen.kt` (hero image + `photoDissolveScrim` + `TriplyGlassPill` + `TriplyPrimaryButton` → Register + `TriplyTextButton` → Login) with Light/Dark and 2x font-scale `@Preview` functions; verify `:feature:auth:presentation:compileAndroidMain` passes

## 5. Auth Presentation — Login

- [x] 5.1 Implement `LoginState.kt`, `LoginAction.kt`, `LoginEvent.kt`, and `LoginViewModel.kt` (with `SavedStateHandle` email persistence and `EmailValidator` / `AuthRepository` integration, no forgot-password logic) in `:feature:auth:presentation`
- [x] 5.2 Implement `LoginScreen.kt` (`LoginRoot` + `LoginScreen`) with `TriplyBackButton`, `TriplyTextField`, `TriplyPasswordTextField`, `TriplyFeedbackBanner`, IME push-up (`imePadding` + `verticalScroll` + `BringIntoViewRequester`), and multi-state `@Preview` functions (default, loading, error, Light & Dark, 2x font scale)
- [x] 5.3 Add `LoginViewModelTest` in `feature/auth/presentation/src/commonTest/` covering valid login, invalid email, repository error mapping, and password visibility toggle; verify `./gradlew :feature:auth:presentation:testAndroidHostTest` passes

## 6. Auth Presentation — Register

- [x] 6.1 Implement `RegisterState.kt`, `RegisterAction.kt`, `RegisterEvent.kt`, and `RegisterViewModel.kt` (with `SavedStateHandle`, live `PasswordValidator`, confirm-password match, and gated `canSubmit`) in `:feature:auth:presentation`
- [x] 6.2 Implement `RegisterScreen.kt` (`RegisterRoot` + `RegisterScreen`) with `TriplyBackButton`, email/password/confirm fields, `TriplyPasswordStrengthIndicator`, match status indicator, `TriplyFeedbackBanner`, IME push-up, and multi-state `@Preview` functions (empty, partial rules, valid, error, Light & Dark, 2x font scale)
- [x] 6.3 Add `RegisterViewModelTest` in `feature/auth/presentation/src/commonTest/` covering all 4 password rules, mismatch gating, successful registration, and error handling; verify `./gradlew :feature:auth:presentation:testAndroidHostTest` passes

## 7. App Wiring & Cross-Platform Verification

- [x] 7.1 Implement `InitKoin.kt` and `HomePlaceholderScreen.kt` in `:composeApp`, and update `App.kt` to wire `NavHost` with `authGraph` and `HomePlaceholderRoute` inside `TriplyTheme`
- [x] 7.2 Configure `TriplyApplication.kt` + `AndroidManifest.xml` (`INTERNET`, `usesCleartextTraffic="true"`, `windowSoftInputMode="adjustResize"`) in `:androidApp`, and update `iOSApp.swift` (`InitKoinKt.doInitKoin(config: nil)`) + `Info.plist` (`NSAllowsLocalNetworking`) in `iosApp`
- [x] 7.3 Run `./gradlew :androidApp:assembleDebug testAndroidHostTest` and verify all Android builds and unit tests pass
- [x] 7.4 Run `DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer ./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64` and verify the iOS simulator framework links without errors
