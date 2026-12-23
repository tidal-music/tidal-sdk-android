package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.StudioHomeEventTilesSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface StudioHomeEventTiles {
    /**
     * GET studioHomeEventTiles/{id} Get single studioHomeEventTile. Retrieves single
     * studioHomeEventTile by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Studio Home event tile id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @return [StudioHomeEventTilesSingleResourceDataDocument]
     */
    @GET("studioHomeEventTiles/{id}")
    suspend fun studioHomeEventTilesIdGet(
        @Path("id") id: kotlin.String
    ): Response<StudioHomeEventTilesSingleResourceDataDocument>
}
