package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ArtistClaimStatusesMultiResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface ArtistClaimStatuses {
    /**
     * GET artistClaimStatuses Get multiple artistClaimStatuses. Retrieves multiple
     * artistClaimStatuses by available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterId List of artist claim status IDs (e.g. &#x60;QVJUSVNUUzoxNTY2&#x60;)
     * @return [ArtistClaimStatusesMultiResourceDataDocument]
     */
    @GET("artistClaimStatuses")
    suspend fun artistClaimStatusesGet(
        @Query("filter[id]") filterId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>
    ): Response<ArtistClaimStatusesMultiResourceDataDocument>
}
