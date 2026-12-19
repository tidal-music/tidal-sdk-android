package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.UsageRulesCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.UsageRulesCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.UsageRulesSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface UsageRules {
    /**
     * GET usageRules/{id} Get single usageRule. Retrieves single usageRule by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Usage rules id
     * @return [UsageRulesSingleResourceDataDocument]
     */
    @GET("usageRules/{id}")
    suspend fun usageRulesIdGet(
        @Path("id") id: kotlin.String
    ): Response<UsageRulesSingleResourceDataDocument>

    /**
     * POST usageRules Create single usageRule. Creates a new usageRule. Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden; An active seller connection is required for paid
     *   usage rules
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
     * @param usageRulesCreateOperationPayload (optional)
     * @return [UsageRulesCreateSingleResourceDataDocument]
     */
    @POST("usageRules")
    suspend fun usageRulesPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body usageRulesCreateOperationPayload: UsageRulesCreateOperationPayload? = null,
    ): Response<UsageRulesCreateSingleResourceDataDocument>
}
