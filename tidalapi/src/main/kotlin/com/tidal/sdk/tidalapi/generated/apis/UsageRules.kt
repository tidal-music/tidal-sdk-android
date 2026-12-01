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
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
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
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `PAID_USAGE_NOT_ALLOWED_FOR_AI`: Paid usage is not allowed for AI content
     *   `QUOTA_EXCEEDED`: Quota exceeded `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is
     *   absent `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`:
     *   Value too high `VALUE_TOO_LOW`: Value too low
     * - 403: `GENERIC_REQUEST_ERROR`: Request not allowed `PAID_USAGE_NOT_ALLOWED_FOR_AI`: Paid
     *   usage is not allowed for AI content `QUOTA_EXCEEDED`: Quota exceeded `UNAUTHORIZED`: Access
     *   forbidden; An active seller connection is required for paid usage rules
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param usageRulesCreateOperationPayload (optional)
     * @return [UsageRulesCreateSingleResourceDataDocument]
     */
    @POST("usageRules")
    suspend fun usageRulesPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body usageRulesCreateOperationPayload: UsageRulesCreateOperationPayload? = null,
    ): Response<UsageRulesCreateSingleResourceDataDocument>
}
