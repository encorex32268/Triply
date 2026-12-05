# Proposal

## Why

Triply currently uses a single monolithic `:shared` KMP module alongside `:androidApp`, with no Gradle convention plugins, no Clean Architecture layer separation, and no feature boundaries. Establishing a Gradle 9 feature-layered KMP module architecture now—starting with `:core` foundations and the `:feature:auth` module—prevents coupling as features are built and ensures consistent Android and iOS build configuration.

## What Changes

- Introduce an included Gradle build `:build-logic` (`:build-logic:convention`) providing 3-tier KMP/Compose convention plugins (`kmp.library`, `cmp.library`, `cmp.feature`) and application plugins (`android.application`, `android.application.compose`, `cmp.application`) under `com.lihan.triply.convention`.
- **BREAKING**: Migrate `:shared` to `:composeApp` (exporting the iOS framework `ComposeApp` instead of `Shared`) to satisfy Gradle 9's mandatory `:composeApp` + `:androidApp` split, and update `iosApp` (`ContentView.swift` and `project.pbxproj`) and `:androidApp` accordingly.
- Scaffold shared foundation modules `:core:domain`, `:core:data`, `:core:presentation`, and `:core:designsystem` with strict Clean Architecture dependency boundaries.
- Scaffold the `auth` feature modules `:feature:auth:domain`, `:feature:auth:data`, and `:feature:auth:presentation` and wire them into `:composeApp`.
- Centralize all dependency versions, library/bundle definitions, and convention plugin IDs in `gradle/libs.versions.toml`, enable `TYPESAFE_PROJECT_ACCESSORS` in `settings.gradle.kts`, and align JVM target to `JVM_17` across modules.

## Capabilities

### New Capabilities
- `kmp-module-architecture`: Feature-layered Kotlin Multiplatform (Android + iOS) module structure, Gradle 9 convention plugins (`:build-logic`), `:composeApp` + `:androidApp` split, Clean Architecture dependency rules, centralized version catalog, and KMP test/preview configuration.

### Modified Capabilities
<!-- No existing specs in openspec/specs/. -->

## Impact

- **Root Gradle config**: `settings.gradle.kts`, `build.gradle.kts`, `gradle.properties`, `gradle/libs.versions.toml`
- **Build logic**: New `:build-logic:convention` included build
- **App shells**: `:androidApp` (`build.gradle.kts`), `:shared` replaced by `:composeApp`, `iosApp/iosApp/ContentView.swift`, `iosApp/iosApp.xcodeproj/project.pbxproj`
- **New modules**: `:core:domain`, `:core:data`, `:core:presentation`, `:core:designsystem`, `:feature:auth:domain`, `:feature:auth:data`, `:feature:auth:presentation`
