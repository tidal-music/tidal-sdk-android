package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.UsersArtistSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.UsersSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface Users {
    /**
     * GET users/{id} Get single user. Retrieves single user by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id User id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: artist (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: artist (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: artist.albums (optional)
     * @return [UsersSingleResourceDataDocument]
     */
    @GET("users/{id}")
    suspend fun usersIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<UsersSingleResourceDataDocument>

    /**
     * GET users/{id}/relationships/artist Get artist relationship (\&quot;to-one\&quot;). Retrieves
     * artist relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id User id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: artist (optional)
     * @param includeLinkage Return nested relationship linkage on included artist resources without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: artist.albums (optional)
     * @return [UsersArtistSingleRelationshipDataDocument]
     */
    @GET("users/{id}/relationships/artist")
    suspend fun usersIdRelationshipsArtistGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<UsersArtistSingleRelationshipDataDocument>
}
