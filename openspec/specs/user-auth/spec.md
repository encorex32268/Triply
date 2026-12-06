# user-auth Specification

## Purpose

Defines the end-to-end authentication flow (Intro, Login, Register), credential validation, keyboard-aware form behavior, remote API integration with token persistence, and core error/DI/navigation contracts for Triply.

## Requirements

### Requirement: Intro welcome screen and entry navigation
The system SHALL present an Intro screen as the initial unauthenticated entry point displaying a full-bleed hero image with a vertical canvas-dissolve scrim, brand wordmark, value proposition, a primary action to begin registration, and a secondary action to navigate to login.

#### Scenario: User chooses to start registration from Intro
- **WHEN** the user taps the primary "開始使用" CTA on the Intro screen
- **THEN** the app navigates to the Register screen

#### Scenario: User chooses to sign in from Intro
- **WHEN** the user taps the "已有帳號？登入" action on the Intro screen
- **THEN** the app navigates to the Login screen

### Requirement: User login with email and password
The system SHALL provide a Login screen with email and password fields, without a forgot-password control, that validates input, calls `POST /auth/login`, persists the returned token pair and email on success, and navigates to the authenticated destination or displays a localized error.

#### Scenario: Successful login navigates to authenticated destination
- **WHEN** the user enters a valid email and password, taps "登入", and the backend returns a token pair
- **THEN** the system persists the access token, refresh token, and email, clears the auth back stack, and navigates to the authenticated Home destination

#### Scenario: Invalid email or failed API call shows localized feedback
- **WHEN** the user submits an invalid email or the login request fails with a network or server error
- **THEN** the system displays a localized error banner without navigating away from Login

#### Scenario: User switches from Login to Register
- **WHEN** the user taps the "建立帳號" action on the Login screen
- **THEN** the app navigates to the Register screen

### Requirement: User registration with password rules and confirmation
The system SHALL provide a Register screen with email, password, and confirm-password fields that evaluates password rules (`>= 9` chars, uppercase, lowercase, digit) and password match in real time, gates submission until valid, calls `POST /auth/register`, and persists tokens on success.

#### Scenario: Password strength indicator reflects met rules in real time
- **WHEN** the user types into the password field on Register
- **THEN** the 4-segment strength indicator and rule checklist update immediately for length (`>= 9`), uppercase, lowercase, and digit rules

#### Scenario: Submit button remains disabled until all registration rules pass
- **WHEN** the email is invalid, any of the 4 password rules is unmet, or confirm password does not match
- **THEN** the "建立帳號" button is disabled and shows match status feedback when confirm password is non-empty

#### Scenario: Successful registration persists tokens and enters Home
- **WHEN** all registration fields are valid, the user taps "建立帳號", and `POST /auth/register` succeeds
- **THEN** the system persists the token pair and email, clears the auth back stack, and navigates to the authenticated Home destination

#### Scenario: User switches from Register to Login
- **WHEN** the user taps the "登入" action on the Register screen
- **THEN** the app navigates to the Login screen

### Requirement: Keyboard-aware form layout (IME push-up)
The Login and Register screens SHALL respond to software keyboard (IME) insets so that focusing any input field shifts and scrolls the form layout upward, keeping the focused field and primary submit action accessible without manual keyboard dismissal.

#### Scenario: Focusing a text field keeps form and submit button accessible
- **WHEN** the user focuses an email, password, or confirm-password field and the software keyboard appears
- **THEN** the form layout applies IME padding and scrolls smoothly so the active input and submit CTA remain reachable above the keyboard

### Requirement: Typed error handling, HTTP client, and token persistence
The system SHALL wrap all network and local storage outcomes in a typed `Result` without throwing expected exceptions across layers, map platform network/HTTP errors to `DataError.Network`, and persist authentication tokens and email in multiplatform DataStore.

#### Scenario: Network connectivity or HTTP error maps to typed DataError
- **WHEN** an auth API call fails due to offline state, timeout, 401/409/5xx HTTP status, or serialization failure
- **THEN** the data layer returns `Result.Error(DataError.Network.*)` and the presentation layer maps it to a localized user-facing message

#### Scenario: Auth tokens are persisted across layers
- **WHEN** login or registration succeeds
- **THEN** the repository stores `accessToken`, `refreshToken`, and `email` in DataStore before returning `Result.Success`

### Requirement: Type-safe navigation, Koin DI assembly, and post-auth placeholder
The system SHALL define type-safe `@Serializable` routes for `authGraph` wired in `:composeApp`, initialize Koin once per platform, resolve any persisted session on app startup, and route authenticated users directly to the `:feature:trips` navigation graph.

#### Scenario: Successful auth lands on Trips Home
- **WHEN** login or registration succeeds
- **THEN** `:composeApp` pops `authGraph` from the back stack and navigates to the `:feature:trips` Home destination

#### Scenario: App startup routes directly to Trips Home when session exists
- **WHEN** the app starts and `SessionRepository` returns an active persisted session
- **THEN** `:composeApp` uses the `:feature:trips` graph as the initial destination instead of `authGraph`
