# Proposal

## Why

The `user-auth` flow currently lands on a temporary `HomePlaceholderScreen` in `:composeApp`. Per the Notion `Triply Spec` (Home section), authenticated users need a dedicated Trips home experience to view their planned trips, log out with confirmation, resume active sessions automatically on app startup, and start a new trip choosing between AI planning and manual planning.

## What Changes

- **Core session abstraction**: Add `UserSession` and `SessionRepository` in `:core:domain` (`com.lihan.triply.core.domain.session`) backed by `DefaultSessionRepository(TokenStorage)` in `:core:data` so `:feature:trips` and `:composeApp` can read and clear the active session without cross-feature dependencies.
- **New `:feature:trips` module (`:feature:trips:domain`, `:feature:trips:data`, `:feature:trips:presentation`)**:
  - `domain`: `Trip`, `TripSource`, and `TripsRepository` contract (`observeTrips(): Flow<List<Trip>>`, `refreshTrips()`).
  - `data`: Local/mock `MockTripsRepository` backed by `MutableStateFlow<List<Trip>>` with sample Dusk Cinema trips (e.g., "京都 4 天" AI draft, "東京週末漫步 3 天" manual) and Koin `tripsDataModule`.
  - `presentation`: `TripListRoot` / `TripListScreen` (top bar with user email and logout icon button, logout confirmation dialog, planned trips list with empty state, and Floating Action Button to create a new trip), `CreateTripModeScreen` (AI planning vs Manual planning selection), `AiPlannerPlaceholderScreen`, `ManualPlannerPlaceholderScreen`, type-safe `tripsGraph`, Koin `tripsPresentationModule`, and localized `en` / `zh-rTW` strings.
- **App wiring and startup session check (`:composeApp`)**:
  - Register `tripsDataModule` and `tripsPresentationModule` in `InitKoin.kt`.
  - Update `App.kt` to resolve `SessionRepository.getActiveSession()` on startup (routing directly to `TripsGraphRoute` when a session exists, or `AuthGraphRoute` otherwise), wire `tripsGraph`, and handle logout by clearing the back stack back to `AuthGraphRoute`.
  - Remove the temporary `HomePlaceholderScreen.kt` / `HomePlaceholderRoute`.
- **Non-goals / deferred**: Real backend Trips REST API integration, full AI Chat planning conversation UI, and full manual multi-day itinerary editor.

## Capabilities

### New Capabilities

- `trips-home`: Authenticated Trips Home screen displaying user email, logout confirmation flow, startup session auto-resume, planned trips list with empty state, and New Trip entry leading to AI vs Manual planning mode selection and placeholders.

### Modified Capabilities

- `user-auth`: Replace the temporary `HomePlaceholderScreen` post-auth destination with `:feature:trips` (`TripsGraphRoute`) and add startup session resolution so signed-in users land directly on Trips Home.

## Impact

- `settings.gradle.kts` (include `:feature:trips:domain`, `:feature:trips:data`, `:feature:trips:presentation`)
- `:core:domain` & `:core:data` (`SessionRepository`, `UserSession`, `DefaultSessionRepository`, `coreDataModule`)
- `:feature:trips:domain`, `:feature:trips:data`, `:feature:trips:presentation` (new modules)
- `:composeApp` (`build.gradle.kts`, `InitKoin.kt`, `App.kt`, removal of `HomePlaceholderScreen.kt`)
