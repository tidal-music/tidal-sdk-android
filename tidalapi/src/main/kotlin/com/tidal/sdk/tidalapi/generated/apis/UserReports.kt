package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.UserReportsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.UserReportsCreateSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface UserReports {
    /**
     * POST userReports Create single userReport. Creates a new userReport. Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     *   `QUOTA_EXCEEDED`: Quota exceeded
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param userReportsCreateOperationPayload (optional)
     * @return [UserReportsCreateSingleResourceDataDocument]
     */
    @POST("userReports")
    suspend fun userReportsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body userReportsCreateOperationPayload: UserReportsCreateOperationPayload? = null,
    ): Response<UserReportsCreateSingleResourceDataDocument>
}
