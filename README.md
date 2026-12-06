# Triply

A Kotlin Multiplatform (KMP) and Compose Multiplatform trip-planning application targeting **Android** and **iOS**.

## Screenshots (Android)

### Authentication Flow

| Intro | Login | Register |
| :---: | :---: | :---: |
| <img src="./screenshots/android/01_intro.png" width="220" alt="Intro Screen" /> | <img src="./screenshots/android/02_login.png" width="220" alt="Login Screen" /> | <img src="./screenshots/android/03_register.png" width="220" alt="Register Screen" /> |

### Trips & Planning Flow

| Trip List | Create Trip Mode | AI Trip Planner | Manual Trip Planner |
| :---: | :---: | :---: | :---: |
| <img src="./screenshots/android/04_trip_list.png" width="200" alt="Trip List Screen" /> | <img src="./screenshots/android/05_create_trip_mode.png" width="200" alt="Create Trip Mode Screen" /> | <img src="./screenshots/android/06_ai_planner.png" width="200" alt="AI Trip Planner Screen" /> | <img src="./screenshots/android/07_manual_planner.png" width="200" alt="Manual Trip Planner Screen" /> |

## Project Structure

- **`:androidApp`** — Android application entry point
- **`:composeApp`** — Shared Compose Multiplatform root, navigation wiring, and Koin initialization (exports `ComposeApp` framework for iOS)
- **`iosApp/`** — iOS Xcode project hosting the shared Compose UI
- **`:core:*`** — Shared foundational modules (`:core:domain`, `:core:data`, `:core:presentation`, `:core:designsystem`)
- **`:feature:auth:*`** — Authentication feature (`domain`, `data`, `presentation`)
- **`:feature:trips:*`** — Trips home & planning mode feature (`domain`, `data`, `presentation`)
- **`:build-logic`** — Gradle 9 convention plugins (`com.lihan.triply.convention.*`)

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
