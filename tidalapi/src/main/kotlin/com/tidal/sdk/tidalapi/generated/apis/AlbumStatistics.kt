package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.AlbumStatisticsOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.AlbumStatisticsSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface AlbumStatistics {
    /**
     * GET albumStatistics/{id} Get single albumStatistic. Retrieves single albumStatistic by id.
     * Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Album statistic id
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners (optional)
     * @return [AlbumStatisticsSingleResourceDataDocument]
     */
    @GET("albumStatistics/{id}")
    suspend fun albumStatisticsIdGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<AlbumStatisticsSingleResourceDataDocument>

    /**
     * GET albumStatistics/{id}/relationships/owners Get owners relationship
     * (\&quot;to-many\&quot;). Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Album statistic id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [AlbumStatisticsOwnersMultiRelationshipDataDocument]
     */
    @GET("albumStatistics/{id}/relationships/owners")
    suspend fun albumStatisticsIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<AlbumStatisticsOwnersMultiRelationshipDataDocument>
}
