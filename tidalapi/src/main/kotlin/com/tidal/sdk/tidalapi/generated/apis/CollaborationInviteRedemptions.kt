package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.CollaborationInviteRedemptionsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.CollaborationInviteRedemptionsCreateSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface CollaborationInviteRedemptions {
    /**
     * POST collaborationInviteRedemptions Create single collaborationInviteRedemption. Creates a
     * new collaborationInviteRedemption. Responses:
     * - 201: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     *   `TOO_MANY_COLLABORATORS`: Playlist cannot have more than 50 collaborators
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param collaborationInviteRedemptionsCreateOperationPayload (optional)
     * @return [CollaborationInviteRedemptionsCreateSingleResourceDataDocument]
     */
    @Deprecated("This api was deprecated")
    @POST("collaborationInviteRedemptions")
    suspend fun collaborationInviteRedemptionsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        collaborationInviteRedemptionsCreateOperationPayload:
            CollaborationInviteRedemptionsCreateOperationPayload? =
            null,
    ): Response<CollaborationInviteRedemptionsCreateSingleResourceDataDocument>
}
