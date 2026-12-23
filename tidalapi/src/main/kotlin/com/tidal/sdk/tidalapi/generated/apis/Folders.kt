package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.FoldersChildrenMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.FoldersCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.FoldersCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.FoldersLocationSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.FoldersMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.FoldersOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.FoldersParentSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.FoldersPreviewMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.FoldersSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.FoldersUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.FoldersUpdateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import retrofit2.Response
import retrofit2.http.*

interface Folders {
    /**
     * GET folders Get multiple folders. Retrieves multiple folders by available filters, or without
     * if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterId Folder id (e.g. &#x60;e3226624-355b-48f8-aa93-db42532caa66&#x60;). Also
     *   accepts &#x60;me&#x60;.
     * @param include Include related resources. Available relationships: children, location,
     *   owners, parent, preview (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: children, location, owners, parent, preview (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: children.subject (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [FoldersMultiResourceDataDocument]
     */
    @GET("folders")
    suspend fun foldersGet(
        @Query("filter[id]") filterId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<FoldersMultiResourceDataDocument>

    /**
     * DELETE folders/{id} Delete single folder. Deletes existing folder. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `CONFLICT`: Resource conflict `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in
     *   progress for this idempotency key `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key
     *   reused for a different request `QUOTA_EXCEEDED`: Quota exceeded
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Folder id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [MutationResponseDocument]
     */
    @DELETE("folders/{id}")
    suspend fun foldersIdDelete(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<MutationResponseDocument>

    /**
     * GET folders/{id} Get single folder. Retrieves single folder by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Folder id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: children, location,
     *   owners, parent, preview (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: children, location, owners, parent, preview (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: children.subject (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [FoldersSingleResourceDataDocument]
     */
    @GET("folders/{id}")
    suspend fun foldersIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<FoldersSingleResourceDataDocument>

    /**
     * PATCH folders/{id} Update single folder. Updates existing folder. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Folder id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @param foldersUpdateOperationPayload (optional)
     * @return [FoldersUpdateSingleResourceDataDocument]
     */
    @PATCH("folders/{id}")
    suspend fun foldersIdPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
        @Body foldersUpdateOperationPayload: FoldersUpdateOperationPayload? = null,
    ): Response<FoldersUpdateSingleResourceDataDocument>

    /**
     * GET folders/{id}/relationships/children Get children relationship (\&quot;to-many\&quot;).
     * Lists folder items newest first by placement timestamp, with ID as a stable tie-breaker.
     * Moving to another parent resets the timestamp; renaming preserves it. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Folder id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: children (optional)
     * @param includeLinkage Return nested relationship linkage on included children resources
     *   without related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: children.subject (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [FoldersChildrenMultiRelationshipDataDocument]
     */
    @GET("folders/{id}/relationships/children")
    suspend fun foldersIdRelationshipsChildrenGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<FoldersChildrenMultiRelationshipDataDocument>

    /**
     * GET folders/{id}/relationships/location Get location relationship (\&quot;to-one\&quot;).
     * Retrieves location relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Folder id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: location (optional)
     * @param includeLinkage Return nested relationship linkage on included location resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: location.children.subject (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [FoldersLocationSingleRelationshipDataDocument]
     */
    @GET("folders/{id}/relationships/location")
    suspend fun foldersIdRelationshipsLocationGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<FoldersLocationSingleRelationshipDataDocument>

    /**
     * GET folders/{id}/relationships/owners Get owners relationship (\&quot;to-many\&quot;).
     * Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Folder id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [FoldersOwnersMultiRelationshipDataDocument]
     */
    @GET("folders/{id}/relationships/owners")
    suspend fun foldersIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<FoldersOwnersMultiRelationshipDataDocument>

    /**
     * GET folders/{id}/relationships/parent Get parent relationship (\&quot;to-one\&quot;).
     * Deprecated. Use location. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Folder id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: parent (optional)
     * @param includeLinkage Return nested relationship linkage on included parent resources without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: parent.children.subject (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [FoldersParentSingleRelationshipDataDocument]
     */
    @Deprecated("This api was deprecated")
    @GET("folders/{id}/relationships/parent")
    suspend fun foldersIdRelationshipsParentGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<FoldersParentSingleRelationshipDataDocument>

    /**
     * GET folders/{id}/relationships/preview Get preview relationship (\&quot;to-many\&quot;). The
     * first four items of this folder, as &#x60;children&#x60; lists them. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Folder id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: preview (optional)
     * @param includeLinkage Return nested relationship linkage on included preview resources
     *   without related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: preview.subject (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [FoldersPreviewMultiRelationshipDataDocument]
     */
    @GET("folders/{id}/relationships/preview")
    suspend fun foldersIdRelationshipsPreviewGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<FoldersPreviewMultiRelationshipDataDocument>

    /**
     * POST folders Create single folder. Creates a new folder. Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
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
     * @param foldersCreateOperationPayload (optional)
     * @return [FoldersCreateSingleResourceDataDocument]
     */
    @POST("folders")
    suspend fun foldersPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body foldersCreateOperationPayload: FoldersCreateOperationPayload? = null,
    ): Response<FoldersCreateSingleResourceDataDocument>
}
