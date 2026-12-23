package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.TracksMetadataStatusSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface TracksMetadataStatus {
    /**
     * GET tracksMetadataStatus/{id} Get single tracksMetadataStatu. Retrieves single
     * tracksMetadataStatu by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Tracks metadata status id
     * @return [TracksMetadataStatusSingleResourceDataDocument]
     */
    @GET("tracksMetadataStatus/{id}")
    suspend fun tracksMetadataStatusIdGet(
        @Path("id") id: kotlin.String
    ): Response<TracksMetadataStatusSingleResourceDataDocument>
}
