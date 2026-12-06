# design-system Specification

## Purpose

Defines the Dusk Cinema (dark) and Morning Mist (light) visual theme tokens, typography scale, spacing and shape system, vector icon library, and reusable cross-platform UI components for Triply.

## Requirements

### Requirement: Dual-theme color system (Dusk Cinema and Morning Mist)
The design system SHALL provide both Dusk Cinema (dark) and Morning Mist (light) color palettes mapped to Material 3 color slots and extended semantic tokens (`canvas`, `surface`, `elevated`, `inkPrimary`, `inkSecondary`, `inkMuted`, `ctaBg`, `ctaInk`, `glassFill`, `glassStrong`, `hairline`, `success`, `danger`, `warning`, `info`), selectable via theme configuration and accessible without hardcoded colors in UI components.

#### Scenario: Dark theme resolves Dusk Cinema tokens
- **WHEN** the theme is configured in dark mode
- **THEN** canvas resolves to `#0A0B0E`, surface to `#14161B`, elevated to `#1C1F26`, primary ink and CTA background to `#F7F5F0`, CTA ink to `#0A0B0E`, secondary ink to `#9CA3AF`, muted ink to `#6B7280`, glass fill to white at 6% alpha, glass strong to white at 12% alpha, hairline to white at 12% alpha, success to `#34D399`, danger to `#FB7185`, warning to `#FBBF24`, and info to `#60A5FA`

#### Scenario: Light theme resolves Morning Mist tokens
- **WHEN** the theme is configured in light mode
- **THEN** canvas resolves to `#F7F6F3`, surface to `#FFFFFF`, elevated to `#EFECE6`, primary ink and CTA background to `#0A0B0E`, CTA ink to `#F7F5F0`, secondary ink to `#52555E`, muted ink to `#7C808B`, glass fill to `#0A0B0E` at 4% alpha, glass strong to `#0A0B0E` at 8% alpha, hairline to `#0A0B0E` at 10% alpha, success to `#15803D`, danger to `#E11D48`, warning to `#B45309`, and info to `#2563EB`

### Requirement: 9-level typography scale with Plus Jakarta Sans
The design system SHALL provide a 9-level typography scale (`Display / Hero`, `Headline / Screen`, `Title / Home`, `Card Title`, `Wordmark / Nav`, `Body / Input & CTA`, `Body / Secondary`, `Label / Field`, `Caption / Micro`) using bundled Plus Jakarta Sans font weights with platform system CJK fallback.

#### Scenario: Display, headline, and title roles match design-system scale
- **WHEN** components render display, headline, title, or wordmark text styles
- **THEN** Display Hero uses 31sp/700 (LH 1.24, LS -0.02em), Headline Screen uses 27sp/700 (LH 1.26, LS -0.02em), Title Home uses 25sp/700 (LH 1.28, LS -0.02em), Card Title uses 22sp/700 (LH 1.30, LS -0.015em), and Wordmark Nav uses 19sp/700 (LH 1.20, LS 0.01em)

#### Scenario: Body, label, and caption roles match design-system scale
- **WHEN** components render body, label, or caption text styles
- **THEN** Body Input & CTA uses 15sp/600 (or 500 for input text, LH 1.50), Body Secondary uses 14.5sp/400 (LH 1.60), Label Field uses 13sp/500 (LH 1.40), and Caption Micro uses 12sp/500 (LH 1.35, LS 0.01em)

### Requirement: 4dp-grid spacing, corner radii, and Dusk Cinema surface materials
The design system SHALL expose a 4dp-grid spacing scale (`4`, `8`, `12`, `16`, `20`, `24`, `28`, `32`, `48.dp`), corner radius tokens (`10`, `12`, `14`, `20`, `24.dp`, and full pill), glass surface styling (`glassFill` with `1.dp` `hairline` border), and a vertical photo dissolve scrim transitioning smoothly into the active canvas color.

#### Scenario: Photo dissolve scrim blends photography into canvas
- **WHEN** a full-bleed hero image or trip card applies the photo dissolve scrim
- **THEN** a vertical gradient renders from `rgba(10,11,14,0.28)` at 0% through `rgba(10,11,14,0.10)` at 38% and `rgba(10,11,14,0.78)` at 78% to 100% of the active theme canvas color

### Requirement: 16-icon cross-platform vector library
The design system SHALL provide all 16 vector icons (`ChevronLeft`, `Eye`, `EyeOff`, `Sparkles`, `Plus`, `Compass`, `MapPin`, `Calendar`, `Clock`, `Plane`, `Search`, `Check`, `AlertCircle`, `LogOut`, `Sun`, `Moon`) as `24x24` `1.75` stroke round-cap/join vector drawables shared across Android and iOS.

#### Scenario: Consumer renders a design system icon
- **WHEN** a UI component references any of the 16 icons from the centralized icon registry
- **THEN** the icon renders from common Compose Multiplatform vector drawable resources without platform-specific asset duplication

### Requirement: Material 3-based button and navigation primitives
The design system SHALL provide Material 3-based button primitives—primary pill CTA (52dp height, default/loading/disabled states), secondary glass pill button (46dp height, optional leading icon, default/disabled states), text action button, and back navigation icon button—with minimum 48dp touch targets and localized accessibility descriptions.

#### Scenario: Primary button renders loading and disabled states
- **WHEN** the primary pill CTA is in a loading or disabled state
- **THEN** user clicks are suppressed, visual opacity or progress feedback reflects the inactive/loading state, and press scale animations execute without triggering recomposition per frame

#### Scenario: Back button preserves 48dp touch target
- **WHEN** the back navigation button is rendered in a top bar or auth shell
- **THEN** it uses an `IconButton` with a 48dp minimum touch target and a non-null localized `contentDescription`

### Requirement: Material 3-based input, validation, and feedback components
The design system SHALL provide glass-styled text input fields, password input fields with state-hoisted visibility toggle, a 4-segment password strength indicator with rule checklist, a semantic feedback banner (error, info, success, warning), a glass pill badge, and a surface card container.

#### Scenario: Password visibility toggle updates state and accessibility label
- **WHEN** the user toggles password visibility in the password input field
- **THEN** the visibility callback fires to the caller, the masked/unmasked visual transformation updates, and the eye icon and its localized `contentDescription` reflect the current state

#### Scenario: Password strength indicator highlights met rules and completion
- **WHEN** a caller supplies 0 to 4 rule evaluations to the password strength indicator
- **THEN** the corresponding number of segments highlight in primary ink for partial progress (1–3 rules) or in `success` color when all 4 rules are met

#### Scenario: Feedback banner adapts to semantic severity
- **WHEN** a feedback banner is displayed with `error`, `info`, `success`, or `warning` severity
- **THEN** its container background, border, and text/icon color use the active theme's corresponding semantic tokens

### Requirement: Cross-platform KMP compliance, multi-state previews, and root wiring
All design system composables and resources SHALL reside in `commonMain` with zero Android-only APIs, load user-facing strings from common Compose resources, provide separate `@Preview` functions for light/dark themes and every distinct visual state, and wrap `:composeApp`'s root UI in `TriplyTheme`.

#### Scenario: Every component has light, dark, and state previews
- **WHEN** a public design system component has multiple visual states (e.g., default, loading, disabled, error, light/dark)
- **THEN** each distinct state has its own `@Preview` function in `commonMain` wrapped in `TriplyTheme`

#### Scenario: Root application uses TriplyTheme
- **WHEN** `:composeApp` renders its root `App()` composable
- **THEN** the root content is wrapped in `TriplyTheme` instead of an unstyled `MaterialTheme`
