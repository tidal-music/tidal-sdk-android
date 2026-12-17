# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]
### Changed
- Replace Dagger with Metro for internal dependency injection. The module no longer depends on Dagger, `javax.inject` or `jakarta.inject`, and now depends on the Metro runtime.

### Removed
- `AuthComponent` is now internal, and `TidalAuth.getInstance` no longer takes an `authComponent` argument. Callers that do not pass it need no change, but must recompile.

## [0.13.1] - 2026-12-16
### Security
- Stop logging credential values at debug level. `Auth.setCredentials`, `Auth.finalizeLogin`, `Auth.initializeDeviceLogin`, device login polling and saving refreshed credentials now log only the user ID, whether a refresh token is present, or success/failure, instead of access tokens, refresh tokens, authorization codes or device codes. Opt-in OkHttp logging (`AuthConfig.logLevel`) is unchanged.

## [0.13.0] - 2026-12-14
### Security
- Update kotlin-stdlib to 2.5.0 to fix CVE-2026-135284 and CVE-2026-135282.
- Update kotlinx-serialization to 1.13.0 to fix CVE-2026-135271.

### Changed
- Built with Kotlin 2.5.0, so apps need Kotlin 2.4.0 or newer to compile against this module. No API changes.

## [0.12.0] - 2026-12-09
### Added
- Optional `okHttpClientCustomizer` argument on `TidalAuth.getInstance`, letting apps customize the SDK's OkHttp client (e.g. preferred TLS settings); existing constructors and behavior are unchanged

## [0.11.3] - 2026-05-27
### Changed
- Remove spammy `getCredentials` debug log from `DefaultCredentialsProvider` to reduce log noise on debug builds

## [0.11.2] - 2026-04-02
### Fixed
- Fix fatal crash during legacy credential migration caused by removed `InstantIso8601Serializer` in kotlinx-datetime 0.7.x
### Changed
- Bump kotlinx-datetime from 0.5.0 to 0.7.1
- Bump fluid-time test dependency from 0.18.0 to 0.19.0

## [0.11.1] - 2025-01-15
### Changed
- A version bump with no changes to retrigger building after a dependency issue

## [0.11.0] - 2025-01-15
### Changed
- **BREAKING**: `finalizeLogin()` now expects only the query string component instead of the full redirect URL
- Renamed internal `RedirectUri` type to `RedirectData` for clarity
- Applied code formatting using ktfmt

### Fixed
- Updated OkHttp dependency to address FOSSA scan issue

## [0.10.2] - 2024-09-17
### Changed
- Ensure that setting credentials manually is synced with retrieving them from the backend. This prevents accidental overwrites in local storage.

## [0.10.1] - 2024-08-22
### Fixed
- Fix bug that prevented version 0.10.0 from properly deserializing data stored by older versions

## [0.10.0] - 2024-07-16
### Changed
- Dependency on kotlinx.datetime removed - this makes auth compatible to Android SDK <26
- Because of this change, `Credentials` type's `expires` is now a `Long`. 

## [0.9.2] - 2024-07-03
### Fixed
- Fix bug preventing properly synchronized backend calls when requesting a new token

## [0.9.1] - 2024-05-28
### Changed
- No changes. release was created for technical reasons

## [0.9.0] - 2024-05-14
### Changed
- Improve tidalAuthServiceBaseUrl and tidalLoginServiceBaseUrl usage in AuthConfig

## [0.8.0] - 2024-05-07
### Added
- Internal modifier to required classes
- Return values to both login finalisation functions
### Removed
- Traces of scope strings

## [0.7.0] - 2024-04-30
### Removed
- Regex validation of scopes
- Depreciate Scope

## [0.6.0] - 2024-04-29
### Fixed
- Several small issues
### Added
- Add documentation comments
### Changed
- Check for ApiErrorSubStatus.value
