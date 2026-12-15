# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Changed
- Replace Dagger with Metro for internal dependency injection. The player modules no longer depend on Dagger, `javax.inject` or `jakarta.inject`, and now depend on the Metro runtime. No player API or behavior changes.

### Removed
- `StreamingPrivilegesComponent` and `ExoPlayerPlaybackEngineComponent` are now internal, and the generated `Dagger*Component` classes are gone. They were never meant for apps.

## [0.0.81] - 2026-12-14

### Security
- Pin guava to 33.7.2-android, overriding the 33.3.1-android that media3 1.5.0 pulls in, to fix CVE-2026-102554.
- Update kotlin-stdlib to 2.5.0 to fix CVE-2026-135284 and CVE-2026-135282.
- Update kotlinx-serialization to 1.13.0 to fix CVE-2026-135271.

### Changed
- Built with Kotlin 2.5.0, so apps need Kotlin 2.4.0 or newer to compile against the player. No player API or behavior changes.

## [0.0.80] - 2026-12-10

### Fixed
- A manifest request that fails with a transport error (DNS, connection, TLS), for example because the device is offline, now gives up after 3 retries (about 3.5 s) instead of the tidalapi default of 10 retries (more than a minute). The player reports `Event.Error.Network` within seconds instead of staying stalled, at the cost of fewer retries for brief connection drops. HTTP status and timeout retries are unchanged.

## [0.0.79] - 2026-12-08

### Changed
- Builds against tidalapi 0.8.0. No player API or behavior changes.

## [0.0.78] - 2026-11-30

### Changed
- Builds against tidalapi 0.6.0, where `TrackManifestsResourceObject.type` and `VideoManifestsResourceObject.type` are enums instead of strings.

## [0.0.77] - 2026-11-17

### Added
- `MediaProduct.shareCode`, null by default. When set on a track, the player sends it as `shareCode` with the track manifest request, so someone who opens an upload's share link can play it before saving it.

## [0.0.76] - 2026-11-12

### Changed
- Builds against tidalapi 0.4.0. A track or video presentation the player doesn't know plays as full, and an unknown preview reason is treated as none. Before, either value failed the manifest.

## [0.0.75] - 2026-11-10

### Fixed
- Playback works with tidalapi 0.3.64 and later. Those versions reorder the `trackManifestsIdGet` parameters, so apps that use them failed every track with `NoSuchMethodError`. The player now builds against tidalapi 0.3.65.
- `PlaybackState` is `NOT_PLAYING` while a transient audio focus loss, such as a phone call, keeps playback silent, and `PLAYING` again once focus returns. It stayed `PLAYING` throughout.

## [0.0.74] - 2026-10-26

### Added
- `PlaybackEngine.pause(fadeOutMs)` fades the volume out over that many milliseconds, then pauses and puts the volume back. `play`, `pause`, `load`, `skipToNext` and `reset` cancel the fade.
- `PlaybackEngine.setPauseAtEndOfMediaProduct`, off by default. While on, playback pauses as each track ends and `play` moves on to the next one, without crossfading into it.

## [0.0.73] - 2026-10-01

### Added
- `Player.enableFloatOutput`, off by default, keeps 24-bit tracks at 24-bit.
- `Player.enableCrossfade`, off by default. Crossfade only plays when it's on; with it off, `PlaybackEngine.crossfadeDurationMs` is ignored and tracks play gaplessly.

### Changed
- Crossfade now ramps each player's volume instead of changing the audio samples, and respects loudness normalization.
- With crossfade on, the next track's manifest and DRM license are fetched once instead of twice.

### Fixed
- 24-bit tracks can now play at 24-bit. They were converted to 16-bit before reaching the audio output.

## [0.0.72] - 2026-09-28

### Added
- Crossfade between tracks. Set `PlaybackEngine.crossfadeDurationMs` to fade each track into the next over that many milliseconds; `0`, the default, keeps gapless playback.

## [0.0.71] - 2026-08-13

### Changed
- Dropped media3 fork dependency
- Removed useLibflacAudioRenderer flag

## [0.0.70] - 2026-09-04

### Fixed
- Fixed Dolby Atmos selection in adaptive DASH playback

## [0.0.69] - 2026-07-01

### Fixed
- Report cancelled `PlaybackInfo` and DRM license fetches with `EndReason.OTHER` instead of `EndReason.ERROR`, and rethrow `CancellationException` so normal cancellations (e.g. track skips) are no longer reported as fetch errors.

## [0.0.68] - 2026-06-24

### Changed
- Add stack traces to playback info fetch errors
- Reverted dropping media3 fork

### Changed
- Dropped media3 fork dependency
- Removed useLibflacAudioRenderer flag

## [0.0.67] - 2026-06-18

### Changed
- Dropped media3 fork dependency
- Removed useLibflacAudioRenderer flag

## [0.0.66] - 2026-06-16
### Added
- `UriSchemeType` argument for the StreamingApi track and video manifest endpoints.

### Changed
- Updated tidalapi dependency to 0.3.45.
- Skip player-level retry for TRACK/VIDEO PlaybackInfo fetches to avoid duplicate retries.

### Fixed
- Fixed `ConcurrentModificationException` when serializing playback session events.

## [0.0.65] - 2026-06-02
### Changed
- Update tidalapi dependency.

## [0.0.64] - 2026-05-15
### Changed
- Update player to take in api endpoints.
- Update streaming to use video manifest endpoint.

## [0.0.63] - 2026-03-31
### Changed
- Update tidal api dependency.

## [0.0.62] - 2026-03-04
### Changed
- Fixed silent playback for tracks without volume normalisation data.

## [0.0.61] - 2026-02-18
### Changed
- Updated tidalapi dependency to 0.3.28 to avoid constructor mismatch

## [0.0.60] - 2026-02-18
### Changed
- Added cache to tidalapi client
- Fixed DRM version logging

## [0.0.59] - 2026-02-11
### Changed
- Added preview reason

## [0.0.58] - 2026-02-02
### Changed
- Added enableDecoderFallback

## [0.0.57] - 2026-01-23
### Changed
- Added support for adaptive streaming for tracks
- Migrated to the new track manifest endpoint
- Fixed media transition bug

## [0.0.56] - 2025-08-20
### Changed
- Downgrade to Java 17

## [0.0.55] - 2025-04-02
### Changed
- Update media3 to version 1.5.0

## [0.0.54] - 2024-04-02
### Changed
- Updated playbackInfo requests to use String for ids

## [0.0.53] - 2024-10-18
### Added
- Updated MediaProduct.extras

## [0.0.52] - 2024-10-09
### Added
- Update media3 to version 1.2.1
- Changed "phone" attribute to "mobile"

## [0.0.51] - 2024-09-20
### Added
- Wipe cache on HTTP 416 response code

## [0.0.50] - 2024-08-28
### Added
- Add MediaProduct.extras

## [0.0.49] - 2024-08-27
### Fixed
- Fix UC requests initially dispatched without credential header

## [0.0.48] - 2024-08-21
### Fixed
- Reset PlaybackEngine in onPlayerError

## [0.0.47] - 2024-08-19
### Fixed
- Loading stuck when switching media products too quickly
- Ignore caches after error (per process and media product)

## [0.0.46] - 2024-07-26
### Fixed
- Fixed loud volume issue

## [0.0.45] - 2024-07-25
### Added
- Allow opt-out of LibflacAudioRenderer usage

## [0.0.44] - 2024-07-19
### Fixed
- Fixed crash related to nullable streaming privileges fields

## [0.0.43] - 2024-06-03
### Added
- Add immersiveaudio param to playbackinfo endpoint

## [0.0.42] - 2024-05-28
### Added
- Add and support playback of new product type

## [0.0.41] - 2024-05-27
### Changed
- Use our public fork of TIDAL's AndroidX Media library 

## [0.0.40] - 2024-05-24
### Added
- Added support for Fragmented MP4. This is needed to be able to play those files directly, which is a new way of playing back certain files coming from our backend.
- Added back version parameter in Player constructor, but this time it is optional.

### Changed
- Depend on EventProducer 0.3.0

### Fixed
- Fix broken broadcast playback: Wrong parameter order for djSessionId and streamingSessionId.

### Removed
- Don't explicitly allow chunkless preparation on hls. This is already set as default.

## [0.0.39] - 2024-05-15
### Fixed
- Use the FlacExtractor from decoder package. This uses LibflacAudioRenderer and has better support than the one that was currently in use. This is needed so we have as broad support as possible.

### Removed
- Remove version as parameter from Player constructor.

## [0.0.38] - 2024-02-08
### Added
- Initial release of the TIDAL Player module
### Removed
- Usage of CredentialsProvider.getLatestCredentials
- Stop reporting "progress" events
