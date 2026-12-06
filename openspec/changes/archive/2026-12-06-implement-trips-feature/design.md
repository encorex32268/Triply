# Design

## Context

The repository already implements `:core:domain`, `:core:data` (Ktor `HttpClient` + DataStore `TokenStorage`), `:core:presentation`, `:core:designsystem` (Dusk Cinema / Morning Mist `TriplyTheme`, `TriplyIcons`, `TriplyCard`, `TriplyGlassPill`, `TriplyBackButton`, `TriplyPrimaryButton`, `TriplyGlassButton`), and `:feature:auth:{domain,data,presentation}`. Currently `:composeApp` routes post-auth success to a temporary `HomePlaceholderScreen` and always starts at `AuthGraphRoute`. See `proposal.md` for motivation and `specs/trips-home/spec.md` / `specs/user-auth/spec.md` for behavioral contracts.

## Goals / Non-Goals

**Goals:**
- Introduce a clean `SessionRepository` abstraction in `:core:domain` / `:core:data` so `:feature:trips` and `:composeApp` can read the signed-in user's email, resolve startup session state, and clear tokens on logout without cross-feature dependencies.
- Build `:feature:trips:{domain,data,presentation}` following the same Clean Architecture, Gradle 9 convention plugins (`convention.kmp.library`, `convention.cmp.feature`), Koin DI, MVI, and type-safe Navigation patterns established in `:feature:auth`.
- Deliver the Trips Home screen (`TripListScreen`), logout confirmation dialog, planned trips list with empty state (backed by `MockTripsRepository`), Floating Action Button, `CreateTripModeScreen` (AI vs Manual), and dedicated placeholder screens (`AiPlannerPlaceholderScreen`, `ManualPlannerPlaceholderScreen`).
- Replace `HomePlaceholderScreen` in `:composeApp` with `tripsGraph` and startup session resolution.

**Non-Goals:**
- Real backend Trips REST API integration (`GET /trips`, `POST /trips`, `POST /auth/logout`) or Ktor Bearer token refresh interceptor (deferred until backend endpoints are connected).
- Full AI Chat conversation UI or full manual multi-day itinerary builder (both route to placeholder screens in this change).
- Trip detail / editing screens (clicking a trip card is a no-op or reserved callback for future changes).

## Decisions

### 1. Core Session Abstraction (`:core:domain` + `:core:data`)
- **`:core:domain`** (`com.lihan.triply.core.domain.session`):
  - `data class UserSession(val email: String, val accessToken: String)`
  - `interface SessionRepository`:
    - `suspend fun getActiveSession(): UserSession?`
    - `suspend fun clearSession()`
- **`:core:data`** (`com.lihan.triply.core.data.session`):
  - `DefaultSessionRepository(private val tokenStorage: TokenStorage) : SessionRepository`: `getActiveSession()` returns `UserSession(email, accessToken)` when both `getAccessToken()` and `getUserEmail()` are non-null and non-blank; `clearSession()` delegates to `tokenStorage.clearSession()`.
  - Bound in `coreDataModule`: `singleOf(::DefaultSessionRepository) { bind<SessionRepository>() }`.
- **Alternative considered**: Importing `:core:data`'s `TokenStorage` or `:feature:auth`'s `AuthRepository` directly in `:feature:trips:presentation`. Rejected because `:feature:trips:presentation` only depends on `:core:domain`, `:core:presentation`, `:core:designsystem`, and `:feature:trips:domain`—keeping `SessionRepository` in `:core:domain` preserves strict Clean Architecture layer boundaries and avoids cross-feature coupling.

### 2. `:feature:trips` 3-Layer Module Structure
- Registered in `settings.gradle.kts`: `:feature:trips:domain`, `:feature:trips:data`, `:feature:trips:presentation`.
- **`:feature:trips:domain`** (`convention.kmp.library`, depends on `:core:domain` + `kotlinx-coroutines-core`):
  - `model/Trip.kt`: `enum class TripSource { AI_DRAFT, MANUAL }` and `data class Trip(val id: String, val title: String, val destination: String, val departureDateLabel: String, val daysCount: Int, val stopsCount: Int, val source: TripSource)`.
  - `repository/TripsRepository.kt`: `fun observeTrips(): Flow<List<Trip>>` and `suspend fun refreshTrips(): Result<Unit, DataError.Network>`.
- **`:feature:trips:data`** (`convention.kmp.library`, depends on `:feature:trips:domain`, `:core:domain`, `koin-core`, `kotlinx-coroutines-core`):
  - `repository/MockTripsRepository.kt`: backed by `MutableStateFlow<List<Trip>>` pre-populated with realistic Dusk Cinema sample trips (e.g., "京都 4 天" with `AI_DRAFT`, "東京週末漫步 3 天" with `MANUAL`, "台北城市散步 2 天" with `AI_DRAFT`). `refreshTrips()` returns `Result.Success(Unit)`.
  - `di/TripsDataModule.kt`: `val tripsDataModule = module { singleOf(::MockTripsRepository) { bind<TripsRepository>() } }`.
  - **Alternative considered**: Calling Ktor `GET /trips` immediately with guessed DTOs. Rejected per user choice (A1) so UI/UX and navigation can be verified offline without blocking on `localhost:8080` Swagger availability; swapping `MockTripsRepository` for a Ktor+Room implementation later requires zero domain or presentation changes.

### 3. MVI & UI Architecture in `:feature:trips:presentation`
- Uses `convention.cmp.feature`, depending on `:feature:trips:domain` and `:core:domain`.
- **UI Model**: `TripUi(id, title, destination, departureDateLabel, daysCount, stopsCount, source: TripSource)` with `Trip.toTripUi()` mapper.
- **`TripListViewModel`** (`TripListState`, `TripListAction`, `TripListEvent`):
  - `TripListState(userEmail: String = "", trips: List<TripUi> = emptyList(), isLoading: Boolean = false, showLogoutDialog: Boolean = false)`:
    - Loads `sessionRepository.getActiveSession()?.email` on init and collects `tripsRepository.observeTrips()` into `trips`.
  - `TripListAction`: `OnLogoutClick`, `OnDismissLogoutDialog`, `OnConfirmLogout`.
  - `TripListEvent`: `LoggedOut` (one-time navigation side effect emitted after `sessionRepository.clearSession()` completes).
  - Plain click navigation (`onNewTripClick`) is invoked directly from `TripListScreen` without routing through `onAction` + `Event` per `kmp-presentation-mvi`.
- **`TripListScreen`** (`TripListRoot` + `TripListScreen` + multi-state `@Preview`s):
  - Top bar: signed-in `userEmail` (single-line ellipsized) on the left + `IconButton` with `TriplyIcons.LogOut` (48dp touch target, localized `contentDescription`) on the right.
  - Headline: "準備好下一段旅程了嗎？" (`Title / Home` style).
  - Content: `LazyColumn` of `TriplyCard` items showing `TriplyGlassPill` (`AI 初稿` with `TriplyIcons.Sparkles` or `手動規劃` with `TriplyIcons.Compass`), trip title, and metadata row (`departureDateLabel`, `stopsCount` stops), or a centered Dusk Cinema empty state card when `trips` is empty.
  - Floating Action Button: `ExtendedFloatingActionButton` (or `FloatingActionButton`) using `TriplyTheme.colors.ctaBg` / `TriplyTheme.colors.ctaInk` and `TriplyIcons.Plus` + "新增旅程".
  - Logout confirmation dialog: Material 3 `AlertDialog` styled with `TriplyTheme` surface/ink/hairline tokens, confirming before calling `OnConfirmLogout`.
- **`CreateTripModeScreen`** (stateless composable, no ViewModel):
  - Top bar with `TriplyBackButton` (visible on both Android and iOS) and title "新增旅程".
  - Two large interactive `TriplyCard` / option cards:
    1. **AI 規劃** (`TriplyIcons.Sparkles`, subtitle describing conversational AI itinerary generation) → navigates to `AiPlannerPlaceholderRoute`.
    2. **手動規劃** (`TriplyIcons.Compass` or `TriplyIcons.Plus`, subtitle describing step-by-step manual stop curation) → navigates to `ManualPlannerPlaceholderRoute`.
- **`AiPlannerPlaceholderScreen` & `ManualPlannerPlaceholderScreen`**:
  - Stateless Dusk Cinema placeholder screens with `TriplyBackButton`, `TriplyGlassPill("即將推出" / "Coming soon")`, and clear mode description.

### 4. Navigation & `:composeApp` Startup Session Resolution
- **`TripsRoutes.kt`** in `:feature:trips:presentation`:
  - `@Serializable data object TripsGraphRoute`
  - `@Serializable data object TripListRoute`
  - `@Serializable data object CreateTripModeRoute`
  - `@Serializable data object AiPlannerPlaceholderRoute`
  - `@Serializable data object ManualPlannerPlaceholderRoute`
  - `fun NavGraphBuilder.tripsGraph(navController: NavController, onLoggedOut: () -> Unit)`
- **`:composeApp` (`App.kt` & `InitKoin.kt`)**:
  - `InitKoin.kt`: add `tripsDataModule` and `tripsPresentationModule`.
  - `App.kt`: inject `SessionRepository` via `koinInject<SessionRepository>()`, resolve `startDestination` inside `LaunchedEffect(Unit)` (`TripsGraphRoute` if `getActiveSession() != null`, else `AuthGraphRoute`). While `startDestination == null`, render an empty `Box(Modifier.fillMaxSize().background(TriplyTheme.colors.canvas))` so Intro never flashes for signed-in users.
  - Wire `authGraph` `onAuthSuccess` → `navController.navigate(TripsGraphRoute) { popUpTo<AuthGraphRoute> { inclusive = true } }`.
  - Wire `tripsGraph` `onLoggedOut` → `navController.navigate(AuthGraphRoute) { popUpTo<TripsGraphRoute> { inclusive = true } }`.
  - Delete `HomePlaceholderScreen.kt`.

## Risks / Trade-offs

- **Mock data volatility** → `MockTripsRepository` resets to its default sample list on app restart. Acceptable for this change per user decision (A1); `TripsRepository` interface isolates presentation from future Ktor/Room replacement.
- **Local-only session check on startup** → `SessionRepository.getActiveSession()` checks token presence rather than validating token expiry against the backend. When Ktor `Auth` bearer refresh is added later, expired sessions can trigger refresh or redirect back to `AuthGraphRoute`.
- **Placeholder planning destinations** → Users tapping "AI 規劃" or "手動規劃" reach placeholder screens until the AI Chat and Manual Planner changes are implemented. Each placeholder clearly communicates its upcoming feature and provides back navigation.
