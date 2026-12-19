package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.AcceptedTermsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.AcceptedTermsCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.AcceptedTermsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.AcceptedTermsOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.AcceptedTermsTermsSingleRelationshipDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface AcceptedTerms {

    /** enum for parameter filterTermsTermsType */
    @Serializable
    enum class FilterTermsTermsTypeAcceptedTermsGet(val value: kotlin.String) {
        @SerialName(value = "DEVELOPER") DEVELOPER("DEVELOPER"),
        @SerialName(value = "UPLOAD_MARKETPLACE") UPLOAD_MARKETPLACE("UPLOAD_MARKETPLACE"),
        @SerialName(value = "MERCH_GUIDELINES") MERCH_GUIDELINES("MERCH_GUIDELINES"),
        @SerialName(value = "TIDAL_CONNECT_DEVELOPER")
        TIDAL_CONNECT_DEVELOPER("TIDAL_CONNECT_DEVELOPER"),
    }

    /**
     * GET acceptedTerms Get multiple acceptedTerms. Retrieves multiple acceptedTerms by available
     * filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterOwnersId User id. Also accepts &#x60;me&#x60;.
     * @param filterTermsTermsType One of: DEVELOPER, UPLOAD_MARKETPLACE, MERCH_GUIDELINES,
     *   TIDAL_CONNECT_DEVELOPER (e.g. &#x60;DEVELOPER&#x60;)
     * @param filterTermsIsLatestVersion Filter by terms.isLatestVersion (optional)
     * @param include Include related resources. Available relationships: owners, terms (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners, terms (optional)
     * @return [AcceptedTermsMultiResourceDataDocument]
     */
    @GET("acceptedTerms")
    suspend fun acceptedTermsGet(
        @Query("filter[owners.id]")
        filterOwnersId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("filter[terms.termsType]")
        filterTermsTermsType: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("filter[terms.isLatestVersion]")
        filterTermsIsLatestVersion: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? =
            null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<AcceptedTermsMultiResourceDataDocument>

    /**
     * GET acceptedTerms/{id}/relationships/owners Get owners relationship (\&quot;to-many\&quot;).
     * Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Accepted terms id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [AcceptedTermsOwnersMultiRelationshipDataDocument]
     */
    @GET("acceptedTerms/{id}/relationships/owners")
    suspend fun acceptedTermsIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<AcceptedTermsOwnersMultiRelationshipDataDocument>

    /**
     * GET acceptedTerms/{id}/relationships/terms Get terms relationship (\&quot;to-one\&quot;).
     * Retrieves terms relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Accepted terms id
     * @param include Include related resources. Available relationships: terms (optional)
     * @return [AcceptedTermsTermsSingleRelationshipDataDocument]
     */
    @GET("acceptedTerms/{id}/relationships/terms")
    suspend fun acceptedTermsIdRelationshipsTermsGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
    ): Response<AcceptedTermsTermsSingleRelationshipDataDocument>

    /**
     * POST acceptedTerms Create single acceptedTerm. Creates a new acceptedTerm. Responses:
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
     * @param acceptedTermsCreateOperationPayload (optional)
     * @return [AcceptedTermsCreateSingleResourceDataDocument]
     */
    @POST("acceptedTerms")
    suspend fun acceptedTermsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body acceptedTermsCreateOperationPayload: AcceptedTermsCreateOperationPayload? = null,
    ): Response<AcceptedTermsCreateSingleResourceDataDocument>
}
