package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ArtistClaimsAcceptedArtistsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistClaimsAcceptedArtistsRelationshipUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ArtistClaimsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ArtistClaimsCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistClaimsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistClaimsOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistClaimsRecommendedArtistsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistClaimsSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistClaimsUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import retrofit2.Response
import retrofit2.http.*

interface ArtistClaims {
    /**
     * GET artistClaims Get multiple artistClaims. Retrieves multiple artistClaims by available
     * filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterOwnersId User id. Also accepts &#x60;me&#x60;.
     * @param include Include related resources. Available relationships: acceptedArtists, owners,
     *   recommendedArtists (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: acceptedArtists, owners, recommendedArtists (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: acceptedArtists.albums (optional)
     * @return [ArtistClaimsMultiResourceDataDocument]
     */
    @GET("artistClaims")
    suspend fun artistClaimsGet(
        @Query("filter[owners.id]")
        filterOwnersId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistClaimsMultiResourceDataDocument>

    /**
     * DELETE artistClaims/{id} Delete single artistClaim. Deletes existing artistClaim. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Artist claim id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @return [MutationResponseDocument]
     */
    @DELETE("artistClaims/{id}")
    suspend fun artistClaimsIdDelete(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
    ): Response<MutationResponseDocument>

    /**
     * GET artistClaims/{id} Get single artistClaim. Retrieves single artistClaim by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Artist claim id
     * @param include Include related resources. Available relationships: acceptedArtists, owners,
     *   recommendedArtists (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: acceptedArtists, owners, recommendedArtists (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: acceptedArtists.albums (optional)
     * @return [ArtistClaimsSingleResourceDataDocument]
     */
    @GET("artistClaims/{id}")
    suspend fun artistClaimsIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistClaimsSingleResourceDataDocument>

    /**
     * PATCH artistClaims/{id} Update single artistClaim. Updates existing artistClaim. Responses:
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
     * @param id Artist claim id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param artistClaimsUpdateOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @PATCH("artistClaims/{id}")
    suspend fun artistClaimsIdPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body artistClaimsUpdateOperationPayload: ArtistClaimsUpdateOperationPayload? = null,
    ): Response<MutationResponseDocument>

    /**
     * GET artistClaims/{id}/relationships/acceptedArtists Get acceptedArtists relationship
     * (\&quot;to-many\&quot;). Retrieves acceptedArtists relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Artist claim id
     * @param include Include related resources. Available relationships: acceptedArtists (optional)
     * @param includeLinkage Return nested relationship linkage on included acceptedArtists
     *   resources without related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: acceptedArtists.albums (optional)
     * @return [ArtistClaimsAcceptedArtistsMultiRelationshipDataDocument]
     */
    @GET("artistClaims/{id}/relationships/acceptedArtists")
    suspend fun artistClaimsIdRelationshipsAcceptedArtistsGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistClaimsAcceptedArtistsMultiRelationshipDataDocument>

    /**
     * PATCH artistClaims/{id}/relationships/acceptedArtists Update acceptedArtists relationship
     * (\&quot;to-many\&quot;). Accepts one recommended artist and processes the claim, merging
     * profile metadata or moving claimed albums according to the recommendation. Empty data cancels
     * the claim; it does not delete any artist. Returns an acknowledgement. Responses:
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
     * @param id Artist claim id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param artistClaimsAcceptedArtistsRelationshipUpdateOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @PATCH("artistClaims/{id}/relationships/acceptedArtists")
    suspend fun artistClaimsIdRelationshipsAcceptedArtistsPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        artistClaimsAcceptedArtistsRelationshipUpdateOperationPayload:
            ArtistClaimsAcceptedArtistsRelationshipUpdateOperationPayload? =
            null,
    ): Response<MutationResponseDocument>

    /**
     * GET artistClaims/{id}/relationships/owners Get owners relationship (\&quot;to-many\&quot;).
     * Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Artist claim id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ArtistClaimsOwnersMultiRelationshipDataDocument]
     */
    @GET("artistClaims/{id}/relationships/owners")
    suspend fun artistClaimsIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ArtistClaimsOwnersMultiRelationshipDataDocument>

    /**
     * GET artistClaims/{id}/relationships/recommendedArtists Get recommendedArtists relationship
     * (\&quot;to-many\&quot;). Retrieves recommendedArtists relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Artist claim id
     * @param include Include related resources. Available relationships: recommendedArtists
     *   (optional)
     * @param includeLinkage Return nested relationship linkage on included recommendedArtists
     *   resources without related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: recommendedArtists.albums (optional)
     * @return [ArtistClaimsRecommendedArtistsMultiRelationshipDataDocument]
     */
    @GET("artistClaims/{id}/relationships/recommendedArtists")
    suspend fun artistClaimsIdRelationshipsRecommendedArtistsGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistClaimsRecommendedArtistsMultiRelationshipDataDocument>

    /**
     * POST artistClaims Create single artistClaim. Creates a new artistClaim. Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param artistClaimsCreateOperationPayload (optional)
     * @return [ArtistClaimsCreateSingleResourceDataDocument]
     */
    @POST("artistClaims")
    suspend fun artistClaimsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body artistClaimsCreateOperationPayload: ArtistClaimsCreateOperationPayload? = null,
    ): Response<ArtistClaimsCreateSingleResourceDataDocument>
}
