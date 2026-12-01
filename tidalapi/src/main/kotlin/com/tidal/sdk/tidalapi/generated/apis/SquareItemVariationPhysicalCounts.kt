package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.SquareItemVariationPhysicalCountsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.SquareItemVariationPhysicalCountsCreateSingleResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface SquareItemVariationPhysicalCounts {
    /**
     * POST squareItemVariationPhysicalCounts Create single squareItemVariationPhysicalCount.
     * Records a whole-unit physical stock count at occurredAt. Requires stock tracking at the
     * selected site&#39;s shipping location (merchant-main fallback). While its replay receipt
     * remains available, exact retries retain the original location and event time. Catalog
     * revisions do not guard inventory counts. Responses:
     * - 201: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `REQUIRED_TERMS_NOT_ACCEPTED`: Latest terms and conditions must be accepted
     *   `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 409: `CONFLICT`: Square inventory cannot accept this physical count in its current state
     *   `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `MISSING_ITEMS_SCOPE`: Square credential lacks the catalog and inventory scopes; reconnect
     *   Square
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned.
     * @param squareItemVariationPhysicalCountsCreateOperationPayload (optional)
     * @return [SquareItemVariationPhysicalCountsCreateSingleResourceDataDocument]
     */
    @POST("squareItemVariationPhysicalCounts")
    suspend fun squareItemVariationPhysicalCountsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String,
        @Body
        squareItemVariationPhysicalCountsCreateOperationPayload:
            SquareItemVariationPhysicalCountsCreateOperationPayload? =
            null,
    ): Response<SquareItemVariationPhysicalCountsCreateSingleResourceDataDocument>
}
