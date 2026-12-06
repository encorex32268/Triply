# Spec Delta

## MODIFIED Requirements

### Requirement: Type-safe navigation, Koin DI assembly, and post-auth placeholder
The system SHALL define type-safe `@Serializable` routes for `authGraph` wired in `:composeApp`, initialize Koin once per platform, resolve any persisted session on app startup, and route authenticated users directly to the `:feature:trips` navigation graph.

#### Scenario: Successful auth lands on Trips Home
- **WHEN** login or registration succeeds
- **THEN** `:composeApp` pops `authGraph` from the back stack and navigates to the `:feature:trips` Home destination

#### Scenario: App startup routes directly to Trips Home when session exists
- **WHEN** the app starts and `SessionRepository` returns an active persisted session
- **THEN** `:composeApp` uses the `:feature:trips` graph as the initial destination instead of `authGraph`
