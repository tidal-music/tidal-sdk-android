package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantInvitationsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantInvitationsCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantInvitationsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantInvitationsOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantInvitationsPreviewGrantSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantInvitationsSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantInvitationsSubjectSingleRelationshipDataDocument
import retrofit2.Response
import retrofit2.http.*

interface ResourceGrantInvitations {
    /**
     * GET resourceGrantInvitations Get multiple resourceGrantInvitations. Retrieves multiple
     * resourceGrantInvitations by available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterCode Invitation code (e.g. &#x60;42179b73-6f0c-405c-b926-2fdb45363c44&#x60;)
     *   (optional)
     * @param filterSelfAppliesTo Album, track or folder owned by the caller. Selects undeleted,
     *   unexpired invitations on the resource or its ancestors; used-up ones are included. Each
     *   keeps its own subject. Cannot be combined with other filters. Missing or non-owned
     *   resources and subjects without a live access node return no records. Ordered by expiry then
     *   ID; at most 20 invitations per page. Also accepts &#x60;folders:me&#x60;. (optional)
     * @param filterSubject Resource the invitations offer a role on. Also accepts
     *   &#x60;folders:me&#x60;. (optional)
     * @param include Include related resources. Available relationships: owners, previewGrant,
     *   subject (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners, previewGrant, subject (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: previewGrant.subject (optional)
     * @return [ResourceGrantInvitationsMultiResourceDataDocument]
     */
    @GET("resourceGrantInvitations")
    suspend fun resourceGrantInvitationsGet(
        @Query("filter[code]") filterCode: kotlin.String? = null,
        @Query("filter[self][appliesTo]") filterSelfAppliesTo: kotlin.String? = null,
        @Query("filter[subject]") filterSubject: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ResourceGrantInvitationsMultiResourceDataDocument>

    /**
     * DELETE resourceGrantInvitations/{id} Delete single resourceGrantInvitation. Delete the
     * invitation, ending redemption and its preview. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Invitation id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param revokeGrants Also revoke the grants redemptions issued; access from other sources
     *   stays. Defaults to false. (optional)
     * @return [MutationResponseDocument]
     */
    @DELETE("resourceGrantInvitations/{id}")
    suspend fun resourceGrantInvitationsIdDelete(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Query("revokeGrants") revokeGrants: kotlin.Boolean? = null,
    ): Response<MutationResponseDocument>

    /**
     * GET resourceGrantInvitations/{id} Get single resourceGrantInvitation. Retrieves single
     * resourceGrantInvitation by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Invitation id
     * @param include Include related resources. Available relationships: owners, previewGrant,
     *   subject (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners, previewGrant, subject (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: previewGrant.subject (optional)
     * @return [ResourceGrantInvitationsSingleResourceDataDocument]
     */
    @GET("resourceGrantInvitations/{id}")
    suspend fun resourceGrantInvitationsIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ResourceGrantInvitationsSingleResourceDataDocument>

    /**
     * GET resourceGrantInvitations/{id}/relationships/owners Get owners relationship
     * (\&quot;to-many\&quot;). Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Invitation id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ResourceGrantInvitationsOwnersMultiRelationshipDataDocument]
     */
    @GET("resourceGrantInvitations/{id}/relationships/owners")
    suspend fun resourceGrantInvitationsIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ResourceGrantInvitationsOwnersMultiRelationshipDataDocument>

    /**
     * GET resourceGrantInvitations/{id}/relationships/previewGrant Get previewGrant relationship
     * (\&quot;to-one\&quot;). Retrieves previewGrant relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Invitation id
     * @param include Include related resources. Available relationships: previewGrant (optional)
     * @param includeLinkage Return nested relationship linkage on included previewGrant resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: previewGrant.subject (optional)
     * @return [ResourceGrantInvitationsPreviewGrantSingleRelationshipDataDocument]
     */
    @GET("resourceGrantInvitations/{id}/relationships/previewGrant")
    suspend fun resourceGrantInvitationsIdRelationshipsPreviewGrantGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ResourceGrantInvitationsPreviewGrantSingleRelationshipDataDocument>

    /**
     * GET resourceGrantInvitations/{id}/relationships/subject Get subject relationship
     * (\&quot;to-one\&quot;). Retrieves subject relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Invitation id
     * @param include Include related resources. Available relationships: subject (optional)
     * @param includeLinkage Return nested relationship linkage on included subject resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: subject (optional)
     * @return [ResourceGrantInvitationsSubjectSingleRelationshipDataDocument]
     */
    @GET("resourceGrantInvitations/{id}/relationships/subject")
    suspend fun resourceGrantInvitationsIdRelationshipsSubjectGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ResourceGrantInvitationsSubjectSingleRelationshipDataDocument>

    /**
     * POST resourceGrantInvitations Create single resourceGrantInvitation. Creates a new
     * resourceGrantInvitation. Responses:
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
     * @param resourceGrantInvitationsCreateOperationPayload (optional)
     * @return [ResourceGrantInvitationsCreateSingleResourceDataDocument]
     */
    @POST("resourceGrantInvitations")
    suspend fun resourceGrantInvitationsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        resourceGrantInvitationsCreateOperationPayload:
            ResourceGrantInvitationsCreateOperationPayload? =
            null,
    ): Response<ResourceGrantInvitationsCreateSingleResourceDataDocument>
}
