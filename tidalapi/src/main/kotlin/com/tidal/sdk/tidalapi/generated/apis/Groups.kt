package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.GroupsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.GroupsSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface Groups {
    /**
     * GET groups Get multiple groups. Retrieves multiple groups by available filters, or without if
     * applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterId Group ID. The built-in Everyone group has the case-sensitive ID
     *   &#x60;everyone&#x60;.
     * @return [GroupsMultiResourceDataDocument]
     */
    @GET("groups")
    suspend fun groupsGet(
        @Query("filter[id]") filterId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>
    ): Response<GroupsMultiResourceDataDocument>

    /**
     * GET groups/{id} Get single group. Retrieves single group by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Group ID. The built-in Everyone group has the case-sensitive ID
     *   &#x60;everyone&#x60;.
     * @return [GroupsSingleResourceDataDocument]
     */
    @GET("groups/{id}")
    suspend fun groupsIdGet(
        @Path("id") id: kotlin.String
    ): Response<GroupsSingleResourceDataDocument>
}
