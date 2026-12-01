package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ArtistsAlbumsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsBannerArtMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsBannerArtRelationshipUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ArtistsBiographySingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsClaimStatusSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ArtistsFollowersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsFollowingMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsFollowingRelationshipAddOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ArtistsFollowingRelationshipRemoveOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ArtistsLogoArtMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsLogoArtRelationshipUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ArtistsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsProfileArtMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsProfileArtRelationshipUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ArtistsRadioMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsRolesMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsSimilarArtistsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsTrackProvidersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsTracksMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ArtistsUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ArtistsVideosMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface Artists {

    /** enum for parameter includeLinkage */
    @Serializable
    enum class IncludeLinkageArtistsGet(val value: kotlin.String) {
        @SerialName(value = "albums") albums("albums"),
        @SerialName(value = "bannerArt") bannerArt("bannerArt"),
        @SerialName(value = "biography") biography("biography"),
        @SerialName(value = "claimStatus") claimStatus("claimStatus"),
        @SerialName(value = "followers") followers("followers"),
        @SerialName(value = "following") following("following"),
        @SerialName(value = "logoArt") logoArt("logoArt"),
        @SerialName(value = "owners") owners("owners"),
        @SerialName(value = "profileArt") profileArt("profileArt"),
        @SerialName(value = "radio") radio("radio"),
        @SerialName(value = "roles") roles("roles"),
        @SerialName(value = "similarArtists") similarArtists("similarArtists"),
        @SerialName(value = "trackProviders") trackProviders("trackProviders"),
        @SerialName(value = "tracks") tracks("tracks"),
        @SerialName(value = "videos") videos("videos"),
    }

    /**
     * GET artists Get multiple artists. Retrieves multiple artists by available filters, or without
     * if applicable. Responses:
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
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param filterHandle Artist handle (e.g. &#x60;jayz&#x60;) (optional)
     * @param filterId List of artist IDs (e.g. &#x60;1566&#x60;) (optional)
     * @param filterOwnersId User id. Also accepts &#x60;me&#x60;. (optional)
     * @param include Include related resources. Available relationships: albums, bannerArt,
     *   biography, claimStatus, followers, following, logoArt, owners, profileArt, radio, roles,
     *   similarArtists, trackProviders, tracks, videos (optional)
     * @param includeLinkage Comma-separated direct relationships to return as linkage only, without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: albums (optional)
     * @return [ArtistsMultiResourceDataDocument]
     */
    @GET("artists")
    suspend fun artistsGet(
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("filter[handle]")
        filterHandle: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("filter[id]")
        filterId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("filter[owners.id]")
        filterOwnersId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistsMultiResourceDataDocument>

    /** enum for parameter includeLinkage */
    @Serializable
    enum class IncludeLinkageArtistsIdGet(val value: kotlin.String) {
        @SerialName(value = "albums") albums("albums"),
        @SerialName(value = "bannerArt") bannerArt("bannerArt"),
        @SerialName(value = "biography") biography("biography"),
        @SerialName(value = "claimStatus") claimStatus("claimStatus"),
        @SerialName(value = "followers") followers("followers"),
        @SerialName(value = "following") following("following"),
        @SerialName(value = "logoArt") logoArt("logoArt"),
        @SerialName(value = "owners") owners("owners"),
        @SerialName(value = "profileArt") profileArt("profileArt"),
        @SerialName(value = "radio") radio("radio"),
        @SerialName(value = "roles") roles("roles"),
        @SerialName(value = "similarArtists") similarArtists("similarArtists"),
        @SerialName(value = "trackProviders") trackProviders("trackProviders"),
        @SerialName(value = "tracks") tracks("tracks"),
        @SerialName(value = "videos") videos("videos"),
    }

    /**
     * GET artists/{id} Get single artist. Retrieves single artist by id. Responses:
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
     * @param id Artist id
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: albums, bannerArt,
     *   biography, claimStatus, followers, following, logoArt, owners, profileArt, radio, roles,
     *   similarArtists, trackProviders, tracks, videos (optional)
     * @param includeLinkage Comma-separated direct relationships to return as linkage only, without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: albums (optional)
     * @return [ArtistsSingleResourceDataDocument]
     */
    @GET("artists/{id}")
    suspend fun artistsIdGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistsSingleResourceDataDocument>

    /**
     * PATCH artists/{id} Update single artist. When both profile colours are available, they must
     * have at least 3:1 contrast. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `PROFILE_COLOR_CONTRAST_TOO_LOW`: Foreground and background colours must have at
     *   least 3:1 contrast `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 409: `CONFLICT`: Resource conflict `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in
     *   progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Artist id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param artistsUpdateOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @PATCH("artists/{id}")
    suspend fun artistsIdPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body artistsUpdateOperationPayload: ArtistsUpdateOperationPayload? = null,
    ): Response<MutationResponseDocument>

    /**
     * GET artists/{id}/relationships/albums Get albums relationship (\&quot;to-many\&quot;).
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
     * @param id Artist id
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: albums (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: albums (optional)
     * @return [ArtistsAlbumsMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/albums")
    suspend fun artistsIdRelationshipsAlbumsGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistsAlbumsMultiRelationshipDataDocument>

    /**
     * GET artists/{id}/relationships/bannerArt Get bannerArt relationship (\&quot;to-many\&quot;).
     * Reads the selected header banner artwork. Responses:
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
     * @param id Artist id
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: bannerArt (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ArtistsBannerArtMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/bannerArt")
    suspend fun artistsIdRelationshipsBannerArtGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ArtistsBannerArtMultiRelationshipDataDocument>

    /**
     * PATCH artists/{id}/relationships/bannerArt Update bannerArt relationship
     * (\&quot;to-many\&quot;). Selects one owned, attachable IMAGE artwork by ID, replacing the
     * selection. Empty data clears the selection; null data and more than one entry are rejected.
     * Previous artwork no longer selected by profileArt, bannerArt or logoArt is soft-deleted
     * unless system-managed. Returns an acknowledgement. Responses:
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
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Artist id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param artistsBannerArtRelationshipUpdateOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @PATCH("artists/{id}/relationships/bannerArt")
    suspend fun artistsIdRelationshipsBannerArtPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        artistsBannerArtRelationshipUpdateOperationPayload:
            ArtistsBannerArtRelationshipUpdateOperationPayload? =
            null,
    ): Response<MutationResponseDocument>

    /**
     * GET artists/{id}/relationships/biography Get biography relationship (\&quot;to-one\&quot;).
     * Retrieves biography relationship. Responses:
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
     * @param id Artist id
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: biography (optional)
     * @return [ArtistsBiographySingleRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/biography")
    suspend fun artistsIdRelationshipsBiographyGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
    ): Response<ArtistsBiographySingleRelationshipDataDocument>

    /**
     * GET artists/{id}/relationships/claimStatus Get claimStatus relationship
     * (\&quot;to-one\&quot;). Retrieves claimStatus relationship. Responses:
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
     * @param id Artist id
     * @param include Include related resources. Available relationships: claimStatus (optional)
     * @return [ArtistsClaimStatusSingleRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/claimStatus")
    suspend fun artistsIdRelationshipsClaimStatusGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
    ): Response<ArtistsClaimStatusSingleRelationshipDataDocument>

    /**
     * GET artists/{id}/relationships/followers Get followers relationship (\&quot;to-many\&quot;).
     * Retrieves followers relationship. Responses:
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
     * @param id Artist id
     * @param include Include related resources. Available relationships: followers (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: followers.albums (optional)
     * @param viewerContext (optional)
     * @return [ArtistsFollowersMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/followers")
    suspend fun artistsIdRelationshipsFollowersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("viewerContext") viewerContext: kotlin.String? = null,
    ): Response<ArtistsFollowersMultiRelationshipDataDocument>

    /**
     * DELETE artists/{id}/relationships/following Delete from following relationship
     * (\&quot;to-many\&quot;). Deletes item(s) from following relationship. Responses:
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
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Artist id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param artistsFollowingRelationshipRemoveOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @HTTP(method = "DELETE", path = "artists/{id}/relationships/following", hasBody = true)
    suspend fun artistsIdRelationshipsFollowingDelete(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        artistsFollowingRelationshipRemoveOperationPayload:
            ArtistsFollowingRelationshipRemoveOperationPayload? =
            null,
    ): Response<MutationResponseDocument>

    /**
     * GET artists/{id}/relationships/following Get following relationship (\&quot;to-many\&quot;).
     * Retrieves following relationship. Responses:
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
     * @param id Artist id
     * @param include Include related resources. Available relationships: following (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: following.albums (optional)
     * @param viewerContext (optional)
     * @return [ArtistsFollowingMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/following")
    suspend fun artistsIdRelationshipsFollowingGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("viewerContext") viewerContext: kotlin.String? = null,
    ): Response<ArtistsFollowingMultiRelationshipDataDocument>

    /**
     * POST artists/{id}/relationships/following Add to following relationship
     * (\&quot;to-many\&quot;). Adds item(s) to following relationship. Responses:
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
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Artist id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param artistsFollowingRelationshipAddOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @POST("artists/{id}/relationships/following")
    suspend fun artistsIdRelationshipsFollowingPost(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        artistsFollowingRelationshipAddOperationPayload:
            ArtistsFollowingRelationshipAddOperationPayload? =
            null,
    ): Response<MutationResponseDocument>

    /**
     * GET artists/{id}/relationships/logoArt Get logoArt relationship (\&quot;to-many\&quot;).
     * Reads the selected logo artwork. Responses:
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
     * @param id Artist id
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: logoArt (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ArtistsLogoArtMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/logoArt")
    suspend fun artistsIdRelationshipsLogoArtGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ArtistsLogoArtMultiRelationshipDataDocument>

    /**
     * PATCH artists/{id}/relationships/logoArt Update logoArt relationship (\&quot;to-many\&quot;).
     * Selects one owned, attachable IMAGE artwork by ID, replacing the selection. Empty data clears
     * the selection; null data and more than one entry are rejected. Previous artwork no longer
     * selected by profileArt, bannerArt or logoArt is soft-deleted unless system-managed. Returns
     * an acknowledgement. Responses:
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
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Artist id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param artistsLogoArtRelationshipUpdateOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @PATCH("artists/{id}/relationships/logoArt")
    suspend fun artistsIdRelationshipsLogoArtPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        artistsLogoArtRelationshipUpdateOperationPayload:
            ArtistsLogoArtRelationshipUpdateOperationPayload? =
            null,
    ): Response<MutationResponseDocument>

    /**
     * GET artists/{id}/relationships/owners Get owners relationship (\&quot;to-many\&quot;).
     * Retrieves owners relationship. Responses:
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
     * @param id Artist id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ArtistsOwnersMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/owners")
    suspend fun artistsIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ArtistsOwnersMultiRelationshipDataDocument>

    /**
     * GET artists/{id}/relationships/profileArt Get profileArt relationship
     * (\&quot;to-many\&quot;). Reads the artist&#39;s avatar artwork. Responses:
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
     * @param id Artist id
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: profileArt (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ArtistsProfileArtMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/profileArt")
    suspend fun artistsIdRelationshipsProfileArtGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ArtistsProfileArtMultiRelationshipDataDocument>

    /**
     * PATCH artists/{id}/relationships/profileArt Update profileArt relationship
     * (\&quot;to-many\&quot;). Replaces the artist&#39;s uploaded avatar selection with one owned,
     * attachable artwork. Empty data clears the uploaded selection; legacy pictures or album
     * fallback artwork may still appear in profileArt. Previous artwork no longer selected by
     * profileArt, bannerArt or logoArt is soft-deleted unless system-managed. Returns an
     * acknowledgement. Responses:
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
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Artist id
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param artistsProfileArtRelationshipUpdateOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @PATCH("artists/{id}/relationships/profileArt")
    suspend fun artistsIdRelationshipsProfileArtPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        artistsProfileArtRelationshipUpdateOperationPayload:
            ArtistsProfileArtRelationshipUpdateOperationPayload? =
            null,
    ): Response<MutationResponseDocument>

    /**
     * GET artists/{id}/relationships/radio Get radio relationship (\&quot;to-many\&quot;).
     * Retrieves radio relationship. Responses:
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
     * @param id Artist id
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: radio (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: radio.items (optional)
     * @return [ArtistsRadioMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/radio")
    suspend fun artistsIdRelationshipsRadioGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistsRadioMultiRelationshipDataDocument>

    /**
     * GET artists/{id}/relationships/roles Get roles relationship (\&quot;to-many\&quot;).
     * Retrieves roles relationship. Responses:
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
     * @param id Artist id
     * @param include Include related resources. Available relationships: roles (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ArtistsRolesMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/roles")
    suspend fun artistsIdRelationshipsRolesGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ArtistsRolesMultiRelationshipDataDocument>

    /**
     * GET artists/{id}/relationships/similarArtists Get similarArtists relationship
     * (\&quot;to-many\&quot;). Retrieves similarArtists relationship. Responses:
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
     * @param id Artist id
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: similarArtists (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: similarArtists.albums (optional)
     * @return [ArtistsSimilarArtistsMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/similarArtists")
    suspend fun artistsIdRelationshipsSimilarArtistsGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistsSimilarArtistsMultiRelationshipDataDocument>

    /**
     * GET artists/{id}/relationships/trackProviders Get trackProviders relationship
     * (\&quot;to-many\&quot;). Retrieves trackProviders relationship. Responses:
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
     * @param id Artist id
     * @param include Include related resources. Available relationships: trackProviders (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ArtistsTrackProvidersMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/trackProviders")
    suspend fun artistsIdRelationshipsTrackProvidersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ArtistsTrackProvidersMultiRelationshipDataDocument>

    /** enum for parameter collapseBy */
    @Serializable
    enum class CollapseByArtistsIdRelationshipsTracksGet(val value: kotlin.String) {
        @SerialName(value = "FINGERPRINT") FINGERPRINT("FINGERPRINT"),
        @SerialName(value = "NONE") NONE("NONE"),
    }

    /**
     * GET artists/{id}/relationships/tracks Get tracks relationship (\&quot;to-many\&quot;).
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
     * @param id Artist id
     * @param collapseBy Collapse by options for getting artist tracks. Available options:
     *   FINGERPRINT, ID. FINGERPRINT option might collapse similar tracks based entry fingerprints
     *   while collapsing by ID always returns all available items.
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: tracks (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: tracks (optional)
     * @return [ArtistsTracksMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/tracks")
    suspend fun artistsIdRelationshipsTracksGet(
        @Path("id") id: kotlin.String,
        @Query("collapseBy") collapseBy: CollapseByArtistsIdRelationshipsTracksGet,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistsTracksMultiRelationshipDataDocument>

    /**
     * GET artists/{id}/relationships/videos Get videos relationship (\&quot;to-many\&quot;).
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
     * @param id Artist id
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: videos (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: videos (optional)
     * @return [ArtistsVideosMultiRelationshipDataDocument]
     */
    @GET("artists/{id}/relationships/videos")
    suspend fun artistsIdRelationshipsVideosGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ArtistsVideosMultiRelationshipDataDocument>

    /**
     * POST artists Create single artist. Creates a new artist. Responses:
     * - 200: Successful dry run
     * - 201: Successful response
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
     * - 409: `CONFLICT`: Resource conflict `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in
     *   progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param artistsCreateOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @POST("artists")
    suspend fun artistsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body artistsCreateOperationPayload: ArtistsCreateOperationPayload? = null,
    ): Response<MutationResponseDocument>
}
