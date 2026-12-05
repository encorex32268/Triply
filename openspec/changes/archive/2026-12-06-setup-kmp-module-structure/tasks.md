# Tasks

## 1. Version Catalog & Root Gradle Configuration

- [x] 1.1 Update `gradle/libs.versions.toml` with project config versions (`projectApplicationId`, `projectVersionName`, `projectMinSdkVersion`, `projectTargetSdkVersion`, `projectCompileSdkVersion`, `projectCompileSdkMinorVersion`, `projectVersionCode`), Gradle plugin `compileOnly` library coordinates (`android-gradlePlugin`, `kotlin-gradlePlugin`, `compose-gradlePlugin`), Koin/Navigation/Lifecycle/Serialization/Compose/Desugar dependencies, bundles (`koin-common`), and `convention-*` plugin aliases; verify TOML syntax parses cleanly
- [x] 1.2 Update `gradle.properties` to add `kotlin.mpp.enableCInteropCommonization=true` and verify existing configuration-cache/caching properties remain intact
- [x] 1.3 Update `settings.gradle.kts` to enable `TYPESAFE_PROJECT_ACCESSORS`, add `includeBuild("build-logic")` in `pluginManagement`, and declare `:composeApp`, `:androidApp`, `:core:{domain,data,presentation,designsystem}`, and `:feature:auth:{domain,data,presentation}` (removing `:shared`); verify `settings.gradle.kts` references match planned module paths
- [x] 1.4 Update root `build.gradle.kts` to declare all plugins (`androidApplication`, `androidMultiplatformLibrary`, `composeMultiplatform`, `composeCompiler`, `kotlinMultiplatform`, `kotlinSerialization`) with `apply false` and verify no plugin is applied at the root

## 2. Build-Logic Convention Plugins

- [x] 2.1 Create `build-logic/settings.gradle.kts`, `build-logic/gradle.properties`, and `build-logic/convention/build.gradle.kts` registering the 6 convention plugins (`androidApplication`, `androidApplicationCompose`, `cmpApplication`, `kmpLibrary`, `cmpLibrary`, `cmpFeature`) under `com.lihan.triply.convention.*` with `validatePlugins` enabled; verify `./gradlew :build-logic:convention:check` passes
- [x] 2.2 Implement convention helpers in `build-logic/convention/src/main/kotlin/com/lihan/triply/convention/`: `ProjectExt.kt`, `PathUtil.kt`, `KotlinAndroid.kt`, `AndroidCompose.kt`, `KotlinMultiplatform.kt` (adapted to AGP 9.3.1 `KotlinMultiplatformAndroidLibraryExtension`, `JVM_17`, `withHostTest`, `withDeviceTestBuilder`, and `*UiTest`/`*IntegrationTest` host test exclusions), `KotlinAndroidTarget.kt`, and `KotlinIosTargets.kt`; verify helpers compile cleanly
- [x] 2.3 Implement the 6 convention plugin classes (`AndroidApplicationConventionPlugin`, `AndroidApplicationComposeConventionPlugin`, `CmpApplicationConventionPlugin`, `KmpLibraryConventionPlugin`, `CmpLibraryConventionPlugin`, `CmpFeatureConventionPlugin`) in `build-logic/convention/src/main/kotlin/` with `androidMain` + `androidRuntimeClasspath` Compose tooling; verify `:build-logic:convention:validatePlugins` passes with zero warnings

## 3. Migrate `:shared` to `:composeApp` & Update App Shells

- [x] 3.1 Create `:composeApp` (`composeApp/build.gradle.kts` applying `libs.plugins.convention.cmp.application`), move `App.kt`, `MainViewController.kt`, `Platform.kt`, `Platform.android.kt`, `Platform.ios.kt`, `Greeting.kt`, `GreetingUtil.kt`, resources, and existing tests from `shared/src/` into `composeApp/src/`, update Compose resource package imports if needed, and remove `shared/`; verify `:composeApp` compiles for Android and iOS
- [x] 3.2 Update `androidApp/build.gradle.kts` to apply `libs.plugins.convention.android.application.compose` and depend only on `projects.composeApp`; verify `:androidApp:assembleDebug` succeeds
- [x] 3.3 Update `iosApp/iosApp/ContentView.swift` to `import ComposeApp` and `iosApp/iosApp.xcodeproj/project.pbxproj` to invoke `./gradlew :composeApp:embedAndSignAppleFrameworkForXcode`; verify `./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64` produces `ComposeApp.framework`

## 4. Scaffold `:core` Modules

- [x] 4.1 Create `:core:domain` (`core/domain/build.gradle.kts` with `convention.kmp.library`) and minimal `commonMain` package directory under `com.lihan.triply.core.domain`; verify `:core:domain` compiles
- [x] 4.2 Create `:core:data` (`core/data/build.gradle.kts` with `convention.kmp.library`, depending on `projects.core.domain`) and minimal `commonMain` package directory under `com.lihan.triply.core.data`; verify `:core:data` compiles
- [x] 4.3 Create `:core:presentation` (`core/presentation/build.gradle.kts` with `convention.cmp.library`, depending on `projects.core.domain`) and minimal `commonMain` package directory under `com.lihan.triply.core.presentation`; verify `:core:presentation` compiles
- [x] 4.4 Create `:core:designsystem` (`core/designsystem/build.gradle.kts` with `convention.cmp.library`) and minimal `commonMain` package directory under `com.lihan.triply.core.designsystem`; verify `:core:designsystem` compiles

## 5. Scaffold `:feature:auth` Modules & Wire into `:composeApp`

- [x] 5.1 Create `:feature:auth:domain` (`feature/auth/domain/build.gradle.kts` with `convention.kmp.library`, depending only on `projects.core.domain`) and minimal `commonMain` package directory under `com.lihan.triply.feature.auth.domain`; verify `:feature:auth:domain` compiles
- [x] 5.2 Create `:feature:auth:data` (`feature/auth/data/build.gradle.kts` with `convention.kmp.library`, depending on `projects.feature.auth.domain`, `projects.core.domain`, and `projects.core.data`) and minimal `commonMain` package directory under `com.lihan.triply.feature.auth.data`; verify `:feature:auth:data` compiles
- [x] 5.3 Create `:feature:auth:presentation` (`feature/auth/presentation/build.gradle.kts` with `convention.cmp.feature`, depending on `projects.feature.auth.domain` and `projects.core.domain`) and minimal `commonMain` package directory under `com.lihan.triply.feature.auth.presentation`; verify `:feature:auth:presentation` compiles
- [x] 5.4 Wire `:core:*` and `:feature:auth:*` dependencies into `composeApp/build.gradle.kts`; verify Gradle dependency resolution succeeds with no cross-feature dependencies

## 6. Integration Verification

- [x] 6.1 Run `./gradlew projects` and verify all expected modules (`:androidApp`, `:composeApp`, `:core:*`, `:feature:auth:*`) are registered without `:shared`
- [x] 6.2 Run `./gradlew :androidApp:assembleDebug` and `./gradlew testAndroidHostTest` and verify both pass with configuration cache enabled
- [x] 6.3 Run `./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64` and verify the `ComposeApp` iOS framework links cleanly
