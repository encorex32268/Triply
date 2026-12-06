# Tasks

## 1. Theme Foundation

- [x] 1.1 Download and add static `Plus Jakarta Sans` font files (`plus_jakarta_sans_regular.ttf`, `plus_jakarta_sans_medium.ttf`, `plus_jakarta_sans_semibold.ttf`, `plus_jakarta_sans_bold.ttf`) to `core/designsystem/src/commonMain/composeResources/font/` and verify `Res.font.*` generates cleanly during `:core:designsystem` compilation
- [x] 1.2 Implement `Color.kt`, `Spacing.kt`, `Shape.kt`, `Type.kt`, and `TriplyTheme.kt` under `core/designsystem/src/commonMain/kotlin/com/lihan/triply/core/designsystem/theme/` with all Dusk Cinema (dark) and Morning Mist (light) tokens, 9-level typography scale, 4dp-grid spacing, and corner radii; verify `:core:designsystem` compiles

## 2. Icon Library & Shared Resources

- [x] 2.1 Add all 16 vector drawable XMLs (`ic_chevron_left`, `ic_eye`, `ic_eye_off`, `ic_sparkles`, `ic_plus`, `ic_compass`, `ic_map_pin`, `ic_calendar`, `ic_clock`, `ic_plane`, `ic_search`, `ic_check`, `ic_alert_circle`, `ic_log_out`, `ic_sun`, `ic_moon`) with `24x24` viewport and `1.75` stroke round-cap/join in `core/designsystem/src/commonMain/composeResources/drawable/`
- [x] 2.2 Create `TriplyIcons.kt` in `core/designsystem/src/commonMain/kotlin/com/lihan/triply/core/designsystem/icon/` exposing all 16 icons as `Painter` `@Composable get()` properties and add shared accessibility strings (`cd_navigate_back`, `cd_show_password`, `cd_hide_password`, `cd_loading`) in `core/designsystem/src/commonMain/composeResources/values/strings.xml`; verify `:core:designsystem` compiles

## 3. Surface & Material Helpers

- [x] 3.1 Implement `TriplySurfaces.kt` (`Modifier.photoDissolveScrim`, `TriplyGlassPill`, `TriplyCard`) in `core/designsystem/src/commonMain/kotlin/com/lihan/triply/core/designsystem/components/` using Material 3 `Surface` and theme tokens
- [x] 3.2 Add `@Preview` functions in `TriplySurfaces.kt` covering Light and Dark themes (plus long-text / 2x font scale where applicable) and verify compilation

## 4. Button Components

- [x] 4.1 Implement `TriplyButtons.kt` (`TriplyPrimaryButton`, `TriplyGlassButton`, `TriplyTextButton`, `TriplyBackButton`) in `core/designsystem/src/commonMain/kotlin/com/lihan/triply/core/designsystem/components/` wrapping Material 3 `Button`, `OutlinedButton`, `TextButton`, and `IconButton` with `graphicsLayer {}` press-scale animation and 48dp touch targets
- [x] 4.2 Add `@Preview` functions in `TriplyButtons.kt` for every distinct state (default, loading, disabled, with/without icon, Light & Dark, 2x font scale) and verify compilation

## 5. Input & Validation Components

- [x] 5.1 Implement `TriplyTextField.kt` (`TriplyTextField`, `TriplyPasswordTextField`) wrapping Material 3 `OutlinedTextField` with glass styling, error states, and state-hoisted password visibility toggle
- [x] 5.2 Implement `TriplyPasswordStrengthIndicator.kt` (`PasswordRuleItem`, `TriplyPasswordStrengthIndicator`) and `TriplyFeedbackBanner.kt` (`TriplyFeedbackType`, `TriplyFeedbackBanner`) with semantic colors and zero hardcoded domain strings
- [x] 5.3 Add `@Preview` functions for `TriplyTextField`, `TriplyPasswordTextField`, `TriplyPasswordStrengthIndicator`, and `TriplyFeedbackBanner` covering every distinct state (empty, filled, error, password hidden/visible, 0/2/4 rules met, error/info/success/warning banners, Light & Dark, 2x font scale) and verify compilation

## 6. Root Wiring & Cross-Platform Verification

- [x] 6.1 Update `composeApp/src/commonMain/kotlin/com/lihan/triply/App.kt` to wrap its root UI in `TriplyTheme`
- [x] 6.2 Run `./gradlew :androidApp:assembleDebug testAndroidHostTest` and verify all Android builds and unit tests pass
- [x] 6.3 Run `DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer ./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64` and verify the iOS simulator framework links without errors
