package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.PriceConfigurationsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.PriceConfigurationsCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.PriceConfigurationsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.PriceConfigurationsSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface PriceConfigurations {
    /**
     * GET priceConfigurations Get multiple priceConfigurations. Retrieves multiple
     * priceConfigurations by available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterId List of price configurations IDs (e.g.
     *   &#x60;3suohewWQFbLbNrEzU3xzB2Ead&#x60;)
     * @param countryCode Market of requested subscription prices; required for subscription reads.
     *   (optional)
     * @return [PriceConfigurationsMultiResourceDataDocument]
     */
    @GET("priceConfigurations")
    suspend fun priceConfigurationsGet(
        @Query("filter[id]") filterId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("countryCode") countryCode: kotlin.String? = null,
    ): Response<PriceConfigurationsMultiResourceDataDocument>

    /**
     * GET priceConfigurations/{id} Get single priceConfiguration. Retrieves single
     * priceConfiguration by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Price configuration identifier
     * @param countryCode Market of requested subscription prices; required for subscription reads.
     *   (optional)
     * @return [PriceConfigurationsSingleResourceDataDocument]
     */
    @GET("priceConfigurations/{id}")
    suspend fun priceConfigurationsIdGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
    ): Response<PriceConfigurationsSingleResourceDataDocument>

    /**
     * POST priceConfigurations Create single priceConfiguration. Creates a new priceConfiguration.
     * Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     *   `PAID_USAGE_NOT_ALLOWED_FOR_AI`: Paid usage is not allowed for AI content `QUOTA_EXCEEDED`:
     *   Quota exceeded
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param priceConfigurationsCreateOperationPayload (optional)
     * @return [PriceConfigurationsCreateSingleResourceDataDocument]
     */
    @POST("priceConfigurations")
    suspend fun priceConfigurationsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        priceConfigurationsCreateOperationPayload: PriceConfigurationsCreateOperationPayload? = null,
    ): Response<PriceConfigurationsCreateSingleResourceDataDocument>
}
