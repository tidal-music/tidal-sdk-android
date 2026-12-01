package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.SavedSharesCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.SavedSharesCreateSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface SavedShares {
    /**
     * POST savedShares Create single savedShare. Redeem an active share for its offered role. Every
     * save, repeated ones included, needs a password-protected share&#39;s password and counts as a
     * use of a limited share; password attempts are rate limited. The share&#39;s creator cannot
     * save it. Deprecated: use &#x60;POST /resourceGrants&#x60; with an &#x60;invitation&#x60;
     * relationship instead. Responses:
     * - 201: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `SHARE_PASSWORD_INVALID`: The invitation password is incorrect
     *   `SHARE_PASSWORD_REQUIRED`: The invitation is password protected; send its password
     *   `UNAUTHORIZED`: Access forbidden; This invitation can no longer be accepted
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `SHARE_PASSWORD_ATTEMPTS_EXCEEDED`: Too many invitation password attempts; try again
     *   later `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `ACCESS_OPERATION_RETRY`: The operation could not finish; retry the request
     *   `INTERNAL_SERVER_ERROR`: Service temporarily unavailable `SERVICE_UNAVAILABLE`: Service
     *   temporarily unavailable
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param savedSharesCreateOperationPayload (optional)
     * @return [SavedSharesCreateSingleResourceDataDocument]
     */
    @Deprecated("This api was deprecated")
    @POST("savedShares")
    suspend fun savedSharesPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body savedSharesCreateOperationPayload: SavedSharesCreateOperationPayload? = null,
    ): Response<SavedSharesCreateSingleResourceDataDocument>
}
