package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.UserFeedsSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.UserFeedsUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.UserFeedsUpdateSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface UserFeeds {
    /**
     * GET userFeeds/{id} Get single userFeed. Retrieves single userFeed by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Opaque identifier of a user&#39;s feed state. Use &#x60;me&#x60; for the
     *   authenticated user&#39;s resource
     * @return [UserFeedsSingleResourceDataDocument]
     */
    @GET("userFeeds/{id}")
    suspend fun userFeedsIdGet(
        @Path("id") id: kotlin.String
    ): Response<UserFeedsSingleResourceDataDocument>

    /**
     * PATCH userFeeds/{id} Update single userFeed. Advances the supplied seen positions and returns
     * the updated feed state. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Opaque identifier of a user&#39;s feed state. Use &#x60;me&#x60; for the
     *   authenticated user&#39;s resource
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param userFeedsUpdateOperationPayload (optional)
     * @return [UserFeedsUpdateSingleResourceDataDocument]
     */
    @PATCH("userFeeds/{id}")
    suspend fun userFeedsIdPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body userFeedsUpdateOperationPayload: UserFeedsUpdateOperationPayload? = null,
    ): Response<UserFeedsUpdateSingleResourceDataDocument>
}
