# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).
## [0.3.0] - 2026-12-14
### Security
- Update kotlin-stdlib to 2.5.0 to fix CVE-2026-135284 and CVE-2026-135282.

### Changed
- Built with Kotlin 2.5.0, so apps need Kotlin 2.4.0 or newer to compile against this module. No API changes.

## [0.2.5] - 2024-05-22
### Changed
- Uses the latest `ConfiguresMavenPublish` including mandatory `developers` block

## [0.2.4] - 2024-04-29
### Added
- IllegalConfigurationError and UnexpectedError
- CredentialsProvider.isUserLoggedIn
### Changed
- Report events asynchronously
### Removed
- Need to move Credentials once authenticated

## [0.2.3] - 2024-04-29
### Added
- Initial Public version
- Common errors used by other modules
