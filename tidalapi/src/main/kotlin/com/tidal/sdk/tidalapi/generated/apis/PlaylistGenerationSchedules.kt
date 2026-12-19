package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationSchedulesCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationSchedulesCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationSchedulesMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationSchedulesPlaylistSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationSchedulesSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationSchedulesUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.PlaylistGenerationSchedulesUpdateSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface PlaylistGenerationSchedules {
    /**
     * GET playlistGenerationSchedules Get multiple playlistGenerationSchedules. Retrieves multiple
     * playlistGenerationSchedules by available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterPlaylistId Playlist id (e.g. &#x60;550e8400-e29b-41d4-a716-446655440000&#x60;)
     * @param include Include related resources. Available relationships: playlist (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: playlist (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: playlist.items (optional)
     * @return [PlaylistGenerationSchedulesMultiResourceDataDocument]
     */
    @GET("playlistGenerationSchedules")
    suspend fun playlistGenerationSchedulesGet(
        @Query("filter[playlist.id]")
        filterPlaylistId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<PlaylistGenerationSchedulesMultiResourceDataDocument>

    /**
     * DELETE playlistGenerationSchedules/{id} Delete single playlistGenerationSchedule. Deletes
     * existing playlistGenerationSchedule. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @return [MutationResponseDocument]
     */
    @DELETE("playlistGenerationSchedules/{id}")
    suspend fun playlistGenerationSchedulesIdDelete(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
    ): Response<MutationResponseDocument>

    /**
     * GET playlistGenerationSchedules/{id} Get single playlistGenerationSchedule. Retrieves single
     * playlistGenerationSchedule by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id
     * @param include Include related resources. Available relationships: playlist (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: playlist (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: playlist.items (optional)
     * @return [PlaylistGenerationSchedulesSingleResourceDataDocument]
     */
    @GET("playlistGenerationSchedules/{id}")
    suspend fun playlistGenerationSchedulesIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<PlaylistGenerationSchedulesSingleResourceDataDocument>

    /**
     * PATCH playlistGenerationSchedules/{id} Update single playlistGenerationSchedule. Updates
     * existing playlistGenerationSchedule. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `CONFLICT`: Resource conflict `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in
     *   progress for this idempotency key `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key
     *   reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param playlistGenerationSchedulesUpdateOperationPayload (optional)
     * @return [PlaylistGenerationSchedulesUpdateSingleResourceDataDocument]
     */
    @PATCH("playlistGenerationSchedules/{id}")
    suspend fun playlistGenerationSchedulesIdPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        playlistGenerationSchedulesUpdateOperationPayload:
            PlaylistGenerationSchedulesUpdateOperationPayload? =
            null,
    ): Response<PlaylistGenerationSchedulesUpdateSingleResourceDataDocument>

    /**
     * GET playlistGenerationSchedules/{id}/relationships/playlist Get playlist relationship
     * (\&quot;to-one\&quot;). Retrieves playlist relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id
     * @param include Include related resources. Available relationships: playlist (optional)
     * @param includeLinkage Return nested relationship linkage on included playlist resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: playlist.items (optional)
     * @return [PlaylistGenerationSchedulesPlaylistSingleRelationshipDataDocument]
     */
    @GET("playlistGenerationSchedules/{id}/relationships/playlist")
    suspend fun playlistGenerationSchedulesIdRelationshipsPlaylistGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<PlaylistGenerationSchedulesPlaylistSingleRelationshipDataDocument>

    /**
     * POST playlistGenerationSchedules Create single playlistGenerationSchedule. Creates a new
     * playlistGenerationSchedule. Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `CONFLICT`: Resource conflict `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in
     *   progress for this idempotency key `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key
     *   reused for a different request `QUOTA_EXCEEDED`: Quota exceeded
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param playlistGenerationSchedulesCreateOperationPayload (optional)
     * @return [PlaylistGenerationSchedulesCreateSingleResourceDataDocument]
     */
    @POST("playlistGenerationSchedules")
    suspend fun playlistGenerationSchedulesPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        playlistGenerationSchedulesCreateOperationPayload:
            PlaylistGenerationSchedulesCreateOperationPayload? =
            null,
    ): Response<PlaylistGenerationSchedulesCreateSingleResourceDataDocument>
}
