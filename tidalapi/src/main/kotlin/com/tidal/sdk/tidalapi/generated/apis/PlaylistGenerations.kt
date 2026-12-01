package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsBaseGenerationSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsPlaylistSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsTrackPreferencesAddMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsTrackPreferencesMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsTrackPreferencesRelationshipAddOperationPayload
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsTrackPreferencesRelationshipRemoveOperationPayload
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsTrackPreferencesRelationshipUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationsTrackPreferencesUpdateMultiRelationshipDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface PlaylistGenerations {

    /** enum for parameter generationView */
    @Serializable
    enum class GenerationViewPlaylistGenerationsGet(val value: kotlin.String) {
        @SerialName(value = "CURRENT") CURRENT("CURRENT"),
        @SerialName(value = "LATEST") LATEST("LATEST"),
    }

    /** enum for parameter includeLinkage */
    @Serializable
    enum class IncludeLinkagePlaylistGenerationsGet(val value: kotlin.String) {
        @SerialName(value = "baseGeneration") baseGeneration("baseGeneration"),
        @SerialName(value = "playlist") playlist("playlist"),
        @SerialName(value = "trackPreferences") trackPreferences("trackPreferences"),
    }

    /**
     * GET playlistGenerations Get multiple playlistGenerations. Retrieves multiple
     * playlistGenerations by available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param filterPlaylistId Playlist id (e.g. &#x60;550e8400-e29b-41d4-a716-446655440000&#x60;)
     * @param generationView CURRENT selects the committed generation. LATEST selects the newest
     *   accepted attempt, regardless of status. New values may be added at any time. (optional,
     *   default to GenerationView.CURRENT)
     * @param include Include related resources. Available relationships: baseGeneration, playlist,
     *   trackPreferences (optional)
     * @param includeLinkage Comma-separated direct relationships to return as linkage only, without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: baseGeneration.trackPreferences (optional)
     * @return [PlaylistGenerationsMultiResourceDataDocument]
     */
    @GET("playlistGenerations")
    suspend fun playlistGenerationsGet(
        @Query("filter[playlist.id]")
        filterPlaylistId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("generationView")
        generationView: GenerationViewPlaylistGenerationsGet? =
            GenerationViewPlaylistGenerationsGet.CURRENT,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<PlaylistGenerationsMultiResourceDataDocument>

    /** enum for parameter includeLinkage */
    @Serializable
    enum class IncludeLinkagePlaylistGenerationsIdGet(val value: kotlin.String) {
        @SerialName(value = "baseGeneration") baseGeneration("baseGeneration"),
        @SerialName(value = "playlist") playlist("playlist"),
        @SerialName(value = "trackPreferences") trackPreferences("trackPreferences"),
    }

    /**
     * GET playlistGenerations/{id} Get single playlistGeneration. Retrieves single
     * playlistGeneration by id. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Playlist generation id
     * @param include Include related resources. Available relationships: baseGeneration, playlist,
     *   trackPreferences (optional)
     * @param includeLinkage Comma-separated direct relationships to return as linkage only, without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: baseGeneration.trackPreferences (optional)
     * @return [PlaylistGenerationsSingleResourceDataDocument]
     */
    @GET("playlistGenerations/{id}")
    suspend fun playlistGenerationsIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<PlaylistGenerationsSingleResourceDataDocument>

    /**
     * GET playlistGenerations/{id}/relationships/baseGeneration Get baseGeneration relationship
     * (\&quot;to-one\&quot;). Retrieves baseGeneration relationship. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Playlist generation id
     * @param include Include related resources. Available relationships: baseGeneration (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: baseGeneration.trackPreferences (optional)
     * @return [PlaylistGenerationsBaseGenerationSingleRelationshipDataDocument]
     */
    @GET("playlistGenerations/{id}/relationships/baseGeneration")
    suspend fun playlistGenerationsIdRelationshipsBaseGenerationGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<PlaylistGenerationsBaseGenerationSingleRelationshipDataDocument>

    /**
     * GET playlistGenerations/{id}/relationships/playlist Get playlist relationship
     * (\&quot;to-one\&quot;). Retrieves playlist relationship. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Playlist generation id
     * @param include Include related resources. Available relationships: playlist (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: playlist.items (optional)
     * @return [PlaylistGenerationsPlaylistSingleRelationshipDataDocument]
     */
    @GET("playlistGenerations/{id}/relationships/playlist")
    suspend fun playlistGenerationsIdRelationshipsPlaylistGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<PlaylistGenerationsPlaylistSingleRelationshipDataDocument>

    /**
     * DELETE playlistGenerations/{id}/relationships/trackPreferences Delete from trackPreferences
     * relationship (\&quot;to-many\&quot;). Removes feedback for one track without removing the
     * track from the playlist. An absent entry is unchanged. Returns an acknowledgement; read the
     * relationship again for its current preference version. Requires the current
     * meta.preferenceVersion as meta.expectedPreferenceVersion; stale versions return 409.
     * Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 409: `CONFLICT`: The playlist state conflicts with the request: the preference version or
     *   base generation is stale, or the track preference selected for update does not exist.
     *   Refresh the current generation and track preferences before retrying.
     *   `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Playlist generation id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param playlistGenerationsTrackPreferencesRelationshipRemoveOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @HTTP(
        method = "DELETE",
        path = "playlistGenerations/{id}/relationships/trackPreferences",
        hasBody = true,
    )
    suspend fun playlistGenerationsIdRelationshipsTrackPreferencesDelete(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        playlistGenerationsTrackPreferencesRelationshipRemoveOperationPayload:
            PlaylistGenerationsTrackPreferencesRelationshipRemoveOperationPayload? =
            null,
    ): Response<MutationResponseDocument>

    /**
     * GET playlistGenerations/{id}/relationships/trackPreferences Get trackPreferences relationship
     * (\&quot;to-many\&quot;). Retrieves trackPreferences relationship. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Playlist generation id
     * @param include Include related resources. Available relationships: trackPreferences
     *   (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: trackPreferences (optional)
     * @return [PlaylistGenerationsTrackPreferencesMultiRelationshipDataDocument]
     */
    @GET("playlistGenerations/{id}/relationships/trackPreferences")
    suspend fun playlistGenerationsIdRelationshipsTrackPreferencesGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<PlaylistGenerationsTrackPreferencesMultiRelationshipDataDocument>

    /**
     * PATCH playlistGenerations/{id}/relationships/trackPreferences Update trackPreferences
     * relationship (\&quot;to-many\&quot;). Incrementally updates feedback for one existing track
     * preference, leaving other entries unchanged. Empty data is rejected; a missing entry
     * returns 409. Returns the complete preference snapshot. Requires the current
     * meta.preferenceVersion as meta.expectedPreferenceVersion; stale versions return 409.
     * Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 409: `CONFLICT`: The playlist state conflicts with the request: the preference version or
     *   base generation is stale, or the track preference selected for update does not exist.
     *   Refresh the current generation and track preferences before retrying.
     *   `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Playlist generation id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param playlistGenerationsTrackPreferencesRelationshipUpdateOperationPayload (optional)
     * @return [PlaylistGenerationsTrackPreferencesUpdateMultiRelationshipDataDocument]
     */
    @PATCH("playlistGenerations/{id}/relationships/trackPreferences")
    suspend fun playlistGenerationsIdRelationshipsTrackPreferencesPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        playlistGenerationsTrackPreferencesRelationshipUpdateOperationPayload:
            PlaylistGenerationsTrackPreferencesRelationshipUpdateOperationPayload? =
            null,
    ): Response<PlaylistGenerationsTrackPreferencesUpdateMultiRelationshipDataDocument>

    /**
     * POST playlistGenerations/{id}/relationships/trackPreferences Add to trackPreferences
     * relationship (\&quot;to-many\&quot;). Adds feedback for one track. An existing entry is
     * unchanged, including its preference. Returns the complete preference snapshot. All writes
     * require the current meta.preferenceVersion as meta.expectedPreferenceVersion; stale versions
     * return 409. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 409: `CONFLICT`: The playlist state conflicts with the request: the preference version or
     *   base generation is stale, or the track preference selected for update does not exist.
     *   Refresh the current generation and track preferences before retrying.
     *   `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Playlist generation id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param playlistGenerationsTrackPreferencesRelationshipAddOperationPayload (optional)
     * @return [PlaylistGenerationsTrackPreferencesAddMultiRelationshipDataDocument]
     */
    @POST("playlistGenerations/{id}/relationships/trackPreferences")
    suspend fun playlistGenerationsIdRelationshipsTrackPreferencesPost(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        playlistGenerationsTrackPreferencesRelationshipAddOperationPayload:
            PlaylistGenerationsTrackPreferencesRelationshipAddOperationPayload? =
            null,
    ): Response<PlaylistGenerationsTrackPreferencesAddMultiRelationshipDataDocument>

    /**
     * POST playlistGenerations Create single playlistGeneration. Creates a new playlistGeneration.
     * Responses:
     * - 201: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 409: `CONFLICT`: The playlist state conflicts with the request: the preference version or
     *   base generation is stale, or the track preference selected for update does not exist.
     *   Refresh the current generation and track preferences before retrying.
     *   `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param playlistGenerationsCreateOperationPayload (optional)
     * @return [PlaylistGenerationsCreateSingleResourceDataDocument]
     */
    @POST("playlistGenerations")
    suspend fun playlistGenerationsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        playlistGenerationsCreateOperationPayload: PlaylistGenerationsCreateOperationPayload? = null,
    ): Response<PlaylistGenerationsCreateSingleResourceDataDocument>
}
