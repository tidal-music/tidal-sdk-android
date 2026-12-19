package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.StudioHomeInsightTilesItemsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.StudioHomeInsightTilesSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface StudioHomeInsightTiles {
    /**
     * GET studioHomeInsightTiles/{id} Get single studioHomeInsightTile. Retrieves single
     * studioHomeInsightTile by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Studio Home insight tile id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: items (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: items (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: items.topTracks (optional)
     * @return [StudioHomeInsightTilesSingleResourceDataDocument]
     */
    @GET("studioHomeInsightTiles/{id}")
    suspend fun studioHomeInsightTilesIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<StudioHomeInsightTilesSingleResourceDataDocument>

    /**
     * GET studioHomeInsightTiles/{id}/relationships/items Get items relationship
     * (\&quot;to-many\&quot;). The streams statistics of the user&#39;s artist over the last 28
     * days. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Studio Home insight tile id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: items (optional)
     * @param includeLinkage Return nested relationship linkage on included items resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: items.topTracks (optional)
     * @return [StudioHomeInsightTilesItemsMultiRelationshipDataDocument]
     */
    @GET("studioHomeInsightTiles/{id}/relationships/items")
    suspend fun studioHomeInsightTilesIdRelationshipsItemsGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<StudioHomeInsightTilesItemsMultiRelationshipDataDocument>
}
