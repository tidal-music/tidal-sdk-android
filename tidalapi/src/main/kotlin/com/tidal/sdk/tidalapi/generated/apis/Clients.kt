package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ClientsCertificatesMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ClientsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ClientsCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ClientsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ClientsOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ClientsSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ClientsUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ClientsUpdateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import retrofit2.Response
import retrofit2.http.*

interface Clients {
    /**
     * GET clients Get multiple clients. Retrieves multiple clients by available filters, or without
     * if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `REQUIRED_TERMS_NOT_ACCEPTED`: Latest terms and conditions must be accepted
     *   `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterOwnersId User id. Also accepts &#x60;me&#x60;.
     * @param include Include related resources. Available relationships: certificates, owners
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: certificates, owners (optional)
     * @return [ClientsMultiResourceDataDocument]
     */
    @GET("clients")
    suspend fun clientsGet(
        @Query("filter[owners.id]")
        filterOwnersId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<ClientsMultiResourceDataDocument>

    /**
     * DELETE clients/{id} Delete single client. Deletes existing client. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `REQUIRED_TERMS_NOT_ACCEPTED`: Latest terms and conditions must be accepted
     *   `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id OAuth client identifier
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @return [MutationResponseDocument]
     */
    @DELETE("clients/{id}")
    suspend fun clientsIdDelete(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
    ): Response<MutationResponseDocument>

    /**
     * GET clients/{id} Get single client. Retrieves single client by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `REQUIRED_TERMS_NOT_ACCEPTED`: Latest terms and conditions must be accepted
     *   `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id OAuth client identifier
     * @param include Include related resources. Available relationships: certificates, owners
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: certificates, owners (optional)
     * @return [ClientsSingleResourceDataDocument]
     */
    @GET("clients/{id}")
    suspend fun clientsIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<ClientsSingleResourceDataDocument>

    /**
     * PATCH clients/{id} Update single client. Updates existing client. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `REQUIRED_TERMS_NOT_ACCEPTED`: Latest terms and conditions must be accepted
     *   `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     *   `QUOTA_EXCEEDED`: Quota exceeded
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id OAuth client identifier
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param clientsUpdateOperationPayload (optional)
     * @return [ClientsUpdateSingleResourceDataDocument]
     */
    @PATCH("clients/{id}")
    suspend fun clientsIdPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body clientsUpdateOperationPayload: ClientsUpdateOperationPayload? = null,
    ): Response<ClientsUpdateSingleResourceDataDocument>

    /**
     * GET clients/{id}/relationships/certificates Get certificates relationship
     * (\&quot;to-many\&quot;). Retrieves certificates relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id OAuth client identifier
     * @param include Include related resources. Available relationships: certificates (optional)
     * @param includeLinkage Return nested relationship linkage on included certificates resources
     *   without related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ClientsCertificatesMultiRelationshipDataDocument]
     */
    @GET("clients/{id}/relationships/certificates")
    suspend fun clientsIdRelationshipsCertificatesGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ClientsCertificatesMultiRelationshipDataDocument>

    /**
     * GET clients/{id}/relationships/owners Get owners relationship (\&quot;to-many\&quot;).
     * Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id OAuth client identifier
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ClientsOwnersMultiRelationshipDataDocument]
     */
    @GET("clients/{id}/relationships/owners")
    suspend fun clientsIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ClientsOwnersMultiRelationshipDataDocument>

    /**
     * POST clients Create single client. Creates a new client. Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `REQUIRED_TERMS_NOT_ACCEPTED`: Latest terms and conditions must be accepted
     *   `UNAUTHORIZED`: Access forbidden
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
     * @param clientsCreateOperationPayload (optional)
     * @return [ClientsCreateSingleResourceDataDocument]
     */
    @POST("clients")
    suspend fun clientsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body clientsCreateOperationPayload: ClientsCreateOperationPayload? = null,
    ): Response<ClientsCreateSingleResourceDataDocument>
}
