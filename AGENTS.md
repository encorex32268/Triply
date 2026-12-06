# Triply Project Agent Guidelines

## Mandatory Pre-Work Rule

**STOP AND CHECK SKILLS FIRST**: Before designing, writing, or modifying any code, Gradle configuration, UI component, or test in this repository, you **MUST** consult the KMP Skills directory below and read the relevant `SKILL.md` file(s) in `.agents/skills/` before taking action.

Do not guess project conventions or improvise patterns when a matching KMP skill exists.

---

## KMP Skills Directory (`.agents/skills/`)

| Skill | Path | When to Read & Follow |
|---|---|---|
| `kmp-module-structure` | `.agents/skills/kmp-module-structure/SKILL.md` | Module layout, Clean Architecture dependency rules, Gradle 9 `:composeApp`/`:androidApp` split, `:build-logic` convention plugins, version catalog |
| `kmp-error-handling` | `.agents/skills/kmp-error-handling/SKILL.md` | `Result<T, E>`, `DataError`, `EmptyResult`, typed error mapping (`map`, `onSuccess`, `onFailure`) |
| `kmp-data-layer` | `.agents/skills/kmp-data-layer/SKILL.md` | Data sources, repositories, DTOs, mappers, Room entities/DAOs, Ktor `HttpClient`, safe calls, token storage, offline-first |
| `kmp-di-koin` | `.agents/skills/kmp-di-koin/SKILL.md` | Koin DI modules per layer, ViewModel injection, Android/iOS platform modules, `startKoin`, `koinViewModel()` |
| `kmp-presentation-mvi` | `.agents/skills/kmp-presentation-mvi/SKILL.md` | MVI `State`/`Action`/`Event`, ViewModel, Root/Screen composable split, UI models, `UiText`, `ObserveAsEvents`, `SavedStateHandle` |
| `kmp-navigation` | `.agents/skills/kmp-navigation/SKILL.md` | Type-safe Compose Navigation routes, feature nav graphs, cross-feature callbacks, `:composeApp` wiring |
| `kmp-compose-architecture` | `.agents/skills/kmp-compose-architecture/SKILL.md` | Screen-level Compose architecture: stability, recomposition, state ownership, side effects, lazy layouts, deferred state reads |
| `kmp-compose-components` | `.agents/skills/kmp-compose-components/SKILL.md` | Individual Compose UI components (buttons, cards, inputs, dialogs, previews, slots, design-system reuse; no Android-only APIs in `commonMain`) |
| `kmp-unit-testing` | `.agents/skills/kmp-unit-testing/SKILL.md` | Adversarial unit testing in `commonTest` (`kotlin.test`, AssertK, Turbine, fakes, `UnconfinedTestDispatcher`) |

---

## Project Quick Reference

- **Base Package**: `com.lihan.triply`
- **Target Platforms**: Android + iOS (`iosArm64`, `iosSimulatorArm64`)
- **Module Layout**:
  - `:build-logic` (`:build-logic:convention`) — Gradle 9 convention plugins (`com.lihan.triply.convention.*`)
  - `:androidApp` — thin Android application shell (`:composeApp` only)
  - `:composeApp` — shared KMP Compose composition root (exports `ComposeApp` iOS framework)
  - `:core:domain`, `:core:data`, `:core:presentation`, `:core:designsystem`
  - `:feature:<name>:domain`, `:feature:<name>:data`, `:feature:<name>:presentation`
- **Dependency Rules**:
  - `presentation` → own `domain`, `core:domain`, `core:presentation`, `core:designsystem`
  - `data` → own `domain`, `core:domain`, `core:data`
  - `domain` → `core:domain` only
  - Features **never** depend on each other; `:androidApp` depends only on `:composeApp`.
- **Verification Commands**:
  - Android build & unit tests: `./gradlew :androidApp:assembleDebug testAndroidHostTest`
  - iOS framework link: `DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer ./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64`
