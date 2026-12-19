package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.StudioHomeMerchTilesItemsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.StudioHomeMerchTilesSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.StudioHomeMerchTilesSquareConnectionSingleRelationshipDataDocument
import retrofit2.Response
import retrofit2.http.*

interface StudioHomeMerchTiles {
    /**
     * GET studioHomeMerchTiles/{id} Get single studioHomeMerchTile. Retrieves single
     * studioHomeMerchTile by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Studio Home merch tile id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: items, squareConnection
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: items, squareConnection (optional)
     * @return [StudioHomeMerchTilesSingleResourceDataDocument]
     */
    @GET("studioHomeMerchTiles/{id}")
    suspend fun studioHomeMerchTilesIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<StudioHomeMerchTilesSingleResourceDataDocument>

    /**
     * GET studioHomeMerchTiles/{id}/relationships/items Get items relationship
     * (\&quot;to-many\&quot;). The seller&#39;s catalog items, in title order; empty until the
     * latest merch guidelines are accepted. A page can be short or empty and still have a next
     * cursor. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Studio Home merch tile id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: items (optional)
     * @param includeLinkage Return nested relationship linkage on included items resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [StudioHomeMerchTilesItemsMultiRelationshipDataDocument]
     */
    @GET("studioHomeMerchTiles/{id}/relationships/items")
    suspend fun studioHomeMerchTilesIdRelationshipsItemsGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<StudioHomeMerchTilesItemsMultiRelationshipDataDocument>

    /**
     * GET studioHomeMerchTiles/{id}/relationships/squareConnection Get squareConnection
     * relationship (\&quot;to-one\&quot;). The seller&#39;s Square connection; empty when they have
     * none. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Studio Home merch tile id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: squareConnection
     *   (optional)
     * @param includeLinkage Return nested relationship linkage on included squareConnection
     *   resources without related content. (optional)
     * @return [StudioHomeMerchTilesSquareConnectionSingleRelationshipDataDocument]
     */
    @GET("studioHomeMerchTiles/{id}/relationships/squareConnection")
    suspend fun studioHomeMerchTilesIdRelationshipsSquareConnectionGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<StudioHomeMerchTilesSquareConnectionSingleRelationshipDataDocument>
}
