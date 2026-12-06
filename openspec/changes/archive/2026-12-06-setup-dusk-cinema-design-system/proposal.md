# Proposal

## Why

`:core:designsystem` is currently an empty module scaffolded by `setup-kmp-module-structure`, and `:composeApp` still uses the unstyled default `MaterialTheme`. Implementing the Dusk Cinema (dark) and Morning Mist (light) design system specified in `design/design-system.html` establishes a single source of truth for theme tokens, typography, vector icons, and reusable Material 3-based KMP UI primitives before building `:feature:auth` and subsequent features.

## What Changes

- Implement dual-theme color tokens (Dusk Cinema dark & Morning Mist light) mapped to Material 3 `ColorScheme` plus `TriplyExtendedColors` (`LocalTriplyColors`) for `glassFill`, `glassStrong`, `hairline`, `inkMuted`, `elevated`, `success`, `danger`, `warning`, and `info`, exposed via `TriplyTheme`.
- Implement the 9-level `TriplyTypography` scale using `Plus Jakarta Sans` font resources bundled in `composeResources/font/` for Latin/numerals with platform system CJK fallback (`PingFang TC` on iOS / `Noto Sans CJK TC` on Android).
- Implement the 4dp-grid `TriplySpacing` scale (`4/8/12/16/20/24/28/32/48.dp`), `TriplyShapes` (`10/12/14/20/24.dp` + `CircleShape`), and Dusk Cinema surface helpers (`Modifier.photoDissolveScrim`, `TriplyGlassPill`, `TriplyCard`).
- Add all 16 vector drawable icons (`24x24`, `1.75` stroke, round cap/join) in `core/designsystem/src/commonMain/composeResources/drawable/` exposed via `TriplyIcons`.
- Build core Material 3-based design system components in `:core:designsystem`: `TriplyPrimaryButton`, `TriplyGlassButton`, `TriplyTextButton`, `TriplyBackButton`, `TriplyTextField`, `TriplyPasswordTextField`, `TriplyPasswordStrengthIndicator`, `TriplyFeedbackBanner`, `TriplyGlassPill`, and `TriplyCard`, each with complete multi-state `@Preview` coverage in `commonMain` (Light & Dark + distinct states) and shared string resources in `composeResources/values/strings.xml`.
- Wire `TriplyTheme` into `:composeApp` (`App.kt`) as the root theme wrapper.

## Capabilities

### New Capabilities
- `design-system`: Dusk Cinema / Morning Mist dual-theme tokens, typography, spacing/shapes/materials, 16-icon vector library, and Material 3-based reusable Compose Multiplatform UI components in `:core:designsystem`.

### Modified Capabilities
<!-- No existing specs in openspec/specs/ are modified. -->

## Impact

- **`:core:designsystem`**: Resource configuration in `build.gradle.kts` (if needed for public `Res` or package alignment), theme/icon/component Kotlin sources under `commonMain/kotlin/com/lihan/triply/core/designsystem/...`, and `commonMain/composeResources/{drawable,font,values}/...`.
- **`:composeApp`**: Root theme wiring in `composeApp/src/commonMain/kotlin/com/lihan/triply/App.kt`.
- **Unchanged**: `:core:domain`, `:core:data`, `:core:presentation`, `:feature:*`, and `:androidApp` require no modifications.
