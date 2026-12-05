# Design

## Context

See `proposal.md` — Why for motivation.

Current repository state:
- Root project `Triply` (`com.lihan.triply`) with Gradle `9.9.3`, AGP `9.3.1`, Kotlin `2.4.21`, Compose Multiplatform `1.13.0`, Material3 `1.13.0`, Lifecycle `2.11.0`, Activity Compose `1.13.0`.
- Two modules: `:androidApp` (Android application, `JVM_11`, `minSdk = 24`, `compileSdk = 37` with `minorApiLevel = 1`, `targetSdk = 37`) and `:shared` (KMP library targeting `android`, `iosArm64`, `iosSimulatorArm64`, exporting iOS framework `Shared`).
- `iosApp` (`iosApp/iosApp/ContentView.swift` and `iosApp/iosApp.xcodeproj/project.pbxproj`) imports `Shared` and invokes `./gradlew :shared:embedAndSignAppleFrameworkForXcode`.
- In AGP `9.3.1`, `KotlinMultiplatformAndroidLibraryExtension` uses `compileSdk { version = release(...) { minorApiLevel = ... } }`, `androidResources { enable = true }`, `withHostTest { isIncludeAndroidResources = true }`, `withDeviceTestBuilder { sourceSetTreeName = "test" }`, and `androidRuntimeClasspath(libs.compose.uiTooling)`.

## Goals / Non-Goals

**Goals:**
- Establish `:build-logic:convention` with 6 convention plugins (`android.application`, `android.application.compose`, `cmp.application`, `kmp.library`, `cmp.library`, `cmp.feature`) under `com.lihan.triply.convention`.
- Migrate `:shared` → `:composeApp` and update `:androidApp` and `iosApp` to link `ComposeApp`.
- Create `:core:{domain,data,presentation,designsystem}` and `:feature:auth:{domain,data,presentation}` modules with strict Clean Architecture dependency boundaries.
- Centralize versions, libraries, bundles, and convention plugin aliases in `gradle/libs.versions.toml` with `TYPESAFE_PROJECT_ACCESSORS` enabled.

**Non-Goals:**
- Implementing `auth` business logic, UI screens, network endpoints, or Room entities (this change establishes module structure and build/DI/navigation wiring only).
- Adding Desktop (`jvm("desktop")`) target — deferred until desktop support is requested.
- Adding `room` / `:feature:auth:database` or `buildkonfig` convention plugins — deferred until local database schemas or `local.properties` API keys are required.

## Decisions

### 1. Preserve existing toolchain and adapt convention plugins to AGP 9.3.1 DSL
- **Decision**: Keep Gradle `9.9.3`, AGP `9.3.1`, Kotlin `2.4.21`, and CMP `1.13.0`, and adapt `KotlinMultiplatform.kt` to AGP 9.3.1's `KotlinMultiplatformAndroidLibraryExtension` API (`compileSdk { version = release(...) { minorApiLevel = ... } }`, `androidResources { enable = true }`, `withHostTest { isIncludeAndroidResources = true }`, `withDeviceTestBuilder`). Align JVM target to `JVM_17` across `:build-logic`, `:androidApp`, and KMP Android targets.
- **Alternatives considered**: Downgrading AGP/Kotlin to match template snippet versions, or keeping `JVM_11` in `:androidApp` while `:build-logic` uses `JVM_17`. Rejected because downgrading breaks existing wrapper/IDE compatibility and mixed JVM targets cause bytecode/toolchain mismatches.

### 2. Android + iOS targets only (defer Desktop)
- **Decision**: Configure `android` (via `KotlinMultiplatformAndroidLibraryExtension`) and `iosArm64` + `iosSimulatorArm64` in `KotlinMultiplatform.kt` and `KotlinIosTargets.kt`, matching the existing `:shared` module and `iosApp` Xcode project.
- **Alternatives considered**: Adding `jvm("desktop")` and `iosX64()` immediately. Rejected to avoid unused target compilation overhead when `desktopApp` does not exist.

### 3. Defer `room` and `buildkonfig` convention plugins
- **Decision**: Omit `RoomConventionPlugin` (`:feature:auth:database`) and `BuildKonfigConventionPlugin` in this structural setup.
- **Alternatives considered**: Creating `BuildKonfigConventionPlugin` now. Rejected because `BuildKonfigConventionPlugin` throws an `IllegalStateException` when `API_KEY` is missing in `local.properties`, which would break clean builds before any API key is configured.

### 4. Migrate `:shared` to `:composeApp` with `ComposeApp` iOS framework
- **Decision**: Rename/move `:shared` to `:composeApp` applying `convention.cmp.application`, exporting static framework `ComposeApp`. Update `:androidApp` to depend on `projects.composeApp` and `iosApp` (`ContentView.swift` + `project.pbxproj`) to import `ComposeApp` and run `:composeApp:embedAndSignAppleFrameworkForXcode`.
- **Alternatives considered**: Keeping `:shared` name. Rejected to align with the `kmp-module-structure` convention where `:composeApp` is the KMP Compose composition root and `:androidApp` is the thin Android shell.

### 5. Convention plugin namespace and module dependency graph
- **Decision**: Use package `com.lihan.triply.convention` and plugin IDs `com.lihan.triply.convention.<name>` (`android.application`, `android.application.compose`, `cmp.application`, `kmp.library`, `cmp.library`, `cmp.feature`).
- **Module Dependency Graph**:
  - `:androidApp` → `:composeApp`
  - `:composeApp` → `:core:{domain,data,presentation,designsystem}`, `:feature:auth:{domain,data,presentation}`
  - `:feature:auth:presentation` (`cmp.feature`) → `:feature:auth:domain`, `:core:domain`, `:core:presentation`, `:core:designsystem`
  - `:feature:auth:data` (`kmp.library`) → `:feature:auth:domain`, `:core:domain`, `:core:data`
  - `:feature:auth:domain` (`kmp.library`) → `:core:domain`
  - `:core:presentation` (`cmp.library`) → `:core:domain`
  - `:core:designsystem` (`cmp.library`) → (self-contained or `:core:domain` if needed)
  - `:core:data` (`kmp.library`) → `:core:domain`
  - `:core:domain` (`kmp.library`) → (no internal module dependencies)

## Risks / Trade-offs

- **AGP 9.3.1 / Kotlin 2.4.21 plugin artifact compatibility in `:build-logic`** → Verify `compileOnly` coordinates (`android-gradlePlugin`, `kotlin-gradlePlugin`, `compose-gradlePlugin`) resolve cleanly with `validatePlugins { enableStricterValidation = true; failOnWarning = true }` during `:build-logic` compilation.
- **iOS Xcode build phase breakage during `:shared` → `:composeApp` rename** → Update `iosApp/iosApp/ContentView.swift` and `iosApp/iosApp.xcodeproj/project.pbxproj` in the same step as removing `:shared`, and verify via `./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64`.
- **Configuration cache & `TYPESAFE_PROJECT_ACCESSORS`** → Keep `org.gradle.configuration-cache=true` in `gradle.properties` and verify `./gradlew projects` and `./gradlew :androidApp:assembleDebug` succeed with configuration cache enabled.

## Migration Plan

1. Centralize dependencies and plugin aliases in `gradle/libs.versions.toml`; configure `settings.gradle.kts`, `gradle.properties`, and root `build.gradle.kts`.
2. Create `:build-logic:convention` with helper extensions and the 6 convention plugins.
3. Migrate `:shared` → `:composeApp`, update `:androidApp` and `iosApp`, and remove `:shared`.
4. Scaffold `:core:*` and `:feature:auth:*` modules and wire them into `:composeApp`.
5. Run Gradle verification (`projects`, `:androidApp:assembleDebug`, `testAndroidHostTest`, `:composeApp:linkDebugFrameworkIosSimulatorArm64`).
- **Rollback**: Git revert restores `:shared` and original Gradle files cleanly since no runtime data or persistent state is altered.
