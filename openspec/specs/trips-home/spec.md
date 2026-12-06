# trips-home Specification

## Purpose

Defines the Trips Home experience for authenticated Triply users: displaying the signed-in email, logout confirmation and session clearing, startup session auto-resume, planned trips list with empty state, and the New Trip flow for choosing AI or manual planning.

## Requirements

### Requirement: Trips Home header and logout confirmation flow
The system SHALL display the signed-in user's email and a logout icon button (minimum 48dp touch target) in the Trips Home top bar, prompt for confirmation before logging out, and clear the persisted session upon confirmation.

#### Scenario: Trips Home displays user email and logout button
- **WHEN** an authenticated user views the Trips Home screen
- **THEN** the top bar displays the user's persisted email and a logout icon button with a localized accessibility description

#### Scenario: Tapping logout opens confirmation dialog
- **WHEN** the user taps the logout icon button on Trips Home
- **THEN** the system presents a confirmation dialog asking whether to log out

#### Scenario: Canceling logout keeps user on Trips Home
- **WHEN** the user dismisses or taps cancel in the logout confirmation dialog
- **THEN** the dialog closes, the persisted session remains intact, and the user stays on Trips Home

#### Scenario: Confirming logout clears session and returns to Auth
- **WHEN** the user confirms logout in the confirmation dialog
- **THEN** the system clears the persisted session, pops the Trips navigation graph from the back stack, and navigates to the Auth flow

### Requirement: Startup session resolution (auto-login)
The system SHALL check for an active persisted session on app startup before rendering the initial navigation destination, routing directly to Trips Home when a valid session exists or to Auth otherwise.

#### Scenario: App launches with an existing active session
- **WHEN** the user opens the app while an access token and user email are persisted in local storage
- **THEN** the app starts directly at the Trips Home destination without flashing the Intro screen

#### Scenario: App launches without an active session
- **WHEN** the user opens the app with no persisted access token or after logging out
- **THEN** the app starts at the Auth Intro destination

### Requirement: Planned trips list and empty state
The system SHALL observe and display the user's planned trips on Trips Home using Dusk Cinema cards with title, planning source badge ("AI 初稿" or "手動規劃"), departure date, and stop count, or render an empty state when no trips exist.

#### Scenario: Planned trips render in the home list
- **WHEN** the trips repository provides one or more planned trips
- **THEN** Trips Home renders each trip card with its title, planning source pill badge, departure summary, and stop count

#### Scenario: Empty state renders when no trips are planned
- **WHEN** the trips repository returns an empty list of trips
- **THEN** Trips Home displays a localized empty-state message inviting the user to create their first trip

#### Scenario: Local mock data source backs trips in this phase
- **WHEN** Trips Home loads trips in this change
- **THEN** the data layer serves sample trips from a local mock repository behind the domain `TripsRepository` contract without making backend HTTP calls

### Requirement: New trip entry and AI vs Manual mode selection
The system SHALL provide a Floating Action Button on Trips Home that navigates to a New Trip mode-selection screen where users choose between AI planning and manual planning, with each choice routing to its dedicated placeholder screen.

#### Scenario: Tapping Floating Action Button opens mode selection
- **WHEN** the user taps the "新增旅程" Floating Action Button on Trips Home
- **THEN** the app navigates to the Create Trip Mode selection screen

#### Scenario: User selects AI planning mode
- **WHEN** the user taps the "AI 規劃" option on the Create Trip Mode screen
- **THEN** the app navigates to the AI Planner placeholder screen

#### Scenario: User selects Manual planning mode
- **WHEN** the user taps the "手動規劃" option on the Create Trip Mode screen
- **THEN** the app navigates to the Manual Planner placeholder screen

#### Scenario: Non-root Trips screens provide visible back navigation
- **WHEN** the user is on the Create Trip Mode, AI Planner placeholder, or Manual Planner placeholder screen
- **THEN** a visible top-bar back button navigates back to the previous screen on both Android and iOS

### Requirement: Trips feature module architecture, KMP compliance, localization, and previews
The system SHALL implement `:feature:trips` across `:feature:trips:domain`, `:feature:trips:data`, and `:feature:trips:presentation` in `commonMain` with zero cross-feature dependencies, Koin DI wiring, localized `en` and `zh-rTW` strings, and multi-state `@Preview` functions.

#### Scenario: Trips screens support light and dark themes with localized strings
- **WHEN** Trips composables render in light or dark theme
- **THEN** all colors, typography, spacing, and icons resolve from `TriplyTheme` and `TriplyIcons` with strings loaded from common Compose resources
