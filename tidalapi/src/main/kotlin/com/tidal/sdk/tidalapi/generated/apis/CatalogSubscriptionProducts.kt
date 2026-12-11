package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.CatalogSubscriptionProductsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.CatalogSubscriptionProductsPriceConfigurationsMultiRelationshipDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface CatalogSubscriptionProducts {

    /** enum for parameter includeLinkage */
    @Serializable
    enum class IncludeLinkageCatalogSubscriptionProductsGet(val value: kotlin.String) {
        @SerialName(value = "priceConfigurations") priceConfigurations("priceConfigurations")
    }

    /**
     * GET catalogSubscriptionProducts Get multiple catalogSubscriptionProducts. Retrieves multiple
     * catalogSubscriptionProducts by available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_COUNTRY_CODE`: Country code is not supported `INVALID_CURSOR`: Invalid cursor
     *   `INVALID_ENUM_VALUE`: Invalid enum value `INVALID_OBJECT_SIZE`: Invalid object size
     *   `INVALID_REQUEST_BODY`: Invalid request body `INVALID_RESOURCE_ID`: Invalid resource ID
     *   `INVALID_STRING_LENGTH`: Invalid string length `INVALID_VALUE_TYPE`: Invalid value type
     *   `MISSING_REQUIRED_PARAMETER`: Missing required parameter `VALUE_EMPTY`: Value is empty
     *   `VALUE_IS_ABSENT`: Value is absent `VALUE_REGEX_MISMATCH`: Value does not match the
     *   required format `VALUE_TOO_HIGH`: Value too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param countryCode Market whose catalog subscriptions are requested.
     * @param include Include related resources. Available relationships: priceConfigurations
     *   (optional)
     * @param includeLinkage Comma-separated direct relationships to return as linkage only, without
     *   related content. (optional)
     * @return [CatalogSubscriptionProductsMultiResourceDataDocument]
     */
    @GET("catalogSubscriptionProducts")
    suspend fun catalogSubscriptionProductsGet(
        @Query("countryCode") countryCode: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<CatalogSubscriptionProductsMultiResourceDataDocument>

    /**
     * GET catalogSubscriptionProducts/{id}/relationships/priceConfigurations Get
     * priceConfigurations relationship (\&quot;to-many\&quot;). Retrieves priceConfigurations
     * relationship. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_COUNTRY_CODE`: Country code is not supported `INVALID_CURSOR`: Invalid cursor
     *   `INVALID_ENUM_VALUE`: Invalid enum value `INVALID_OBJECT_SIZE`: Invalid object size
     *   `INVALID_REQUEST_BODY`: Invalid request body `INVALID_RESOURCE_ID`: Invalid resource ID
     *   `INVALID_STRING_LENGTH`: Invalid string length `INVALID_VALUE_TYPE`: Invalid value type
     *   `MISSING_REQUIRED_PARAMETER`: Missing required parameter `VALUE_EMPTY`: Value is empty
     *   `VALUE_IS_ABSENT`: Value is absent `VALUE_REGEX_MISMATCH`: Value does not match the
     *   required format `VALUE_TOO_HIGH`: Value too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Catalog subscription product identifier
     * @param countryCode Market whose catalog subscriptions are requested.
     * @param include Include related resources. Available relationships: priceConfigurations
     *   (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [CatalogSubscriptionProductsPriceConfigurationsMultiRelationshipDataDocument]
     */
    @GET("catalogSubscriptionProducts/{id}/relationships/priceConfigurations")
    suspend fun catalogSubscriptionProductsIdRelationshipsPriceConfigurationsGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<CatalogSubscriptionProductsPriceConfigurationsMultiRelationshipDataDocument>
}
