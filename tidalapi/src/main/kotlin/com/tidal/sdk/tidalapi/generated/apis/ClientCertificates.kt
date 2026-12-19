package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ClientCertificatesCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ClientCertificatesCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ClientCertificatesOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ClientCertificatesSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface ClientCertificates {
    /**
     * GET clientCertificates/{id} Get single clientCertificate. Retrieves single clientCertificate
     * by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `REQUIRED_TERMS_NOT_ACCEPTED`: Latest terms and conditions must be accepted
     *   `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id TIDAL Connect client certificate identifier
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners (optional)
     * @return [ClientCertificatesSingleResourceDataDocument]
     */
    @GET("clientCertificates/{id}")
    suspend fun clientCertificatesIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<ClientCertificatesSingleResourceDataDocument>

    /**
     * GET clientCertificates/{id}/relationships/owners Get owners relationship
     * (\&quot;to-many\&quot;). Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `REQUIRED_TERMS_NOT_ACCEPTED`: Latest terms and conditions must be accepted
     *   `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id TIDAL Connect client certificate identifier
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ClientCertificatesOwnersMultiRelationshipDataDocument]
     */
    @GET("clientCertificates/{id}/relationships/owners")
    suspend fun clientCertificatesIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ClientCertificatesOwnersMultiRelationshipDataDocument>

    /**
     * POST clientCertificates Create single clientCertificate. Creates a new clientCertificate.
     * Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `REQUIRED_TERMS_NOT_ACCEPTED`: Latest terms and conditions must be accepted
     *   `UNAUTHORIZED`: Access forbidden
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
     * @param clientCertificatesCreateOperationPayload (optional)
     * @return [ClientCertificatesCreateSingleResourceDataDocument]
     */
    @POST("clientCertificates")
    suspend fun clientCertificatesPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        clientCertificatesCreateOperationPayload: ClientCertificatesCreateOperationPayload? = null,
    ): Response<ClientCertificatesCreateSingleResourceDataDocument>
}
