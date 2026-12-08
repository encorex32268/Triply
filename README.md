# Triply

A Kotlin Multiplatform (KMP) and Compose Multiplatform trip-planning application targeting **Android** and **iOS**.

Backend API: [triply-api](https://github.com/encorex32268/triply-api)

---

## Tech Stack & Highlights

- **Kotlin Multiplatform & Compose Multiplatform** (`Kotlin 2.4.21`, `Compose Multiplatform 1.13.0`, Material 3) targeting Android and iOS (`iosArm64`, `iosSimulatorArm64`)
- **Architecture**: Clean Architecture + MVI (`State` / `Action` / `Event`, Root/Screen composable split, typed `Result<T, DataError>` error handling)
- **Dependency Injection**: Koin `4.1.0` with layered KMP modules and platform-specific modules
- **Networking & Serialization**: Ktor Client `3.1.3` (OkHttp on Android, Darwin on iOS) + `kotlinx.serialization` `1.9.0`
- **Local Persistence**: AndroidX DataStore Preferences `1.1.4` + Okio `3.10.2`
- **Navigation**: Type-safe Compose Navigation `2.9.1` (`AuthGraphRoute`, `TripsGraphRoute`)
- **Build System**: Gradle `9.9.3` & AGP `9.3.1` with `:build-logic` convention plugins (`com.lihan.triply.convention.*`) and Type-Safe Project Accessors
- **Testing**: `kotlin.test`, `kotlinx-coroutines-test` (`1.10.2`), and Turbine `1.2.0` in `commonTest`

## Screenshots (Android)

### Authentication Flow

| Intro | Login | Register |
| :---: | :---: | :---: |
| <img src="./screenshots/android/01_intro.png" width="220" alt="Intro Screen" /> | <img src="./screenshots/android/02_login.png" width="220" alt="Login Screen" /> | <img src="./screenshots/android/03_register.png" width="220" alt="Register Screen" /> |

### Trips & Planning Flow

| Trip List | Create Trip Mode | AI Trip Planner | Manual Trip Planner |
| :---: | :---: | :---: | :---: |
| <img src="./screenshots/android/04_trip_list.png" width="200" alt="Trip List Screen" /> | <img src="./screenshots/android/05_create_trip_mode.png" width="200" alt="Create Trip Mode Screen" /> | <img src="./screenshots/android/06_ai_planner.png" width="200" alt="AI Trip Planner Screen" /> | <img src="./screenshots/android/07_manual_planner.png" width="200" alt="Manual Trip Planner Screen" /> |

## Screenshots (iOS)

| Intro | Login | Trip List |
| :---: | :---: | :---: |
| <img src="./screenshots/ios/01_intro.png" width="220" alt="iOS Intro Screen" /> | <img src="./screenshots/ios/02_login.png" width="220" alt="iOS Login Screen" /> | <img src="./screenshots/ios/03_trip_list.png" width="220" alt="iOS Trip List Screen" /> |

## Architecture & Module Structure

Features are strictly isolated by Clean Architecture layers (`domain`, `data`, `presentation`) and **never depend on each other**. `:build-logic` supplies convention plugins (`com.lihan.triply.convention.*`) across all modules.

```mermaid
flowchart TD
    androidApp[":androidApp"] --> composeApp[":composeApp"]
    iosApp["iosApp/ (Xcode)"] --> composeApp

    composeApp --> authPres[":feature:auth:presentation"]
    composeApp --> authData[":feature:auth:data"]
    composeApp --> authDomain[":feature:auth:domain"]

    composeApp --> tripsPres[":feature:trips:presentation"]
    composeApp --> tripsData[":feature:trips:data"]
    composeApp --> tripsDomain[":feature:trips:domain"]

    composeApp --> coreDS[":core:designsystem"]
    composeApp --> corePres[":core:presentation"]
    composeApp --> coreData[":core:data"]
    composeApp --> coreDomain[":core:domain"]

    authPres --> authDomain
    authPres --> corePres
    authPres --> coreDS
    authPres --> coreDomain
    authData --> authDomain
    authData --> coreData
    authData --> coreDomain
    authDomain --> coreDomain

    tripsPres --> tripsDomain
    tripsPres --> corePres
    tripsPres --> coreDS
    tripsPres --> coreDomain
    tripsData --> tripsDomain
    tripsData --> coreData
    tripsData --> coreDomain
    tripsDomain --> coreDomain

    corePres --> coreDomain
    coreData --> coreDomain
```

- **`:androidApp`** — Thin Android application shell depending only on `:composeApp`
- **`:composeApp`** — Shared Compose Multiplatform root, navigation wiring, and Koin initialization (exports `ComposeApp` framework for iOS)
- **`iosApp/`** — iOS Xcode project hosting the shared Compose UI
- **`:core:*`** — Shared foundational modules (`:core:domain`, `:core:data`, `:core:presentation`, `:core:designsystem`)
- **`:feature:auth:*`** — Authentication feature (`domain`, `data`, `presentation`)
- **`:feature:trips:*`** — Trips home & planning mode feature (`domain`, `data`, `presentation`)
- **`:build-logic`** — Gradle 9 convention plugins (`com.lihan.triply.convention.*`)

## Backend Integration & Roadmap

### Connecting to Local `triply-api`

The default Base URL is `http://localhost:8080`, configured via `expect` / `actual` in:
- `core/data/src/androidMain/kotlin/com/lihan/triply/core/data/network/BaseUrl.android.kt`
- `core/data/src/iosMain/kotlin/com/lihan/triply/core/data/network/BaseUrl.ios.kt`

When running [triply-api](https://github.com/encorex32268/triply-api) locally:
- **iOS Simulator**: Works out-of-the-box with `http://localhost:8080`.
- **Android Emulator**: Forward the port with `adb reverse tcp:8080 tcp:8080`, or update `defaultBaseUrl` in `BaseUrl.android.kt` to `http://10.0.2.2:8080`.
- **Physical Devices**: Update `defaultBaseUrl` to your host machine's LAN IP (e.g. `http://192.168.x.x:8080`).

### Roadmap

- [x] KMP / CMP multi-module setup & Gradle 9 `:build-logic` convention plugins
- [x] Shared design system (`:core:designsystem`) & MVI presentation foundation (`:core:presentation`)
- [x] Authentication flow (Intro, Login, Register) integrated with `triply-api` (`/auth/login`, `/auth/register`) & DataStore token persistence
- [x] Trips list, Create Trip Mode, and AI / Manual Planner entry screens (currently backed by `MockTripsRepository`)
- [ ] Trips API integration with `triply-api` (list, create, update, delete)
- [ ] Interactive AI Trip Planner & Manual Trip Planner flows
- [ ] Offline-first local caching & itinerary stop editing

## Build & Verification

- **Android build & unit tests**:
  ```bash
  ./gradlew :androidApp:assembleDebug testAndroidHostTest
  ```
- **iOS framework link**:
  ```bash
  DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer ./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64
  ```
- **iOS app**: Open `./iosApp` in Xcode and run on an iOS Simulator or device.
