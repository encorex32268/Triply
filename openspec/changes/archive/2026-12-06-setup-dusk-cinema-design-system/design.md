# Design

## Context

`:core:designsystem` is a Kotlin Multiplatform Compose library module (`convention-cmp-library`) targeting Android (`minSdk 24`) and iOS (`iosArm64`, `iosSimulatorArm64`) with `compose.components.resources` enabled. Currently it contains no source files or resources, and `:composeApp` uses an unstyled `MaterialTheme`. All visual specifications—dual dark/light palettes, 9-level typography scale, 4dp spacing grid, corner radii, Dusk Cinema photo dissolve scrim, 16 vector icons, and core UI primitives—are defined in `design/design-system.html`. See `proposal.md` for motivation and `specs/design-system/spec.md` for behavioral contracts.

## Goals / Non-Goals

**Goals:**
- Provide a clean, Material 3-aligned theme (`TriplyTheme`) with `TriplyExtendedColors` and `TriplySpacing` exposed via `CompositionLocal`s so feature modules never hardcode colors, dimensions, or typography.
- Bundle `Plus Jakarta Sans` font weights (`Regular`, `Medium`, `SemiBold`, `Bold`) and all 16 vector drawable icons in `:core:designsystem`'s `commonMain/composeResources/` so Android and iOS share identical typography and iconography.
- Build Material 3-based, state-hoisted, accessible UI components with `graphicsLayer {}` animations and complete multi-state `@Preview` coverage in `commonMain`.

**Non-Goals:**
- Implementing feature screens (Intro, Login, SignUp, Home) — those belong to `:feature:auth` and future feature modules.
- Bundling full CJK `.ttf` font files (~20–30MB per weight) inside the app binary; system CJK fallback (`PingFang TC` on iOS, `Noto Sans CJK TC` on Android) handles Traditional Chinese glyphs.
- Implementing Backdrop/RenderEffect blur on Android < 31; glass surfaces use `glassFill` + `1.dp` `hairline` border as specified in `design/design-system.html`.

## Decisions

### 1. Package & File Structure under `:core:designsystem`
Place all public design system APIs under `com.lihan.triply.core.designsystem`:
- `theme/`:
  - `Color.kt`: `internal` palette hex constants (`DuskCinema*`, `MorningMist*`), `@Immutable data class TriplyExtendedColors`, `LocalTriplyColors`, and `DarkColorScheme` / `LightColorScheme` mappings.
  - `Type.kt`: `@Composable fun rememberTriplyTypography(): Typography` loading `Plus Jakarta Sans` (`Res.font.plus_jakarta_sans_*`) and mapping all 9 levels from `design/design-system.html` to M3 `Typography` slots (`displayLarge` 31sp, `headlineLarge` 27sp, `headlineMedium` 25sp, `titleLarge` 22sp, `titleMedium` 19sp, `bodyLarge` 15sp, `bodyMedium` 14.5sp, `labelLarge` 13sp, `labelSmall` 12sp).
  - `Shape.kt`: `TriplyShapes` (`Shapes`) + `TriplyRadius` constants (`SmallChip = 10.dp`, `Toast = 12.dp`, `GlassInput = 14.dp`, `SectionCard = 20.dp`, `PhotoTripCard = 24.dp`, `Pill = CircleShape`).
  - `Spacing.kt`: `@Immutable data class TriplySpacing` (`xs = 4.dp`, `sm = 8.dp`, `md = 12.dp`, `lg = 16.dp`, `xl = 20.dp`, `xxl = 24.dp`, `formHorizontal = 28.dp`, `section = 32.dp`, `safeTopReserve = 48.dp`) + `LocalTriplySpacing`.
  - `TriplyTheme.kt`: `TriplyTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit)` and `object TriplyTheme` providing `colors` (`TriplyExtendedColors`) and `spacing` (`TriplySpacing`).
- `icon/`:
  - `TriplyIcons.kt`: `object TriplyIcons` exposing all 16 icons as `val <Name>: Painter @Composable get() = painterResource(Res.drawable.ic_<name>)`.
- `components/`:
  - `TriplyButtons.kt`: `TriplyPrimaryButton`, `TriplyGlassButton`, `TriplyTextButton`, `TriplyBackButton`.
  - `TriplyTextField.kt`: `TriplyTextField`, `TriplyPasswordTextField`.
  - `TriplyPasswordStrengthIndicator.kt`: `PasswordRuleItem` + `TriplyPasswordStrengthIndicator`.
  - `TriplyFeedbackBanner.kt`: `TriplyFeedbackType` (`Error`, `Info`, `Success`, `Warning`) + `TriplyFeedbackBanner`.
  - `TriplySurfaces.kt`: `TriplyGlassPill`, `TriplyCard`, and `Modifier.photoDissolveScrim()`.

**Alternative considered**: Putting extended colors into `MaterialTheme.colorScheme` only (e.g., repurposing `tertiaryContainer` for `glassFill`). Rejected because semantic slots like `hairline`, `glassFill`, `inkMuted`, `success`, `warning`, and `info` would become ambiguous across dark/light themes; `TriplyExtendedColors` keeps M3 slots clean while exposing exact Dusk Cinema tokens.

### 2. Material 3 Base Mapping for Components
- `TriplyPrimaryButton` wraps `Button` (`heightIn(min = 52.dp)`, `CircleShape`, `ctaBg`/`ctaInk`, optional loading `CircularProgressIndicator`, press-scale via `graphicsLayer {}`).
- `TriplyGlassButton` wraps `OutlinedButton` (`heightIn(min = 46.dp)`, `CircleShape`, `glassFill` container, `1.dp` `hairline` border, optional leading `Painter` icon).
- `TriplyTextButton` wraps `TextButton`.
- `TriplyBackButton` wraps `IconButton` (preserving default 48dp touch target) with `TriplyIcons.ChevronLeft` and localized `contentDescription`.
- `TriplyTextField` and `TriplyPasswordTextField` wrap `OutlinedTextField` (`14.dp` shape, `glassFill` container, `hairline` unfocused border, `onSurface` focused border, `error` border, optional external label, and `IconButton` eye toggle in `trailingIcon`).
- `TriplyCard` wraps `Surface` / `Card` (`20.dp` shape, `surface` container, `1.dp` `hairline` border).
- `TriplyGlassPill` wraps `Surface` (`CircleShape`, `glassFill`, `1.dp` `hairline` border).

### 3. Domain-Agnostic Password Strength Indicator
`design/design-system.html` shows 4 password rules (9+ chars, uppercase, lowercase, digit). Rather than embedding auth validation regexes inside `:core:designsystem`, `TriplyPasswordStrengthIndicator` accepts `rules: List<PasswordRuleItem>` where `data class PasswordRuleItem(val label: String, val isMet: Boolean)`. The indicator renders 4 progress segments (or `rules.size` segments) and highlights them in `inkPrimary` when partially met or `success` when all rules are met. `:feature:auth` will pass the domain-evaluated rule states.

### 4. Resource Visibility & Strings
Keep `:core:designsystem`'s generated `Res` internal to `:core:designsystem`. Icons are exposed via `TriplyIcons`, fonts via `TriplyTheme`, and shared component accessibility strings (`cd_navigate_back`, `cd_show_password`, `cd_hide_password`, `cd_loading`) live in `core/designsystem/src/commonMain/composeResources/values/strings.xml`.

## Risks / Trade-offs

- **Plus Jakarta Sans font download/bundling during implementation** → Download official static TTF weights (`Regular`, `Medium`, `SemiBold`, `Bold`) from Google Fonts / GitHub (`tokotype/PlusJakartaSans`) into `core/designsystem/src/commonMain/composeResources/font/`; verify both Android and iOS framework compilation pick up `Res.font.*`.
- **Material 3 `OutlinedTextField` minimum height & internal padding** → `OutlinedTextField` enforces M3 minimum touch/height defaults (~56dp) unless wrapped or configured with `heightIn(min = 50.dp)`. Use standard `OutlinedTextField` sizing/padding so text clipping never occurs at 2x font scale.
- **Line-height / font-scale overflow on fixed-height buttons** → Use `heightIn(min = 52.dp)` / `heightIn(min = 46.dp)` instead of rigid `height(...)` so 2x `fontScale` previews never clip button labels.
