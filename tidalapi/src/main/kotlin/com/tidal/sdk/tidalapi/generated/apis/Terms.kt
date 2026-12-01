package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.TermsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.TermsSingleResourceDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface Terms {

    /** enum for parameter filterTermsType */
    @Serializable
    enum class FilterTermsTypeTermsGet(val value: kotlin.String) {
        @SerialName(value = "DEVELOPER") DEVELOPER("DEVELOPER"),
        @SerialName(value = "UPLOAD_MARKETPLACE") UPLOAD_MARKETPLACE("UPLOAD_MARKETPLACE"),
        @SerialName(value = "MERCH_GUIDELINES") MERCH_GUIDELINES("MERCH_GUIDELINES"),
        @SerialName(value = "TIDAL_CONNECT_DEVELOPER")
        TIDAL_CONNECT_DEVELOPER("TIDAL_CONNECT_DEVELOPER"),
    }

    /**
     * GET terms Get multiple terms. Retrieves multiple terms by available filters, or without if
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
     * @param filterTermsType One of: DEVELOPER, UPLOAD_MARKETPLACE, MERCH_GUIDELINES,
     *   TIDAL_CONNECT_DEVELOPER (e.g. &#x60;DEVELOPER&#x60;)
     * @param filterCountryCode Selects the country-specific terms variant when it has an effective
     *   version; otherwise falls back to the worldwide (WW) variant. Combine with
     *   &#x60;filter[isLatestVersion]&#x3D;true&#x60; to return the currently acceptable terms.
     *   (e.g. &#x60;US&#x60;) (optional)
     * @param filterIsLatestVersion Filter by isLatestVersion (optional)
     * @return [TermsMultiResourceDataDocument]
     */
    @GET("terms")
    suspend fun termsGet(
        @Query("filter[termsType]")
        filterTermsType: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("filter[countryCode]")
        filterCountryCode: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("filter[isLatestVersion]")
        filterIsLatestVersion: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
    ): Response<TermsMultiResourceDataDocument>

    /**
     * GET terms/{id} Get single term. Retrieves single term by id. Responses:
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
     * @param id Terms id
     * @return [TermsSingleResourceDataDocument]
     */
    @GET("terms/{id}")
    suspend fun termsIdGet(@Path("id") id: kotlin.String): Response<TermsSingleResourceDataDocument>
}
