package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ProvidersSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface Providers {
    /**
     * GET providers/{id} Get single provider. Retrieves single provider by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Provider ID
     * @return [ProvidersSingleResourceDataDocument]
     */
    @GET("providers/{id}")
    suspend fun providersIdGet(
        @Path("id") id: kotlin.String
    ): Response<ProvidersSingleResourceDataDocument>
}
