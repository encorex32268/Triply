# Tasks

## 1. Core Session Abstraction

- [x] 1.1 Add `UserSession` and `SessionRepository` in `:core:domain` (`com.lihan.triply.core.domain.session`) and verify `:core:domain` compiles
- [x] 1.2 Implement `DefaultSessionRepository(TokenStorage)` in `:core:data`, bind `SessionRepository` in `coreDataModule`, and verify `DefaultSessionRepositoryTest` in `commonTest` passes (covering active session present, missing/blank token, and `clearSession()`)

## 2. Trips Module Scaffolding

- [x] 2.1 Register `:feature:trips:domain`, `:feature:trips:data`, and `:feature:trips:presentation` in `settings.gradle.kts`
- [x] 2.2 Create `build.gradle.kts` for `:feature:trips:domain` (`convention.kmp.library`), `:feature:trips:data` (`convention.kmp.library`), and `:feature:trips:presentation` (`convention.cmp.feature`) and verify Gradle project sync succeeds

## 3. Trips Domain & Mock Data Layer

- [x] 3.1 Define `Trip`, `TripSource`, and `TripsRepository` (`observeTrips(): Flow<List<Trip>>`, `refreshTrips()`) in `:feature:trips:domain`
- [x] 3.2 Implement `MockTripsRepository` and `tripsDataModule` in `:feature:trips:data` with Dusk Cinema sample trips, and verify `MockTripsRepositoryTest` in `commonTest` passes

## 4. Trips Presentation Layer

- [x] 4.1 Add localized string resources (`values/strings.xml` and `values-zh-rTW/strings.xml`) in `:feature:trips:presentation` for Trips Home, logout dialog, empty state, mode selection, and placeholder screens
- [x] 4.2 Create `TripUi` model and `Trip.toTripUi()` mapper, `TripListState`, `TripListAction`, `TripListEvent`, and `TripListViewModel` in `:feature:trips:presentation`, and verify `TripListViewModelTest` in `commonTest` passes (loading session email, observing trips, logout dialog open/dismiss, logout confirmation clearing session and emitting `LoggedOut`)
- [x] 4.3 Implement `TripListRoot` and `TripListScreen` (top bar with user email + 48dp logout icon button, logout confirmation dialog, `LazyColumn` trip cards with source badge and metadata, empty state, Floating Action Button, and dark/light/empty/dialog `@Preview`s)
- [x] 4.4 Implement `CreateTripModeScreen` (top bar with `TriplyBackButton`, "AI 規劃" and "手動規劃" choice cards, and dark/light `@Preview`s)
- [x] 4.5 Implement `AiPlannerPlaceholderScreen` and `ManualPlannerPlaceholderScreen` with `TriplyBackButton`, upcoming badge, and dark/light `@Preview`s
- [x] 4.6 Define `TripsRoutes.kt` (`TripsGraphRoute`, `TripListRoute`, `CreateTripModeRoute`, `AiPlannerPlaceholderRoute`, `ManualPlannerPlaceholderRoute`, `NavGraphBuilder.tripsGraph`) and `tripsPresentationModule` in `:feature:trips:presentation`

## 5. App Integration & Cleanup

- [x] 5.1 Add `:feature:trips:domain`, `:feature:trips:data`, and `:feature:trips:presentation` dependencies to `composeApp/build.gradle.kts` and register `tripsDataModule` and `tripsPresentationModule` in `InitKoin.kt`
- [x] 5.2 Update `App.kt` to resolve `SessionRepository.getActiveSession()` on startup, wire `tripsGraph` (replacing `HomePlaceholderRoute`), handle `onAuthSuccess` → `TripsGraphRoute` and `onLoggedOut` → `AuthGraphRoute` with back-stack pop, and delete `HomePlaceholderScreen.kt`

## 6. Verification

- [x] 6.1 Run `./gradlew :androidApp:assembleDebug testAndroidHostTest` and verify Android build and all unit tests pass
- [x] 6.2 Run `DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer ./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64` and verify the iOS framework links cleanly
