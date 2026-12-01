package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ScopesMultiResourceDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface Scopes {

    /** enum for parameter filterRequiredAccessTier */
    @Serializable
    enum class FilterRequiredAccessTierScopesGet(val value: kotlin.String) {
        @SerialName(value = "THIRD_PARTY") THIRD_PARTY("THIRD_PARTY"),
        @SerialName(value = "THIRD_PARTY_PROD") THIRD_PARTY_PROD("THIRD_PARTY_PROD"),
        @SerialName(value = "PARTNER") PARTNER("PARTNER"),
        @SerialName(value = "PARTNER_TIDAL_CONNECT") PARTNER_TIDAL_CONNECT("PARTNER_TIDAL_CONNECT"),
        @SerialName(value = "INTERNAL") INTERNAL("INTERNAL"),
    }

    /** enum for parameter filterRequiredAccessTierSatisfiedBy */
    @Serializable
    enum class FilterRequiredAccessTierSatisfiedByScopesGet(val value: kotlin.String) {
        @SerialName(value = "THIRD_PARTY") THIRD_PARTY("THIRD_PARTY"),
        @SerialName(value = "THIRD_PARTY_PROD") THIRD_PARTY_PROD("THIRD_PARTY_PROD"),
        @SerialName(value = "PARTNER") PARTNER("PARTNER"),
        @SerialName(value = "PARTNER_TIDAL_CONNECT") PARTNER_TIDAL_CONNECT("PARTNER_TIDAL_CONNECT"),
        @SerialName(value = "INTERNAL") INTERNAL("INTERNAL"),
    }

    /**
     * GET scopes Get multiple scopes. Retrieves multiple scopes by available filters, or without if
     * applicable. Responses:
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
     * @param filterRequiredAccessTier Filters scopes by their required client access tier. (e.g.
     *   &#x60;THIRD_PARTY&#x60;) (optional)
     * @param filterRequiredAccessTierSatisfiedBy Selects scopes whose required access tier is
     *   satisfied by the client tier. (e.g. &#x60;PARTNER&#x60;) (optional)
     * @return [ScopesMultiResourceDataDocument]
     */
    @GET("scopes")
    suspend fun scopesGet(
        @Query("filter[requiredAccessTier]")
        filterRequiredAccessTier: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? =
            null,
        @Query("filter[requiredAccessTier][satisfiedBy]")
        filterRequiredAccessTierSatisfiedBy: FilterRequiredAccessTierSatisfiedByScopesGet? = null,
    ): Response<ScopesMultiResourceDataDocument>
}
