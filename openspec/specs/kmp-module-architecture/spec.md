# kmp-module-architecture Specification

## Purpose

Defines the Gradle 9 feature-layered Kotlin Multiplatform module architecture, convention plugin hierarchy, dependency rules, centralized version catalog, and cross-platform build/test/preview contracts for Triply.

## Requirements

### Requirement: 3-tier KMP convention plugins in build-logic
The project SHALL provide an included `:build-logic` Gradle build containing convention plugins for base KMP libraries, Compose Multiplatform libraries, Compose feature presentation modules, the KMP Compose application module, and the Android application shell.

#### Scenario: Applying base KMP library convention plugin
- **WHEN** a non-Compose KMP module applies the `convention-kmp-library` plugin
- **THEN** the module configures Android KMP library and iOS (`iosArm64`, `iosSimulatorArm64`) targets, serialization, JVM 17 target, and common test support without duplicating boilerplate

#### Scenario: Applying Compose feature convention plugin
- **WHEN** a feature presentation module applies the `convention-cmp-feature` plugin
- **THEN** the module inherits Compose Multiplatform and base KMP configuration and automatically receives `:core:presentation`, `:core:designsystem`, DI, lifecycle, and navigation dependencies

### Requirement: Gradle 9 composeApp and androidApp split with iOS integration
The project SHALL separate `:androidApp` (thin Android application shell) from `:composeApp` (shared KMP Compose library module) and export the iOS framework named `ComposeApp` consumed by `iosApp`.

#### Scenario: Android shell delegates to composeApp
- **WHEN** `:androidApp` is built
- **THEN** `:androidApp` depends only on `:composeApp` and hosts only the Android application entry point, manifest, and Android-specific application configuration

#### Scenario: iOS app links ComposeApp framework
- **WHEN** `iosApp` builds its Kotlin framework phase or Swift sources
- **THEN** Xcode invokes `:composeApp:embedAndSignAppleFrameworkForXcode` and `ContentView.swift` imports `ComposeApp`

### Requirement: Feature-layered Clean Architecture module layout and dependency boundaries
The project SHALL organize shared foundations under `:core:{domain,data,presentation,designsystem}` and the `auth` feature under `:feature:auth:{domain,data,presentation}` with strict unidirectional layer dependencies and zero cross-feature dependencies.

#### Scenario: Domain layer isolation
- **WHEN** `:core:domain` or `:feature:auth:domain` declares dependencies
- **THEN** `:feature:auth:domain` depends only on `:core:domain` and never on `data`, `presentation`, or any other feature module

#### Scenario: Data and presentation layer dependencies
- **WHEN** `:feature:auth:data` or `:feature:auth:presentation` declares dependencies
- **THEN** `:feature:auth:data` depends only on `:feature:auth:domain`, `:core:domain`, and `:core:data`, and `:feature:auth:presentation` depends only on `:feature:auth:domain`, `:core:domain`, `:core:presentation`, and `:core:designsystem`

#### Scenario: Composition root wiring
- **WHEN** `:composeApp` assembles the application
- **THEN** `:composeApp` wires `:core` and `:feature:auth` modules together for shared UI, navigation, and dependency injection

### Requirement: Centralized version catalog and type-safe project accessors
All dependency versions, library coordinates, bundles, and convention plugin IDs SHALL be declared in `gradle/libs.versions.toml` with `TYPESAFE_PROJECT_ACCESSORS` enabled in `settings.gradle.kts`.

#### Scenario: Submodule references sibling module
- **WHEN** a KMP module declares a dependency on another project module
- **THEN** it uses type-safe project accessors (`projects.<module>`) without hardcoded version strings in module build files

### Requirement: KMP test source sets and Android Compose preview tooling
All KMP library modules SHALL enable Android host and device test source sets with `*UiTest` and `*IntegrationTest` excluded from host JVM test tasks, and Compose-enabled KMP modules SHALL configure Android Compose preview tooling via `androidMain` and `androidRuntimeClasspath`.

#### Scenario: Host JVM tests exclude UI and integration tests
- **WHEN** `testAndroidHostTest` runs on a KMP module
- **THEN** `commonTest` and `androidHostTest` unit tests execute while `*UiTest` and `*IntegrationTest` classes are excluded from the host JVM task

#### Scenario: Android previews render in KMP Compose modules
- **WHEN** a Compose-enabled KMP module declares `@Preview` composables
- **THEN** Compose UI tooling is available without using `debugImplementation` in KMP source sets
