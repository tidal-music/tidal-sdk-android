package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ArtistStreamsStatisticsArtistSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistStreamsStatisticsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistStreamsStatisticsTopTracksMultiRelationshipDataDocument
import retrofit2.Response
import retrofit2.http.*

interface ArtistStreamsStatistics {
    /**
     * GET artistStreamsStatistics Get multiple artistStreamsStatistics. Retrieves multiple
     * artistStreamsStatistics by available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterArtistId Artist ID. Every published range of the artist is returned (e.g.
     *   &#x60;1566&#x60;)
     * @param include Include related resources. Available relationships: artist, topTracks
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: artist, topTracks (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: artist.albums (optional)
     * @return [ArtistStreamsStatisticsMultiResourceDataDocument]
     */
    @GET("artistStreamsStatistics")
    suspend fun artistStreamsStatisticsGet(
        @Query("filter[artist.id]")
        filterArtistId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistStreamsStatisticsMultiResourceDataDocument>

    /**
     * GET artistStreamsStatistics/{id}/relationships/artist Get artist relationship
     * (\&quot;to-one\&quot;). Retrieves artist relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Artist streams statistics id
     * @param include Include related resources. Available relationships: artist (optional)
     * @param includeLinkage Return nested relationship linkage on included artist resources without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: artist.albums (optional)
     * @return [ArtistStreamsStatisticsArtistSingleRelationshipDataDocument]
     */
    @GET("artistStreamsStatistics/{id}/relationships/artist")
    suspend fun artistStreamsStatisticsIdRelationshipsArtistGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistStreamsStatisticsArtistSingleRelationshipDataDocument>

    /**
     * GET artistStreamsStatistics/{id}/relationships/topTracks Get topTracks relationship
     * (\&quot;to-many\&quot;). Retrieves topTracks relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Artist streams statistics id
     * @param include Include related resources. Available relationships: topTracks (optional)
     * @param includeLinkage Return nested relationship linkage on included topTracks resources
     *   without related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: topTracks (optional)
     * @return [ArtistStreamsStatisticsTopTracksMultiRelationshipDataDocument]
     */
    @GET("artistStreamsStatistics/{id}/relationships/topTracks")
    suspend fun artistStreamsStatisticsIdRelationshipsTopTracksGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistStreamsStatisticsTopTracksMultiRelationshipDataDocument>
}
