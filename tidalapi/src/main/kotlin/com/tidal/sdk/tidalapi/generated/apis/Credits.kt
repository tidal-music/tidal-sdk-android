package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.CreditsArtistSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.CreditsCategorySingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.CreditsSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface Credits {
    /**
     * GET credits/{id} Get single credit. Retrieves single credit by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Credit id
     * @param include Include related resources. Available relationships: artist, category
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: artist, category (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: artist.albums (optional)
     * @return [CreditsSingleResourceDataDocument]
     */
    @GET("credits/{id}")
    suspend fun creditsIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<CreditsSingleResourceDataDocument>

    /**
     * GET credits/{id}/relationships/artist Get artist relationship (\&quot;to-one\&quot;).
     * Retrieves artist relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Credit id
     * @param include Include related resources. Available relationships: artist (optional)
     * @param includeLinkage Return nested relationship linkage on included artist resources without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: artist.albums (optional)
     * @return [CreditsArtistSingleRelationshipDataDocument]
     */
    @GET("credits/{id}/relationships/artist")
    suspend fun creditsIdRelationshipsArtistGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<CreditsArtistSingleRelationshipDataDocument>

    /**
     * GET credits/{id}/relationships/category Get category relationship (\&quot;to-one\&quot;).
     * Retrieves category relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Credit id
     * @param include Include related resources. Available relationships: category (optional)
     * @return [CreditsCategorySingleRelationshipDataDocument]
     */
    @GET("credits/{id}/relationships/category")
    suspend fun creditsIdRelationshipsCategoryGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
    ): Response<CreditsCategorySingleRelationshipDataDocument>
}
