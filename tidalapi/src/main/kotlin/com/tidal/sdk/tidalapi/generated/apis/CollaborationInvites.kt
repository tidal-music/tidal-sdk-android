package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.CollaborationInvitesCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.CollaborationInvitesCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.CollaborationInvitesMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.CollaborationInvitesOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.CollaborationInvitesSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.CollaborationInvitesSubjectSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import retrofit2.Response
import retrofit2.http.*

interface CollaborationInvites {
    /**
     * GET collaborationInvites Get multiple collaborationInvites. Retrieves multiple
     * collaborationInvites by available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterCode Invite code
     * @param include Include related resources. Available relationships: owners, subject (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners, subject (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: subject.items (optional)
     * @return [CollaborationInvitesMultiResourceDataDocument]
     */
    @Deprecated("This api was deprecated")
    @GET("collaborationInvites")
    suspend fun collaborationInvitesGet(
        @Query("filter[code]")
        filterCode: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<CollaborationInvitesMultiResourceDataDocument>

    /**
     * DELETE collaborationInvites/{id} Delete single collaborationInvite. Deletes existing
     * collaborationInvite. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Collaboration invite id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @return [MutationResponseDocument]
     */
    @Deprecated("This api was deprecated")
    @DELETE("collaborationInvites/{id}")
    suspend fun collaborationInvitesIdDelete(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
    ): Response<MutationResponseDocument>

    /**
     * GET collaborationInvites/{id} Get single collaborationInvite. Retrieves single
     * collaborationInvite by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Collaboration invite id
     * @param include Include related resources. Available relationships: owners, subject (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners, subject (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: subject.items (optional)
     * @return [CollaborationInvitesSingleResourceDataDocument]
     */
    @Deprecated("This api was deprecated")
    @GET("collaborationInvites/{id}")
    suspend fun collaborationInvitesIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<CollaborationInvitesSingleResourceDataDocument>

    /**
     * GET collaborationInvites/{id}/relationships/owners Get owners relationship
     * (\&quot;to-many\&quot;). Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Collaboration invite id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [CollaborationInvitesOwnersMultiRelationshipDataDocument]
     */
    @Deprecated("This api was deprecated")
    @GET("collaborationInvites/{id}/relationships/owners")
    suspend fun collaborationInvitesIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<CollaborationInvitesOwnersMultiRelationshipDataDocument>

    /**
     * GET collaborationInvites/{id}/relationships/subject Get subject relationship
     * (\&quot;to-one\&quot;). Retrieves subject relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Collaboration invite id
     * @param include Include related resources. Available relationships: subject (optional)
     * @param includeLinkage Return nested relationship linkage on included subject resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: subject.items (optional)
     * @return [CollaborationInvitesSubjectSingleRelationshipDataDocument]
     */
    @Deprecated("This api was deprecated")
    @GET("collaborationInvites/{id}/relationships/subject")
    suspend fun collaborationInvitesIdRelationshipsSubjectGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<CollaborationInvitesSubjectSingleRelationshipDataDocument>

    /**
     * POST collaborationInvites Create single collaborationInvite. Creates a new
     * collaborationInvite. Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     *   `QUOTA_EXCEEDED`: Quota exceeded `TOO_MANY_COLLABORATORS`: Playlist cannot have more than
     *   50 collaborators
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param collaborationInvitesCreateOperationPayload (optional)
     * @return [CollaborationInvitesCreateSingleResourceDataDocument]
     */
    @Deprecated("This api was deprecated")
    @POST("collaborationInvites")
    suspend fun collaborationInvitesPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        collaborationInvitesCreateOperationPayload: CollaborationInvitesCreateOperationPayload? =
            null,
    ): Response<CollaborationInvitesCreateSingleResourceDataDocument>
}
