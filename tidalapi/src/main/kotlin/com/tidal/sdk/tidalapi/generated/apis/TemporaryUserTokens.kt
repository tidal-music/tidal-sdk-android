package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.TemporaryUserTokensCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.TemporaryUserTokensCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.TemporaryUserTokensOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.TemporaryUserTokensSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface TemporaryUserTokens {
    /**
     * GET temporaryUserTokens/{id} Get single temporaryUserToken. Retrieves single
     * temporaryUserToken by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Temporary user token id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners (optional)
     * @return [TemporaryUserTokensSingleResourceDataDocument]
     */
    @GET("temporaryUserTokens/{id}")
    suspend fun temporaryUserTokensIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<TemporaryUserTokensSingleResourceDataDocument>

    /**
     * GET temporaryUserTokens/{id}/relationships/owners Get owners relationship
     * (\&quot;to-many\&quot;). Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Temporary user token id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [TemporaryUserTokensOwnersMultiRelationshipDataDocument]
     */
    @GET("temporaryUserTokens/{id}/relationships/owners")
    suspend fun temporaryUserTokensIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<TemporaryUserTokensOwnersMultiRelationshipDataDocument>

    /**
     * POST temporaryUserTokens Create single temporaryUserToken. Creates a new temporaryUserToken.
     * Responses:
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
     * @param temporaryUserTokensCreateOperationPayload (optional)
     * @return [TemporaryUserTokensCreateSingleResourceDataDocument]
     */
    @POST("temporaryUserTokens")
    suspend fun temporaryUserTokensPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        temporaryUserTokensCreateOperationPayload: TemporaryUserTokensCreateOperationPayload? = null,
    ): Response<TemporaryUserTokensCreateSingleResourceDataDocument>
}
