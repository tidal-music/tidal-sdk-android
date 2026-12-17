# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]
### Changed
- Replace Dagger with Metro for internal dependency injection. The module no longer depends on Dagger, `javax.inject` or `jakarta.inject`, and now depends on the Metro runtime. No API changes.

## [0.5.0] - 2026-12-14
### Security
- Update kotlin-stdlib to 2.5.0 to fix CVE-2026-135284 and CVE-2026-135282.
- Update kotlinx-serialization to 1.13.0 to fix CVE-2026-135271.

### Changed
- Built with Kotlin 2.5.0, so apps need Kotlin 2.4.0 or newer to compile against this module. No API changes.

## [0.4.1] - 2026-12-14

### Fixed
- Parse SQS batch responses that use the SQS default namespace. 0.4.0 failed to parse them, never deleted sent events, and resent them on every batch cycle

## [0.4.0] - 2026-12-09

### Added
- Optional `okHttpClientCustomizer` argument on `EventProducer.getInstance`, letting apps customize the SDK's OkHttp client (e.g. preferred TLS settings); existing behavior is unchanged

## [0.3.2] - 2024-08-20

### Changed
- Rely on TrueTime instead of the system clock in event headers 

## [0.3.1] - 2024-05-24

### Fixed
- Fixed tidal production uri

### Changed
- Move tlConsumerUri to be the last argument in the EventProducer.getInstance method

## [0.3.0] - 2024-05-17

### Changed
- set default tlConsumer to tidal production environment
- access modifiers adjustments

## [0.2.9] - 2024-05-16

### Added
- recreation of the the 0.2.9 version from the old repository 