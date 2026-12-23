package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ArtistRolesSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface ArtistRoles {
    /**
     * GET artistRoles/{id} Get single artistRole. Retrieves single artistRole by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Artist role id
     * @return [ArtistRolesSingleResourceDataDocument]
     */
    @GET("artistRoles/{id}")
    suspend fun artistRolesIdGet(
        @Path("id") id: kotlin.String
    ): Response<ArtistRolesSingleResourceDataDocument>
}
