# Proposal

## Why

Triply has its KMP module architecture and Dusk Cinema design system in place, but `:core:domain`, `:core:data`, `:core:presentation`, and `:feature:auth:*` remain empty scaffolds with no networking, token persistence, dependency injection, or navigation. Implementing the end-to-end Auth flow (Intro, Login, Register) per `Triply Spec` establishes the shared core foundations and delivers the first user-facing feature flow.

## What Changes

- **Core shared foundations**:
  - `:core:domain`: Add `Error`, `Result<D, E>`, `EmptyResult<E>`, `map`/`onSuccess`/`onFailure`/`asEmptyResult` extensions, and `DataError` (`Network`, `Local`).
  - `:core:data`: Add Ktor `HttpClientFactory` (OkHttp on Android, Darwin on iOS), `platformSafeCall` (`expect`/`actual`), `safeCall`/`responseToResult`/`HttpClient.post`, platform `DataStore<Preferences>` (`TokenStorage`), and `coreDataModule` + `coreDataPlatformModule`.
  - `:core:presentation`: Add `UiText` (`DynamicString`, `Resource`), `ObserveAsEvents`, and `DataError.toUiText()` with shared error string resources.
- **Auth feature (`:feature:auth:{domain,data,presentation}`)**:
  - `:feature:auth:domain`: Add `AuthTokens`, `AuthSession`, `AuthRepository`, `EmailValidator`, `PasswordValidator` (9+ chars, uppercase, lowercase, digit), and `PasswordValidationState`.
  - `:feature:auth:data`: Add Ktor request/response DTOs, mappers, `KtorAuthRemoteDataSource` (`POST /auth/login`, `POST /auth/register`), `DefaultAuthRepository` (persisting `TokenPair` and user email via `TokenStorage`), and `authDataModule`.
  - `:feature:auth:presentation`: Add **Intro** screen (hero image + Dusk Cinema dissolve scrim, primary "開始使用" → Register, secondary "已有帳號？登入" → Login), **Login** screen (email + password, no forgot-password link per `Triply Spec`, API call, error banner, link to Register, IME keyboard push-up), **Register** screen (email + password + 4-rule `TriplyPasswordStrengthIndicator` + confirm password + match indicator + gated "建立帳號" CTA + link to Login, IME keyboard push-up), type-safe `@Serializable` routes, `NavGraphBuilder.authGraph(...)`, `authPresentationModule`, and localized string resources (`values` + `values-zh-rTW`).
- **App wiring, platform setup & unit tests**:
  - `:composeApp`: Add `initKoin`, `NavHost` wiring `authGraph` and a temporary `HomePlaceholderRoute` (displaying the signed-in user email until `:feature:home` is built).
  - `:androidApp`: Add `TriplyApplication` calling `initKoin`, `INTERNET` permission, `usesCleartextTraffic="true"` for local dev, and `windowSoftInputMode="adjustResize"`.
  - `iosApp`: Call `InitKoinKt.doInitKoin(config: nil)` in `iOSApp.swift` and enable `NSAllowsLocalNetworking` in `Info.plist`.
  - Unit tests in `commonTest` covering `EmailValidator`, `PasswordValidator`, `LoginViewModel`, `RegisterViewModel`, and `DefaultAuthRepository`.

## Capabilities

### New Capabilities
- `user-auth`: End-to-end authentication flow (Intro, Login, Register), credential validation, keyboard-aware auth forms, `/auth/login` and `/auth/register` API integration with token persistence, core error/DI/navigation foundations, and temporary post-auth Home placeholder routing.

### Modified Capabilities
<!-- No existing specs in openspec/specs/ are modified. -->

## Impact

- **`gradle/libs.versions.toml`**: Add Ktor, DataStore, Okio, and Coroutines Test / Turbine dependencies.
- **Core modules**: `:core:domain`, `:core:data`, `:core:presentation`.
- **Feature modules**: `:feature:auth:domain`, `:feature:auth:data`, `:feature:auth:presentation`.
- **App shells**: `:composeApp` (`App.kt`, `InitKoin.kt`, `HomePlaceholderScreen.kt`), `:androidApp` (`TriplyApplication.kt`, `AndroidManifest.xml`), `iosApp` (`iOSApp.swift`, `Info.plist`).
