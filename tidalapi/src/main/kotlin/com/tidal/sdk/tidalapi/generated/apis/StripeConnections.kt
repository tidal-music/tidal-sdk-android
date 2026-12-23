package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.StripeConnectionsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.StripeConnectionsCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.StripeConnectionsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.StripeConnectionsOwnersMultiRelationshipDataDocument
import retrofit2.Response
import retrofit2.http.*

interface StripeConnections {
    /**
     * GET stripeConnections Get multiple stripeConnections. Retrieves multiple stripeConnections by
     * available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterOwnersId User id. Also accepts &#x60;me&#x60;.
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners (optional)
     * @return [StripeConnectionsMultiResourceDataDocument]
     */
    @GET("stripeConnections")
    suspend fun stripeConnectionsGet(
        @Query("filter[owners.id]")
        filterOwnersId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<StripeConnectionsMultiResourceDataDocument>

    /**
     * GET stripeConnections/{id}/relationships/owners Get owners relationship
     * (\&quot;to-many\&quot;). Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Stripe connection id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [StripeConnectionsOwnersMultiRelationshipDataDocument]
     */
    @GET("stripeConnections/{id}/relationships/owners")
    suspend fun stripeConnectionsIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<StripeConnectionsOwnersMultiRelationshipDataDocument>

    /**
     * POST stripeConnections Create single stripeConnection. Creates a new stripeConnection.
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
     * @param stripeConnectionsCreateOperationPayload (optional)
     * @return [StripeConnectionsCreateSingleResourceDataDocument]
     */
    @POST("stripeConnections")
    suspend fun stripeConnectionsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        stripeConnectionsCreateOperationPayload: StripeConnectionsCreateOperationPayload? = null,
    ): Response<StripeConnectionsCreateSingleResourceDataDocument>
}
