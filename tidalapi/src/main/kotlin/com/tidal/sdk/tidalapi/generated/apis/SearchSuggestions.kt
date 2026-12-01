package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.SearchSuggestionsDirectHitsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.SearchSuggestionsHistoryMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.SearchSuggestionsMultiResourceDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface SearchSuggestions {

    /** enum for parameter explicitFilter */
    @Serializable
    enum class ExplicitFilterSearchSuggestionsGet(val value: kotlin.String) {
        @SerialName(value = "INCLUDE") INCLUDE("INCLUDE"),
        @SerialName(value = "EXCLUDE") EXCLUDE("EXCLUDE"),
    }

    /** enum for parameter includeLinkage */
    @Serializable
    enum class IncludeLinkageSearchSuggestionsGet(val value: kotlin.String) {
        @SerialName(value = "directHits") directHits("directHits"),
        @SerialName(value = "history") history("history"),
    }

    /**
     * GET searchSuggestions Get search suggestions by query. Searches for a query and returns a
     * collection containing exactly one search suggestions resource. Responses:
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
     * @param filterQuery Search query (e.g. &#x60;hello&#x60;)
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param explicitFilter Explicit filter. Valid values: INCLUDE or EXCLUDE (optional, default to
     *   ExplicitFilter.INCLUDE)
     * @param include Include related resources. Available relationships: directHits, history
     *   (optional)
     * @param includeLinkage Comma-separated direct relationships to return as linkage only, without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: directHits (optional)
     * @return [SearchSuggestionsMultiResourceDataDocument]
     */
    @GET("searchSuggestions")
    suspend fun searchSuggestionsGet(
        @Query("filter[query]") filterQuery: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("explicitFilter")
        explicitFilter: ExplicitFilterSearchSuggestionsGet? =
            ExplicitFilterSearchSuggestionsGet.INCLUDE,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<SearchSuggestionsMultiResourceDataDocument>

    /** enum for parameter explicitFilter */
    @Serializable
    enum class ExplicitFilterSearchSuggestionsIdRelationshipsDirectHitsGet(
        val value: kotlin.String
    ) {
        @SerialName(value = "INCLUDE") INCLUDE("INCLUDE"),
        @SerialName(value = "EXCLUDE") EXCLUDE("EXCLUDE"),
    }

    /**
     * GET searchSuggestions/{id}/relationships/directHits Get directHits relationship
     * (\&quot;to-many\&quot;). Retrieves directHits relationship. Responses:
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
     * @param id An opaque search suggestions identifier
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param explicitFilter Explicit filter. Valid values: INCLUDE or EXCLUDE (optional, default to
     *   ExplicitFilter.INCLUDE)
     * @param include Include related resources. Available relationships: directHits (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: directHits (optional)
     * @return [SearchSuggestionsDirectHitsMultiRelationshipDataDocument]
     */
    @GET("searchSuggestions/{id}/relationships/directHits")
    suspend fun searchSuggestionsIdRelationshipsDirectHitsGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("explicitFilter")
        explicitFilter: ExplicitFilterSearchSuggestionsIdRelationshipsDirectHitsGet? =
            ExplicitFilterSearchSuggestionsIdRelationshipsDirectHitsGet.INCLUDE,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<SearchSuggestionsDirectHitsMultiRelationshipDataDocument>

    /** enum for parameter explicitFilter */
    @Serializable
    enum class ExplicitFilterSearchSuggestionsIdRelationshipsHistoryGet(val value: kotlin.String) {
        @SerialName(value = "INCLUDE") INCLUDE("INCLUDE"),
        @SerialName(value = "EXCLUDE") EXCLUDE("EXCLUDE"),
    }

    /**
     * GET searchSuggestions/{id}/relationships/history Get history relationship
     * (\&quot;to-many\&quot;). Retrieves history relationship. Responses:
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
     * @param id An opaque search suggestions identifier
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param explicitFilter Explicit filter. Valid values: INCLUDE or EXCLUDE (optional, default to
     *   ExplicitFilter.INCLUDE)
     * @param include Include related resources. Available relationships: history (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [SearchSuggestionsHistoryMultiRelationshipDataDocument]
     */
    @GET("searchSuggestions/{id}/relationships/history")
    suspend fun searchSuggestionsIdRelationshipsHistoryGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("explicitFilter")
        explicitFilter: ExplicitFilterSearchSuggestionsIdRelationshipsHistoryGet? =
            ExplicitFilterSearchSuggestionsIdRelationshipsHistoryGet.INCLUDE,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<SearchSuggestionsHistoryMultiRelationshipDataDocument>
}
