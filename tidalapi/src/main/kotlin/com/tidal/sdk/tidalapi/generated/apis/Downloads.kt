package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.DownloadsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.DownloadsOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.DownloadsSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface Downloads {
    /**
     * GET downloads Get multiple downloads. Retrieves multiple downloads by available filters, or
     * without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterId Download id (e.g. &#x60;VFJBQ0tTOjEyMzQ1&#x60;)
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners (optional)
     * @return [DownloadsMultiResourceDataDocument]
     */
    @GET("downloads")
    suspend fun downloadsGet(
        @Query("filter[id]") filterId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<DownloadsMultiResourceDataDocument>

    /**
     * GET downloads/{id} Get single download. Retrieves single download by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Download id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners (optional)
     * @return [DownloadsSingleResourceDataDocument]
     */
    @GET("downloads/{id}")
    suspend fun downloadsIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<DownloadsSingleResourceDataDocument>

    /**
     * GET downloads/{id}/relationships/owners Get owners relationship (\&quot;to-many\&quot;).
     * Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Download id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [DownloadsOwnersMultiRelationshipDataDocument]
     */
    @GET("downloads/{id}/relationships/owners")
    suspend fun downloadsIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<DownloadsOwnersMultiRelationshipDataDocument>
}
