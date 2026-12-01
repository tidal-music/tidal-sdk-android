package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.StudioHomeMerchTilesItemsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.StudioHomeMerchTilesSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.StudioHomeMerchTilesSquareConnectionSingleRelationshipDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface StudioHomeMerchTiles {

    /** enum for parameter includeLinkage */
    @Serializable
    enum class IncludeLinkageStudioHomeMerchTilesIdGet(val value: kotlin.String) {
        @SerialName(value = "items") items("items"),
        @SerialName(value = "squareConnection") squareConnection("squareConnection"),
    }

    /**
     * GET studioHomeMerchTiles/{id} Get single studioHomeMerchTile. Retrieves single
     * studioHomeMerchTile by id. Responses:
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
     * @param id Studio Home merch tile id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: items, squareConnection
     *   (optional)
     * @param includeLinkage Comma-separated direct relationships to return as linkage only, without
     *   related content. (optional)
     * @return [StudioHomeMerchTilesSingleResourceDataDocument]
     */
    @GET("studioHomeMerchTiles/{id}")
    suspend fun studioHomeMerchTilesIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<StudioHomeMerchTilesSingleResourceDataDocument>

    /**
     * GET studioHomeMerchTiles/{id}/relationships/items Get items relationship
     * (\&quot;to-many\&quot;). The seller&#39;s catalog items, in title order; empty until the
     * latest merch guidelines are accepted. A page can be short or empty and still have a next
     * cursor. Responses:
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
     * @param id Studio Home merch tile id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: items (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [StudioHomeMerchTilesItemsMultiRelationshipDataDocument]
     */
    @GET("studioHomeMerchTiles/{id}/relationships/items")
    suspend fun studioHomeMerchTilesIdRelationshipsItemsGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<StudioHomeMerchTilesItemsMultiRelationshipDataDocument>

    /**
     * GET studioHomeMerchTiles/{id}/relationships/squareConnection Get squareConnection
     * relationship (\&quot;to-one\&quot;). The seller&#39;s Square connection; empty when they have
     * none. Responses:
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
     * @param id Studio Home merch tile id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: squareConnection
     *   (optional)
     * @return [StudioHomeMerchTilesSquareConnectionSingleRelationshipDataDocument]
     */
    @GET("studioHomeMerchTiles/{id}/relationships/squareConnection")
    suspend fun studioHomeMerchTilesIdRelationshipsSquareConnectionGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
    ): Response<StudioHomeMerchTilesSquareConnectionSingleRelationshipDataDocument>
}
