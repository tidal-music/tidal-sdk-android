package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.SearchResultsAlbumsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.SearchResultsArtistsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.SearchResultsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.SearchResultsPlaylistsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.SearchResultsTopHitsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.SearchResultsTracksMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.SearchResultsVideosMultiRelationshipDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface SearchResults {

    /** enum for parameter deviceType */
    @Serializable
    enum class DeviceTypeSearchResultsGet(val value: kotlin.String) {
        @SerialName(value = "BROWSER") BROWSER("BROWSER"),
        @SerialName(value = "CAR") CAR("CAR"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "PHONE") PHONE("PHONE"),
        @SerialName(value = "TABLET") TABLET("TABLET"),
        @SerialName(value = "TV") TV("TV"),
    }

    /** enum for parameter explicitFilter */
    @Serializable
    enum class ExplicitFilterSearchResultsGet(val value: kotlin.String) {
        @SerialName(value = "INCLUDE") INCLUDE("INCLUDE"),
        @SerialName(value = "EXCLUDE") EXCLUDE("EXCLUDE"),
    }

    /** enum for parameter includeLinkage */
    @Serializable
    enum class IncludeLinkageSearchResultsGet(val value: kotlin.String) {
        @SerialName(value = "albums") albums("albums"),
        @SerialName(value = "artists") artists("artists"),
        @SerialName(value = "playlists") playlists("playlists"),
        @SerialName(value = "topHits") topHits("topHits"),
        @SerialName(value = "tracks") tracks("tracks"),
        @SerialName(value = "videos") videos("videos"),
    }

    /** enum for parameter systemType */
    @Serializable
    enum class SystemTypeSearchResultsGet(val value: kotlin.String) {
        @SerialName(value = "ANDROID") ANDROID("ANDROID"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "TESLA") TESLA("TESLA"),
        @SerialName(value = "IOS") IOS("IOS"),
        @SerialName(value = "WEB") WEB("WEB"),
    }

    /**
     * GET searchResults Get search results by query. Searches for a query and returns a collection
     * containing exactly one search results resource. Responses:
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
     * @param clientVersion Client version number (optional)
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param deviceType The type of device making the request (optional)
     * @param explicitFilter Explicit filter. Valid values: INCLUDE or EXCLUDE (optional, default to
     *   ExplicitFilter.INCLUDE)
     * @param include Include related resources. Available relationships: albums, artists,
     *   playlists, topHits, tracks, videos (optional)
     * @param includeLinkage Comma-separated direct relationships to return as linkage only, without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: albums (optional)
     * @param systemType The system type of the device making the request (optional)
     * @return [SearchResultsMultiResourceDataDocument]
     */
    @GET("searchResults")
    suspend fun searchResultsGet(
        @Query("filter[query]") filterQuery: kotlin.String,
        @Query("clientVersion") clientVersion: kotlin.String? = null,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("deviceType") deviceType: DeviceTypeSearchResultsGet? = null,
        @Query("explicitFilter")
        explicitFilter: ExplicitFilterSearchResultsGet? = ExplicitFilterSearchResultsGet.INCLUDE,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("systemType") systemType: SystemTypeSearchResultsGet? = null,
    ): Response<SearchResultsMultiResourceDataDocument>

    /** enum for parameter deviceType */
    @Serializable
    enum class DeviceTypeSearchResultsIdRelationshipsAlbumsGet(val value: kotlin.String) {
        @SerialName(value = "BROWSER") BROWSER("BROWSER"),
        @SerialName(value = "CAR") CAR("CAR"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "PHONE") PHONE("PHONE"),
        @SerialName(value = "TABLET") TABLET("TABLET"),
        @SerialName(value = "TV") TV("TV"),
    }

    /** enum for parameter explicitFilter */
    @Serializable
    enum class ExplicitFilterSearchResultsIdRelationshipsAlbumsGet(val value: kotlin.String) {
        @SerialName(value = "INCLUDE") INCLUDE("INCLUDE"),
        @SerialName(value = "EXCLUDE") EXCLUDE("EXCLUDE"),
    }

    /** enum for parameter systemType */
    @Serializable
    enum class SystemTypeSearchResultsIdRelationshipsAlbumsGet(val value: kotlin.String) {
        @SerialName(value = "ANDROID") ANDROID("ANDROID"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "TESLA") TESLA("TESLA"),
        @SerialName(value = "IOS") IOS("IOS"),
        @SerialName(value = "WEB") WEB("WEB"),
    }

    /**
     * GET searchResults/{id}/relationships/albums Get albums relationship (\&quot;to-many\&quot;).
     * Retrieves albums relationship. Responses:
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
     * @param id An opaque search results identifier
     * @param clientVersion Client version number (optional)
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param deviceType The type of device making the request (optional)
     * @param explicitFilter Explicit filter. Valid values: INCLUDE or EXCLUDE (optional, default to
     *   ExplicitFilter.INCLUDE)
     * @param include Include related resources. Available relationships: albums (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: albums (optional)
     * @param systemType The system type of the device making the request (optional)
     * @return [SearchResultsAlbumsMultiRelationshipDataDocument]
     */
    @GET("searchResults/{id}/relationships/albums")
    suspend fun searchResultsIdRelationshipsAlbumsGet(
        @Path("id") id: kotlin.String,
        @Query("clientVersion") clientVersion: kotlin.String? = null,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("deviceType") deviceType: DeviceTypeSearchResultsIdRelationshipsAlbumsGet? = null,
        @Query("explicitFilter")
        explicitFilter: ExplicitFilterSearchResultsIdRelationshipsAlbumsGet? =
            ExplicitFilterSearchResultsIdRelationshipsAlbumsGet.INCLUDE,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("systemType") systemType: SystemTypeSearchResultsIdRelationshipsAlbumsGet? = null,
    ): Response<SearchResultsAlbumsMultiRelationshipDataDocument>

    /** enum for parameter deviceType */
    @Serializable
    enum class DeviceTypeSearchResultsIdRelationshipsArtistsGet(val value: kotlin.String) {
        @SerialName(value = "BROWSER") BROWSER("BROWSER"),
        @SerialName(value = "CAR") CAR("CAR"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "PHONE") PHONE("PHONE"),
        @SerialName(value = "TABLET") TABLET("TABLET"),
        @SerialName(value = "TV") TV("TV"),
    }

    /** enum for parameter explicitFilter */
    @Serializable
    enum class ExplicitFilterSearchResultsIdRelationshipsArtistsGet(val value: kotlin.String) {
        @SerialName(value = "INCLUDE") INCLUDE("INCLUDE"),
        @SerialName(value = "EXCLUDE") EXCLUDE("EXCLUDE"),
    }

    /** enum for parameter systemType */
    @Serializable
    enum class SystemTypeSearchResultsIdRelationshipsArtistsGet(val value: kotlin.String) {
        @SerialName(value = "ANDROID") ANDROID("ANDROID"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "TESLA") TESLA("TESLA"),
        @SerialName(value = "IOS") IOS("IOS"),
        @SerialName(value = "WEB") WEB("WEB"),
    }

    /**
     * GET searchResults/{id}/relationships/artists Get artists relationship
     * (\&quot;to-many\&quot;). Retrieves artists relationship. Responses:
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
     * @param id An opaque search results identifier
     * @param clientVersion Client version number (optional)
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param deviceType The type of device making the request (optional)
     * @param explicitFilter Explicit filter. Valid values: INCLUDE or EXCLUDE (optional, default to
     *   ExplicitFilter.INCLUDE)
     * @param include Include related resources. Available relationships: artists (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: artists.albums (optional)
     * @param systemType The system type of the device making the request (optional)
     * @return [SearchResultsArtistsMultiRelationshipDataDocument]
     */
    @GET("searchResults/{id}/relationships/artists")
    suspend fun searchResultsIdRelationshipsArtistsGet(
        @Path("id") id: kotlin.String,
        @Query("clientVersion") clientVersion: kotlin.String? = null,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("deviceType") deviceType: DeviceTypeSearchResultsIdRelationshipsArtistsGet? = null,
        @Query("explicitFilter")
        explicitFilter: ExplicitFilterSearchResultsIdRelationshipsArtistsGet? =
            ExplicitFilterSearchResultsIdRelationshipsArtistsGet.INCLUDE,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("systemType") systemType: SystemTypeSearchResultsIdRelationshipsArtistsGet? = null,
    ): Response<SearchResultsArtistsMultiRelationshipDataDocument>

    /** enum for parameter deviceType */
    @Serializable
    enum class DeviceTypeSearchResultsIdRelationshipsPlaylistsGet(val value: kotlin.String) {
        @SerialName(value = "BROWSER") BROWSER("BROWSER"),
        @SerialName(value = "CAR") CAR("CAR"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "PHONE") PHONE("PHONE"),
        @SerialName(value = "TABLET") TABLET("TABLET"),
        @SerialName(value = "TV") TV("TV"),
    }

    /** enum for parameter explicitFilter */
    @Serializable
    enum class ExplicitFilterSearchResultsIdRelationshipsPlaylistsGet(val value: kotlin.String) {
        @SerialName(value = "INCLUDE") INCLUDE("INCLUDE"),
        @SerialName(value = "EXCLUDE") EXCLUDE("EXCLUDE"),
    }

    /** enum for parameter systemType */
    @Serializable
    enum class SystemTypeSearchResultsIdRelationshipsPlaylistsGet(val value: kotlin.String) {
        @SerialName(value = "ANDROID") ANDROID("ANDROID"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "TESLA") TESLA("TESLA"),
        @SerialName(value = "IOS") IOS("IOS"),
        @SerialName(value = "WEB") WEB("WEB"),
    }

    /**
     * GET searchResults/{id}/relationships/playlists Get playlists relationship
     * (\&quot;to-many\&quot;). Retrieves playlists relationship. Responses:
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
     * @param id An opaque search results identifier
     * @param clientVersion Client version number (optional)
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param deviceType The type of device making the request (optional)
     * @param explicitFilter Explicit filter. Valid values: INCLUDE or EXCLUDE (optional, default to
     *   ExplicitFilter.INCLUDE)
     * @param include Include related resources. Available relationships: playlists (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: playlists.items (optional)
     * @param systemType The system type of the device making the request (optional)
     * @return [SearchResultsPlaylistsMultiRelationshipDataDocument]
     */
    @GET("searchResults/{id}/relationships/playlists")
    suspend fun searchResultsIdRelationshipsPlaylistsGet(
        @Path("id") id: kotlin.String,
        @Query("clientVersion") clientVersion: kotlin.String? = null,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("deviceType") deviceType: DeviceTypeSearchResultsIdRelationshipsPlaylistsGet? = null,
        @Query("explicitFilter")
        explicitFilter: ExplicitFilterSearchResultsIdRelationshipsPlaylistsGet? =
            ExplicitFilterSearchResultsIdRelationshipsPlaylistsGet.INCLUDE,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("systemType") systemType: SystemTypeSearchResultsIdRelationshipsPlaylistsGet? = null,
    ): Response<SearchResultsPlaylistsMultiRelationshipDataDocument>

    /** enum for parameter deviceType */
    @Serializable
    enum class DeviceTypeSearchResultsIdRelationshipsTopHitsGet(val value: kotlin.String) {
        @SerialName(value = "BROWSER") BROWSER("BROWSER"),
        @SerialName(value = "CAR") CAR("CAR"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "PHONE") PHONE("PHONE"),
        @SerialName(value = "TABLET") TABLET("TABLET"),
        @SerialName(value = "TV") TV("TV"),
    }

    /** enum for parameter explicitFilter */
    @Serializable
    enum class ExplicitFilterSearchResultsIdRelationshipsTopHitsGet(val value: kotlin.String) {
        @SerialName(value = "INCLUDE") INCLUDE("INCLUDE"),
        @SerialName(value = "EXCLUDE") EXCLUDE("EXCLUDE"),
    }

    /** enum for parameter systemType */
    @Serializable
    enum class SystemTypeSearchResultsIdRelationshipsTopHitsGet(val value: kotlin.String) {
        @SerialName(value = "ANDROID") ANDROID("ANDROID"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "TESLA") TESLA("TESLA"),
        @SerialName(value = "IOS") IOS("IOS"),
        @SerialName(value = "WEB") WEB("WEB"),
    }

    /**
     * GET searchResults/{id}/relationships/topHits Get topHits relationship
     * (\&quot;to-many\&quot;). Retrieves topHits relationship. Responses:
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
     * @param id An opaque search results identifier
     * @param clientVersion Client version number (optional)
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param deviceType The type of device making the request (optional)
     * @param explicitFilter Explicit filter. Valid values: INCLUDE or EXCLUDE (optional, default to
     *   ExplicitFilter.INCLUDE)
     * @param include Include related resources. Available relationships: topHits (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: topHits (optional)
     * @param systemType The system type of the device making the request (optional)
     * @return [SearchResultsTopHitsMultiRelationshipDataDocument]
     */
    @GET("searchResults/{id}/relationships/topHits")
    suspend fun searchResultsIdRelationshipsTopHitsGet(
        @Path("id") id: kotlin.String,
        @Query("clientVersion") clientVersion: kotlin.String? = null,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("deviceType") deviceType: DeviceTypeSearchResultsIdRelationshipsTopHitsGet? = null,
        @Query("explicitFilter")
        explicitFilter: ExplicitFilterSearchResultsIdRelationshipsTopHitsGet? =
            ExplicitFilterSearchResultsIdRelationshipsTopHitsGet.INCLUDE,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("systemType") systemType: SystemTypeSearchResultsIdRelationshipsTopHitsGet? = null,
    ): Response<SearchResultsTopHitsMultiRelationshipDataDocument>

    /** enum for parameter deviceType */
    @Serializable
    enum class DeviceTypeSearchResultsIdRelationshipsTracksGet(val value: kotlin.String) {
        @SerialName(value = "BROWSER") BROWSER("BROWSER"),
        @SerialName(value = "CAR") CAR("CAR"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "PHONE") PHONE("PHONE"),
        @SerialName(value = "TABLET") TABLET("TABLET"),
        @SerialName(value = "TV") TV("TV"),
    }

    /** enum for parameter explicitFilter */
    @Serializable
    enum class ExplicitFilterSearchResultsIdRelationshipsTracksGet(val value: kotlin.String) {
        @SerialName(value = "INCLUDE") INCLUDE("INCLUDE"),
        @SerialName(value = "EXCLUDE") EXCLUDE("EXCLUDE"),
    }

    /** enum for parameter systemType */
    @Serializable
    enum class SystemTypeSearchResultsIdRelationshipsTracksGet(val value: kotlin.String) {
        @SerialName(value = "ANDROID") ANDROID("ANDROID"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "TESLA") TESLA("TESLA"),
        @SerialName(value = "IOS") IOS("IOS"),
        @SerialName(value = "WEB") WEB("WEB"),
    }

    /**
     * GET searchResults/{id}/relationships/tracks Get tracks relationship (\&quot;to-many\&quot;).
     * Retrieves tracks relationship. Responses:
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
     * @param id An opaque search results identifier
     * @param clientVersion Client version number (optional)
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param deviceType The type of device making the request (optional)
     * @param explicitFilter Explicit filter. Valid values: INCLUDE or EXCLUDE (optional, default to
     *   ExplicitFilter.INCLUDE)
     * @param include Include related resources. Available relationships: tracks (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: tracks (optional)
     * @param systemType The system type of the device making the request (optional)
     * @return [SearchResultsTracksMultiRelationshipDataDocument]
     */
    @GET("searchResults/{id}/relationships/tracks")
    suspend fun searchResultsIdRelationshipsTracksGet(
        @Path("id") id: kotlin.String,
        @Query("clientVersion") clientVersion: kotlin.String? = null,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("deviceType") deviceType: DeviceTypeSearchResultsIdRelationshipsTracksGet? = null,
        @Query("explicitFilter")
        explicitFilter: ExplicitFilterSearchResultsIdRelationshipsTracksGet? =
            ExplicitFilterSearchResultsIdRelationshipsTracksGet.INCLUDE,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("systemType") systemType: SystemTypeSearchResultsIdRelationshipsTracksGet? = null,
    ): Response<SearchResultsTracksMultiRelationshipDataDocument>

    /** enum for parameter deviceType */
    @Serializable
    enum class DeviceTypeSearchResultsIdRelationshipsVideosGet(val value: kotlin.String) {
        @SerialName(value = "BROWSER") BROWSER("BROWSER"),
        @SerialName(value = "CAR") CAR("CAR"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "PHONE") PHONE("PHONE"),
        @SerialName(value = "TABLET") TABLET("TABLET"),
        @SerialName(value = "TV") TV("TV"),
    }

    /** enum for parameter explicitFilter */
    @Serializable
    enum class ExplicitFilterSearchResultsIdRelationshipsVideosGet(val value: kotlin.String) {
        @SerialName(value = "INCLUDE") INCLUDE("INCLUDE"),
        @SerialName(value = "EXCLUDE") EXCLUDE("EXCLUDE"),
    }

    /** enum for parameter systemType */
    @Serializable
    enum class SystemTypeSearchResultsIdRelationshipsVideosGet(val value: kotlin.String) {
        @SerialName(value = "ANDROID") ANDROID("ANDROID"),
        @SerialName(value = "DESKTOP") DESKTOP("DESKTOP"),
        @SerialName(value = "TESLA") TESLA("TESLA"),
        @SerialName(value = "IOS") IOS("IOS"),
        @SerialName(value = "WEB") WEB("WEB"),
    }

    /**
     * GET searchResults/{id}/relationships/videos Get videos relationship (\&quot;to-many\&quot;).
     * Retrieves videos relationship. Responses:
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
     * @param id An opaque search results identifier
     * @param clientVersion Client version number (optional)
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param deviceType The type of device making the request (optional)
     * @param explicitFilter Explicit filter. Valid values: INCLUDE or EXCLUDE (optional, default to
     *   ExplicitFilter.INCLUDE)
     * @param include Include related resources. Available relationships: videos (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: videos (optional)
     * @param systemType The system type of the device making the request (optional)
     * @return [SearchResultsVideosMultiRelationshipDataDocument]
     */
    @GET("searchResults/{id}/relationships/videos")
    suspend fun searchResultsIdRelationshipsVideosGet(
        @Path("id") id: kotlin.String,
        @Query("clientVersion") clientVersion: kotlin.String? = null,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("deviceType") deviceType: DeviceTypeSearchResultsIdRelationshipsVideosGet? = null,
        @Query("explicitFilter")
        explicitFilter: ExplicitFilterSearchResultsIdRelationshipsVideosGet? =
            ExplicitFilterSearchResultsIdRelationshipsVideosGet.INCLUDE,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("systemType") systemType: SystemTypeSearchResultsIdRelationshipsVideosGet? = null,
    ): Response<SearchResultsVideosMultiRelationshipDataDocument>
}
