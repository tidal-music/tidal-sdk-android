package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import com.tidal.sdk.tidalapi.generated.models.OfflineTasksCollectionSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.OfflineTasksItemSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.OfflineTasksMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.OfflineTasksOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.OfflineTasksSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.OfflineTasksUpdateOperationPayload
import retrofit2.Response
import retrofit2.http.*

interface OfflineTasks {
    /**
     * GET offlineTasks Get multiple offlineTasks. Retrieves multiple offlineTasks by available
     * filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterInstallationId List of offline task IDs (e.g. &#x60;a468bee88def&#x60;)
     * @param include Include related resources. Available relationships: collection, item, owners
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: collection, item, owners (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: collection (optional)
     * @return [OfflineTasksMultiResourceDataDocument]
     */
    @GET("offlineTasks")
    suspend fun offlineTasksGet(
        @Query("filter[installation.id]")
        filterInstallationId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<OfflineTasksMultiResourceDataDocument>

    /**
     * GET offlineTasks/{id} Get single offlineTask. Retrieves single offlineTask by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Offline task id
     * @param include Include related resources. Available relationships: collection, item, owners
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: collection, item, owners (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: collection (optional)
     * @return [OfflineTasksSingleResourceDataDocument]
     */
    @GET("offlineTasks/{id}")
    suspend fun offlineTasksIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<OfflineTasksSingleResourceDataDocument>

    /**
     * PATCH offlineTasks/{id} Update single offlineTask. Updates existing offlineTask. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Offline task id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param offlineTasksUpdateOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @PATCH("offlineTasks/{id}")
    suspend fun offlineTasksIdPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body offlineTasksUpdateOperationPayload: OfflineTasksUpdateOperationPayload? = null,
    ): Response<MutationResponseDocument>

    /**
     * GET offlineTasks/{id}/relationships/collection Get collection relationship
     * (\&quot;to-one\&quot;). Retrieves collection relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Offline task id
     * @param include Include related resources. Available relationships: collection (optional)
     * @param includeLinkage Return nested relationship linkage on included collection resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: collection (optional)
     * @return [OfflineTasksCollectionSingleRelationshipDataDocument]
     */
    @GET("offlineTasks/{id}/relationships/collection")
    suspend fun offlineTasksIdRelationshipsCollectionGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<OfflineTasksCollectionSingleRelationshipDataDocument>

    /**
     * GET offlineTasks/{id}/relationships/item Get item relationship (\&quot;to-one\&quot;).
     * Retrieves item relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Offline task id
     * @param include Include related resources. Available relationships: item (optional)
     * @param includeLinkage Return nested relationship linkage on included item resources without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: item (optional)
     * @return [OfflineTasksItemSingleRelationshipDataDocument]
     */
    @GET("offlineTasks/{id}/relationships/item")
    suspend fun offlineTasksIdRelationshipsItemGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<OfflineTasksItemSingleRelationshipDataDocument>

    /**
     * GET offlineTasks/{id}/relationships/owners Get owners relationship (\&quot;to-many\&quot;).
     * Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Offline task id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [OfflineTasksOwnersMultiRelationshipDataDocument]
     */
    @GET("offlineTasks/{id}/relationships/owners")
    suspend fun offlineTasksIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<OfflineTasksOwnersMultiRelationshipDataDocument>
}
