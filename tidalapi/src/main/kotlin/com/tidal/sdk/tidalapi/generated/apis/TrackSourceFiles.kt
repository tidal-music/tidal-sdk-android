package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.TrackSourceFilesCommentSummarySingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.TrackSourceFilesCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.TrackSourceFilesCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.TrackSourceFilesOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.TrackSourceFilesReactionSummarySingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.TrackSourceFilesSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.TrackSourceFilesTrackSingleRelationshipDataDocument
import retrofit2.Response
import retrofit2.http.*

interface TrackSourceFiles {
    /**
     * GET trackSourceFiles/{id} Get single trackSourceFile. Retrieves single trackSourceFile by id.
     * Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Track source file id
     * @param include Include related resources. Available relationships: commentSummary, owners,
     *   reactionSummary, track (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: commentSummary, owners, reactionSummary, track (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: commentSummary.subject.track (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [TrackSourceFilesSingleResourceDataDocument]
     */
    @GET("trackSourceFiles/{id}")
    suspend fun trackSourceFilesIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<TrackSourceFilesSingleResourceDataDocument>

    /**
     * GET trackSourceFiles/{id}/relationships/commentSummary Get commentSummary relationship
     * (\&quot;to-one\&quot;). Retrieves commentSummary relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Track source file id
     * @param include Include related resources. Available relationships: commentSummary (optional)
     * @param includeLinkage Return nested relationship linkage on included commentSummary resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: commentSummary.subject.track (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [TrackSourceFilesCommentSummarySingleRelationshipDataDocument]
     */
    @GET("trackSourceFiles/{id}/relationships/commentSummary")
    suspend fun trackSourceFilesIdRelationshipsCommentSummaryGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<TrackSourceFilesCommentSummarySingleRelationshipDataDocument>

    /**
     * GET trackSourceFiles/{id}/relationships/owners Get owners relationship
     * (\&quot;to-many\&quot;). Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Track source file id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [TrackSourceFilesOwnersMultiRelationshipDataDocument]
     */
    @GET("trackSourceFiles/{id}/relationships/owners")
    suspend fun trackSourceFilesIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<TrackSourceFilesOwnersMultiRelationshipDataDocument>

    /**
     * GET trackSourceFiles/{id}/relationships/reactionSummary Get reactionSummary relationship
     * (\&quot;to-one\&quot;). Retrieves reactionSummary relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Track source file id
     * @param include Include related resources. Available relationships: reactionSummary (optional)
     * @param includeLinkage Return nested relationship linkage on included reactionSummary
     *   resources without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: reactionSummary.subject.track (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [TrackSourceFilesReactionSummarySingleRelationshipDataDocument]
     */
    @GET("trackSourceFiles/{id}/relationships/reactionSummary")
    suspend fun trackSourceFilesIdRelationshipsReactionSummaryGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<TrackSourceFilesReactionSummarySingleRelationshipDataDocument>

    /**
     * GET trackSourceFiles/{id}/relationships/track Get track relationship (\&quot;to-one\&quot;).
     * The track this file is the source of. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Track source file id
     * @param include Include related resources. Available relationships: track (optional)
     * @param includeLinkage Return nested relationship linkage on included track resources without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: track (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [TrackSourceFilesTrackSingleRelationshipDataDocument]
     */
    @GET("trackSourceFiles/{id}/relationships/track")
    suspend fun trackSourceFilesIdRelationshipsTrackGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<TrackSourceFilesTrackSingleRelationshipDataDocument>

    /**
     * POST trackSourceFiles Create single trackSourceFile. Create a track source file. &lt;p/&gt;
     * The response contains an upload link that must be used to upload the actual
     * content.&lt;p/&gt; The headers in the upload link response must be sent doing the actual
     * upload. Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     *   `QUOTA_EXCEEDED`: Quota exceeded
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param trackSourceFilesCreateOperationPayload (optional)
     * @return [TrackSourceFilesCreateSingleResourceDataDocument]
     */
    @POST("trackSourceFiles")
    suspend fun trackSourceFilesPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body trackSourceFilesCreateOperationPayload: TrackSourceFilesCreateOperationPayload? = null,
    ): Response<TrackSourceFilesCreateSingleResourceDataDocument>
}
