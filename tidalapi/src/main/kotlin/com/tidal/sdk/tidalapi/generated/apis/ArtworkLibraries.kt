package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ArtworkLibrariesArtworksMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtworkLibrariesMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtworkLibrariesRandomArtworkSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtworkLibrariesSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface ArtworkLibraries {
    /**
     * GET artworkLibraries Get multiple artworkLibraries. Retrieves multiple artworkLibraries by
     * available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterName Library names (e.g. &#x60;album-defaults&#x60;)
     * @param include Include related resources. Available relationships: artworks, randomArtwork
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: artworks, randomArtwork (optional)
     * @return [ArtworkLibrariesMultiResourceDataDocument]
     */
    @GET("artworkLibraries")
    suspend fun artworkLibrariesGet(
        @Query("filter[name]")
        filterName: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<ArtworkLibrariesMultiResourceDataDocument>

    /**
     * GET artworkLibraries/{id} Get single artworkLibrarie. Retrieves single artworkLibrarie by id.
     * Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Artwork library ID
     * @param include Include related resources. Available relationships: artworks, randomArtwork
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: artworks, randomArtwork (optional)
     * @return [ArtworkLibrariesSingleResourceDataDocument]
     */
    @GET("artworkLibraries/{id}")
    suspend fun artworkLibrariesIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<ArtworkLibrariesSingleResourceDataDocument>

    /**
     * GET artworkLibraries/{id}/relationships/artworks Get artworks relationship
     * (\&quot;to-many\&quot;). Artworks in the library that have finished processing and are not
     * flagged or taken down, newest first Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Artwork library ID
     * @param include Include related resources. Available relationships: artworks (optional)
     * @param includeLinkage Return nested relationship linkage on included artworks resources
     *   without related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ArtworkLibrariesArtworksMultiRelationshipDataDocument]
     */
    @GET("artworkLibraries/{id}/relationships/artworks")
    suspend fun artworkLibrariesIdRelationshipsArtworksGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ArtworkLibrariesArtworksMultiRelationshipDataDocument>

    /**
     * GET artworkLibraries/{id}/relationships/randomArtwork Get randomArtwork relationship
     * (\&quot;to-one\&quot;). A random artwork from the library, used by clients to supply a
     * default artwork, for example for albums without cover art. Picked per request from the
     * artworks that have finished processing and are not flagged or taken down, and not stored;
     * empty when there are none Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Artwork library ID
     * @param include Include related resources. Available relationships: randomArtwork (optional)
     * @param includeLinkage Return nested relationship linkage on included randomArtwork resources
     *   without related content. (optional)
     * @return [ArtworkLibrariesRandomArtworkSingleRelationshipDataDocument]
     */
    @GET("artworkLibraries/{id}/relationships/randomArtwork")
    suspend fun artworkLibrariesIdRelationshipsRandomArtworkGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<ArtworkLibrariesRandomArtworkSingleRelationshipDataDocument>
}
