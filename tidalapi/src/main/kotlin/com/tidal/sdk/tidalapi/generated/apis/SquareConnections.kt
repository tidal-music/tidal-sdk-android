package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.SquareConnectionsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.SquareConnectionsCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.SquareConnectionsSelectedSiteRelationshipUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.SquareConnectionsSelectedSiteSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.SquareConnectionsSelectedSiteUpdateSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.SquareConnectionsSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.SquareConnectionsSitesMultiRelationshipDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface SquareConnections {

    /** enum for parameter includeLinkage */
    @Serializable
    enum class IncludeLinkageSquareConnectionsIdGet(val value: kotlin.String) {
        @SerialName(value = "selectedSite") selectedSite("selectedSite"),
        @SerialName(value = "sites") sites("sites"),
    }

    /**
     * GET squareConnections/{id} Get single squareConnection. Retrieves single squareConnection by
     * id. Responses:
     * - 200: Successful response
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
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Square connection id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: selectedSite, sites
     *   (optional)
     * @param includeLinkage Comma-separated direct relationships to return as linkage only, without
     *   related content. (optional)
     * @return [SquareConnectionsSingleResourceDataDocument]
     */
    @GET("squareConnections/{id}")
    suspend fun squareConnectionsIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<SquareConnectionsSingleResourceDataDocument>

    /**
     * GET squareConnections/{id}/relationships/selectedSite Get selectedSite relationship
     * (\&quot;to-one\&quot;). Retrieves selectedSite relationship. Responses:
     * - 200: Successful response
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
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Square connection id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: selectedSite (optional)
     * @return [SquareConnectionsSelectedSiteSingleRelationshipDataDocument]
     */
    @GET("squareConnections/{id}/relationships/selectedSite")
    suspend fun squareConnectionsIdRelationshipsSelectedSiteGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
    ): Response<SquareConnectionsSelectedSiteSingleRelationshipDataDocument>

    /**
     * PATCH squareConnections/{id}/relationships/selectedSite Update selectedSite relationship
     * (\&quot;to-one\&quot;). Replaces the selected Square site. Explicit null data clears the
     * selection without deleting the site. Returns the selected site linkage, or null data when
     * cleared. Responses:
     * - 200: Successful response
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
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `MISSING_SITES_SCOPE`: Square credential lacks required site scopes; run Square onboarding
     *   again
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Square connection id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param squareConnectionsSelectedSiteRelationshipUpdateOperationPayload (optional)
     * @return [SquareConnectionsSelectedSiteUpdateSingleRelationshipDataDocument]
     */
    @PATCH("squareConnections/{id}/relationships/selectedSite")
    suspend fun squareConnectionsIdRelationshipsSelectedSitePatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        squareConnectionsSelectedSiteRelationshipUpdateOperationPayload:
            SquareConnectionsSelectedSiteRelationshipUpdateOperationPayload? =
            null,
    ): Response<SquareConnectionsSelectedSiteUpdateSingleRelationshipDataDocument>

    /**
     * GET squareConnections/{id}/relationships/sites Get sites relationship
     * (\&quot;to-many\&quot;). Retrieves sites relationship. Responses:
     * - 200: Successful response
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
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Square connection id. Use &#x60;me&#x60; for the authenticated user&#39;s resource
     * @param include Include related resources. Available relationships: sites (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [SquareConnectionsSitesMultiRelationshipDataDocument]
     */
    @GET("squareConnections/{id}/relationships/sites")
    suspend fun squareConnectionsIdRelationshipsSitesGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<SquareConnectionsSitesMultiRelationshipDataDocument>

    /**
     * POST squareConnections Create single squareConnection. Creates a new squareConnection.
     * Responses:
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
     * @param squareConnectionsCreateOperationPayload (optional)
     * @return [SquareConnectionsCreateSingleResourceDataDocument]
     */
    @POST("squareConnections")
    suspend fun squareConnectionsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        squareConnectionsCreateOperationPayload: SquareConnectionsCreateOperationPayload? = null,
    ): Response<SquareConnectionsCreateSingleResourceDataDocument>
}
