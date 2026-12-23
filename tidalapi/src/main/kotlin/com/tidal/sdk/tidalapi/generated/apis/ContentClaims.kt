package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ContentClaimsClaimedResourceSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ContentClaimsClaimingArtistSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ContentClaimsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ContentClaimsCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ContentClaimsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ContentClaimsOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ContentClaimsSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface ContentClaims {
    /**
     * GET contentClaims Get multiple contentClaims. Retrieves multiple contentClaims by available
     * filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterOwnersId User id. Also accepts &#x60;me&#x60;.
     * @param include Include related resources. Available relationships: claimedResource,
     *   claimingArtist, owners (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: claimedResource, claimingArtist, owners (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: claimedResource (optional)
     * @return [ContentClaimsMultiResourceDataDocument]
     */
    @GET("contentClaims")
    suspend fun contentClaimsGet(
        @Query("filter[owners.id]")
        filterOwnersId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ContentClaimsMultiResourceDataDocument>

    /**
     * GET contentClaims/{id} Get single contentClaim. Retrieves single contentClaim by id.
     * Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Content claim id
     * @param include Include related resources. Available relationships: claimedResource,
     *   claimingArtist, owners (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: claimedResource, claimingArtist, owners (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: claimedResource (optional)
     * @return [ContentClaimsSingleResourceDataDocument]
     */
    @GET("contentClaims/{id}")
    suspend fun contentClaimsIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ContentClaimsSingleResourceDataDocument>

    /**
     * GET contentClaims/{id}/relationships/claimedResource Get claimedResource relationship
     * (\&quot;to-one\&quot;). Retrieves claimedResource relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Content claim id
     * @param include Include related resources. Available relationships: claimedResource (optional)
     * @param includeLinkage Return nested relationship linkage on included claimedResource
     *   resources without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: claimedResource (optional)
     * @return [ContentClaimsClaimedResourceSingleRelationshipDataDocument]
     */
    @GET("contentClaims/{id}/relationships/claimedResource")
    suspend fun contentClaimsIdRelationshipsClaimedResourceGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ContentClaimsClaimedResourceSingleRelationshipDataDocument>

    /**
     * GET contentClaims/{id}/relationships/claimingArtist Get claimingArtist relationship
     * (\&quot;to-one\&quot;). Retrieves claimingArtist relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Content claim id
     * @param include Include related resources. Available relationships: claimingArtist (optional)
     * @param includeLinkage Return nested relationship linkage on included claimingArtist resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: claimingArtist.albums (optional)
     * @return [ContentClaimsClaimingArtistSingleRelationshipDataDocument]
     */
    @GET("contentClaims/{id}/relationships/claimingArtist")
    suspend fun contentClaimsIdRelationshipsClaimingArtistGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ContentClaimsClaimingArtistSingleRelationshipDataDocument>

    /**
     * GET contentClaims/{id}/relationships/owners Get owners relationship (\&quot;to-many\&quot;).
     * Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Content claim id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ContentClaimsOwnersMultiRelationshipDataDocument]
     */
    @GET("contentClaims/{id}/relationships/owners")
    suspend fun contentClaimsIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ContentClaimsOwnersMultiRelationshipDataDocument>

    /**
     * POST contentClaims Create single contentClaim. Creates a new contentClaim. Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `CONFLICT`: Resource conflict `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in
     *   progress for this idempotency key `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key
     *   reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param contentClaimsCreateOperationPayload (optional)
     * @return [ContentClaimsCreateSingleResourceDataDocument]
     */
    @POST("contentClaims")
    suspend fun contentClaimsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body contentClaimsCreateOperationPayload: ContentClaimsCreateOperationPayload? = null,
    ): Response<ContentClaimsCreateSingleResourceDataDocument>
}
