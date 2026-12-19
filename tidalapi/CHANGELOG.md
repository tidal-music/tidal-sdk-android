# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [0.11.0] - 2026-12-19
### Changed
- Updated generated code using api spec version 2026.12.18.1
- **Breaking:** The api spec has breaking changes; see the API change analysis in the pull request

## [0.10.0] - 2026-12-14
### Security
- Update kotlin-stdlib to 2.5.0 to fix CVE-2026-135284 and CVE-2026-135282.
- Update kotlinx-serialization to 1.13.0 to fix CVE-2026-135271.

### Changed
- Built with Kotlin 2.5.0, so apps need Kotlin 2.4.0 or newer to compile against this module. No API changes.

## [0.9.0] - 2026-12-11
### Changed
- Updated generated code using api spec version 2026.12.10.1
- **Breaking:** The api spec has breaking changes; see the API change analysis in the pull request

## [0.8.1] - 2026-12-09
### Added
- Optional `okHttpClientCustomizer` argument on `RetrofitProvider`, letting apps customize the generated API clients' OkHttp client (e.g. preferred TLS settings); the existing constructors are preserved

## [0.8.0] - 2026-12-03
### Added
- `hasRequiredMerchScopes` attribute on `studioHomeMerchTiles`, so clients can tell a seller who must reconnect Square apart from a connected seller with no items
- `FOLDER_JOINED` user feed activity (`UserFeedItemFolderJoinedDetails`), with `folders` as a user feed item subject, and `dynamicModules` as a dynamic module item type

### Changed
- Updated generated code using api spec version 2026.12.02.5
- **Breaking:** `StudioHomeMerchTilesAttributes` has a new required `hasRequiredMerchScopes`; pass it in constructor calls and test fixtures
- **Breaking:** `DynamicModulesAttributes.PreviewLayout` values `SHORTCUT` and `TAB` are renamed to `COMPACT` and `TABS`
- **Breaking:** The new `UserFeedItemFolderJoinedDetails` subtype of `UserFeedItemActivityDetails` breaks exhaustive `when` expressions; add the new branch or an `else`
- `AlbumsAttributes.barcodeId` and `TracksAttributes.isrc` default to `null`

### Removed
- **Breaking:** `ArtistsAttributes.ownerAgeRestricted`; use `ownerAgeRestriction`

## [0.7.0] - 2026-12-01
### Added
- `PARTNER_TIDAL_CONNECT` access tier for clients and scopes, and the `TAB` preview layout for dynamic modules
- Typed error response bodies for more endpoints, such as `Default403ResponseBody` and the per-endpoint `400`, `403`, `409` and `503` bodies

### Changed
- Updated generated code using api spec version 1.10.281
- **Breaking:** New enum values in `ClientsAttributes.AccessTier`, `ScopesAttributes.RequiredAccessTier` and `DynamicModulesAttributes.PreviewLayout` break exhaustive `when` expressions; add the new branches or an `else`
- **Breaking:** The `errors` element type of several `*ResponseBody` classes changed to new endpoint-specific `*ErrorsInner` models
- **Breaking:** `AtomicOperations400ResponseBodyErrorsInner` has a new required `code`

### Removed
- **Breaking:** `UsageRulesCreateResource403ResponseBodyErrorsInner`, `PlaylistGenerationsCreateResource409ResponseBodyErrorsInner`, `PlaylistGenerationSchedulesCreateResource403ResponseBodyErrorsInner` and `UserCollectionAlbumsItemsReadMultiDataRelationship403ResponseBodyErrorsInner`

## [0.6.0] - 2026-11-30
### Changed
- **Breaking:** Each `*ResourceObject.type` is now its `Type` enum, defaulting to the resource's own type (for example `AlbumsResourceObject.Type.albums`), instead of a `String`. Decoded objects now carry the correct `type`; before, it was always `""`. Drop `type = "..."` from constructor calls

## [0.5.0] - 2026-11-30
### Added
- Artist attributes `ownerAgeRestricted` and `ownerAgeRestriction` (`MINOR` or `NO_BIRTHDAY`) from `GET /v2/artists/{id}`

### Changed
- Updated generated code using api spec version 1.10.277
- **Breaking:** Generated resource relationships now use `*RelationshipObject` types instead of `*RelationshipDataDocument`; update relationship constructors and test fixtures

### Removed
- **Breaking:** Folder sharing relationships and the `folders` target for share creation
- **Breaking:** `PATCH /resourceGrantInvitations/{id}` and its generated request and response models

## [0.4.3] - 2026-11-24
### Changed
- Updated generated code using api spec version 1.10.260

## [0.4.2] - 2026-11-18
### Changed
- Updated generated code using api spec version 1.10.257

## [0.4.1] - 2026-11-18
### Changed
- Updated generated code using api spec version 1.10.255

## [0.4.0] - 2026-11-12
### Changed
- Updated generated code using api spec version 1.10.251
- Every generated enum has an `unknown_default_open_api` case, and values this version doesn't know decode to it instead of failing the response. Exhaustive `when`s over these enums need the new case or an `else`

## [0.3.67] - 2026-11-12
### Fixed
- Responses no longer fail to decode when `included` holds a resource type this version doesn't know; those resources are dropped

## [0.3.66] - 2026-11-08
### Changed
- Updated generated code using api spec version 1.10.239

## [0.3.65] - 2026-11-04
### Changed
- Network logging is off by default. Pass `logLevel` to `RetrofitProvider` to turn it on

## [0.3.64] - 2026-11-04
### Changed
- Updated generated code using api spec version 1.10.222

## [0.3.63] - 2026-11-03
### Fixed
- Generate `format: uuid` strings as `kotlin.String` and free-form objects as `kotlinx.serialization.json.JsonObject` (map values as `JsonElement`); they were typed `java.util.UUID` and `kotlin.Any` without a serializer, so decoding play queues, dynamic pages, viewer contexts, and mix attributes failed
- `SerializerSmokeTest` now fails when any generated field resolves to a contextual type without a serializer

## [0.3.62] - 2026-10-17
### Changed
- Updated generated code using api spec version 1.10.183

## [0.3.61] - 2026-10-16
### Changed
- Updated generated code using api spec version 1.10.177

## [0.3.60] - 2026-10-14
### Fixed
- Generate `format: uri` strings as `kotlin.String`; 0.3.59 typed them as `java.net.URI` without a registered serializer, so decoding artwork files and links failed
- Decode `LyricsProvider` and `UserFeedItemActivityDetails` by their own discriminator (generator tidal-SNAPSHOT-2026-10-14), covered by a round-trip test

## [0.3.59] - 2026-10-14
### Changed
- Updated generated code using api spec version 1.10.167

## [0.3.58] - 2026-09-30
### Changed
- Updated generated code using api spec version 1.10.142

## [0.3.57] - 2026-09-24
### Changed
- Updated generated code using api spec version 1.10.135

## [0.3.56] - 2026-09-15
### Changed
- Updated generated code using api spec version 1.10.130

## [0.3.55] - 2026-09-10
### Changed
- Updated generated code using api spec version 1.10.128

## [0.3.54] - 2026-09-03
### Changed
- Updated generated code using api spec version 1.10.123

## [0.3.53] - 2026-08-04
### Changed
- Updated generated code using api spec version 1.10.86

## [0.3.52] - 2026-07-30
### Changed
- Updated generated code using api spec version 1.10.79

## [0.3.51] - 2026-07-30
### Changed
- Updated generated code using api spec version 1.10.77

## [0.3.50] - 2026-07-07
### Changed
- Restored generated API interface names to the pre-0.3.47 unsuffixed names.

## [0.3.49] - 2026-07-04
### Changed
- Updated generated code using api spec version 1.10.54

## [0.3.48] - 2026-06-27
### Changed
- Updated generated code using api spec version 1.10.49

## [0.3.47] - 2026-06-26
### Changed
- Updated generated code using api spec version 1.10.44

## [0.3.46] - 2026-06-18
### Added
- Exposed the retry interceptor publicly as `TidalApiRetryInterceptor`, so consumers can reuse the same retry logic (driven by a `RetryPolicy`) in their own Retrofit/OkHttp instances.

## [0.3.45] - 2026-06-16
### Added
- Automatic retry for network calls using a three-category retry policy (transient, rate-limit, and non-retryable errors). Retries apply to read-only requests (GET/HEAD) and to idempotency-keyed mutations (POST/PATCH/PUT/DELETE carrying an `Idempotency-Key` header); un-keyed mutations are never retried.

## [0.3.44] - 2026-06-09
### Changed
- Updated generated code using api spec version 1.10.28

## [0.3.43] - 2026-06-06
### Changed
- Updated generated code using api spec version 1.10.26

## [0.3.42] - 2026-06-04
### Changed
- Updated generated code using api spec version 1.10.25

## [0.3.41] - 2026-06-02
### Changed
- Added consumer-rules.pro

## [0.3.40] - 2026-05-29
### Changed
- Updated generated code using api spec version 1.10.17

## [0.3.39] - 2026-05-28
### Changed
- Updated generated code using api spec version 1.10.16

## [0.3.38] - 2026-05-22
### Changed
- Updated generated code using api spec version 1.10.14

## [0.3.37] - 2026-05-21
### Changed
- Updated generated code using api spec version 1.10.9

## [0.3.36] - 2026-05-20
### Changed
- Updated generated code using api spec version 1.10.7

## [0.3.35] - 2026-05-19
### Changed
- Updated generated code using api spec version 1.10.3

## [0.3.34] - 2026-05-14
### Changed
- Updated generated code using api spec version 1.9.5

## [0.3.33] - 2026-05-09
### Changed
- Updated generated code using api spec version 1.9.3

## [0.3.32] - 2026-04-22
### Changed
- Updated generated code using api spec version 1.6.1

## [0.3.31] - 2026-03-24
### Changed
- Updated generated code using api spec version 1.4.8

## [0.3.30] - 2026-03-12
### Changed
- Updated generated code using api spec version 1.2.3

## [0.3.29] - 2026-02-25
### Changed
- Updated generated code using api spec version 1.1.48

## [0.3.28] - 2026-02-18
### Changed
- Updated generated code using api spec version 1.1.32

## [0.3.27] - 2026-02-17
### Changed
- Updated generated code using api spec version 1.1.25

## [0.3.26] - 2026-02-11
### Changed
- Updated generated code using api spec version 1.1.12

## [0.3.25] - 2026-01-22
### Changed
- Updated generated code using api spec version 1.0.45

## [0.3.24] - 2026-01-13
### Changed
- Updated generated code using api spec version 1.0.33

## [0.3.23] - 2025-12-18
### Changed
- Updated generated code using api spec version 1.0.30

## [0.3.22] - 2025-12-10
### Changed
- Updated generated code using api spec version 1.0.23

## [0.3.21] - 2025-12-03
### Changed
- Updated generated code using api spec version 1.0.7

## [0.3.20] - 2025-10-25
### Changed
- Updated generated code using api spec version 0.1.91

## [0.3.19] - 2025-10-23
### Changed
- Updated generated code using api spec version 0.1.89

## [0.3.18] - 2025-10-17
### Changed
- Manual fix on Artists artistsIdRelationshipsFollowingDelete method

## [0.3.17] - 2025-10-11
### Changed
- Updated generated code using api spec version 0.1.87

## [0.3.16] - 2025-10-09
### Changed
- Updated generated code using api spec version 0.1.85

## [0.3.15] - 2025-10-07
### Fixed
- Manual fix to circumvent a generator bug with non-standard discriminator 'source'

## [0.3.14] - 2025-10-02
### Changed
- Manual fix on Artists artistsIdRelationshipsFollowingDelete method

## [0.3.13] - 2025-10-01
### Changed
- Updated generated code using api spec version 0.1.83

## [0.3.12] - 2025-09-24
### Changed
- Updated generated code using api spec version 0.1.81

## [0.3.11] - 2025-09-24
### Changed
- Updated generated code using api spec version 0.1.80

## [0.3.10] - 2025-09-12
### Changed
- Generated api based on api-docs version 0.1.73

## [0.3.9] - 2025-09-09
### Changed
- Generated api based on the documentation

## [0.3.8] - 2025-09-08
### Changed
- Generated api based on the documentation

## [0.3.7] - 2025-08-25
### Changed
- Generated api based on the documentation

## [0.3.6] - 2025-08-20
### Changed
- Generated api based on the documentation

## [0.3.5] - 2025-08-19
### Changed
- Generated api based on the documentation

## [0.3.4] - 2025-08-12
### Changed
- Generated api based on the documentation

## [0.3.3] - 2025-07-28
### Changed
- Generated api based on the documentation

## [0.3.2] - 2025-07-25
### Changed
- Generated api based on the documentation

## [0.3.1] - 2025-07-14
### Changed
- Generated api based on the documentation

## [0.3.0] - 2025-07-11
### Changed
- Generated api based on the documentation

## [0.2.9] - 2025-07-01
### Changed
- Generated api based on the documentation

## [0.2.8] - 2025-07-01
### Changed
- Generated api based on the documentation
- Improved and added operations for artists, tracks and reporting

## [0.2.7] - 2025-06-25
### Changed
- Generated api based on the documentation

## [0.2.6] - 2025-06-20
### Changed
- Generated api based on the documentation

## [0.2.5] - 2025-06-10
### Changed
- Generated api based on the documentation

## [0.2.4] - 2025-05-21
### Changed
- Generated api based on the documentation
- Manually renamed 'Searchresults' to 'SearchResults' in class names

## [0.2.3] - 2025-04-29
### Changed
- Generated api based on the documentation
- Manually renamed 'Searchresults' to 'SearchResults' in class names

## [0.2.2] - 2025-04-17
### Changed
- Generated api based on the documentation
- Manually renamed 'Searchresults' to 'SearchResults' in class names

## [0.2.1] - 2025-03-14
### Changed
- Generated api based on the documentation

### Removed
- Manually removed ArtistRole from ArtistAttributes

## [0.2.0] - 2024-11-26
### Added
- Add Artist Roles to ArtistAttributes
- Updated names per schema

## [0.1.0] - 2024-10-22
### Added
- Set up module boilerplate
