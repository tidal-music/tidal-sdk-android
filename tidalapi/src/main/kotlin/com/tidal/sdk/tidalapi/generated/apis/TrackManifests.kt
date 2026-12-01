package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.TrackManifestsSingleResourceDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface TrackManifests {

    /** enum for parameter formats */
    @Serializable
    enum class FormatsTrackManifestsIdGet(val value: kotlin.String) {
        @SerialName(value = "HEAACV1") HEAACV1("HEAACV1"),
        @SerialName(value = "AACLC") AACLC("AACLC"),
        @SerialName(value = "FLAC") FLAC("FLAC"),
        @SerialName(value = "FLAC_HIRES") FLAC_HIRES("FLAC_HIRES"),
        @SerialName(value = "EAC3_JOC") EAC3_JOC("EAC3_JOC"),
    }

    /** enum for parameter manifestType */
    @Serializable
    enum class ManifestTypeTrackManifestsIdGet(val value: kotlin.String) {
        @SerialName(value = "HLS") HLS("HLS"),
        @SerialName(value = "MPEG_DASH") MPEG_DASH("MPEG_DASH"),
    }

    /** enum for parameter uriScheme */
    @Serializable
    enum class UriSchemeTrackManifestsIdGet(val value: kotlin.String) {
        @SerialName(value = "HTTPS") HTTPS("HTTPS"),
        @SerialName(value = "DATA") DATA("DATA"),
    }

    /** enum for parameter usage */
    @Serializable
    enum class UsageTrackManifestsIdGet(val value: kotlin.String) {
        @SerialName(value = "PLAYBACK") PLAYBACK("PLAYBACK"),
        @SerialName(value = "DOWNLOAD") DOWNLOAD("DOWNLOAD"),
    }

    /**
     * GET trackManifests/{id} Get single trackManifest. Retrieves single trackManifest by id.
     * Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `CLIENT_NOT_ENTITLED`: Client cannot access this content `CONCURRENT_PLAYBACK`:
     *   Account is playing on another app or device `GEO_RESTRICTED`: Content is unavailable in
     *   your location `PREREQUISITE_MISSING`: Required playback prerequisites are missing
     *   `PURCHASE_REQUIRED`: Content must be purchased before playback `UNAUTHORIZED`: Access
     *   forbidden
     * - 404: `CONTENT_NOT_FOUND`: Content does not exist or is no longer available `NOT_FOUND`:
     *   Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Track manifest id
     * @param adaptive
     * @param formats
     * @param manifestType
     * @param uriScheme
     * @param usage
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [TrackManifestsSingleResourceDataDocument]
     */
    @GET("trackManifests/{id}")
    suspend fun trackManifestsIdGet(
        @Path("id") id: kotlin.String,
        @Query("adaptive") adaptive: kotlin.Boolean,
        @Query("formats") formats: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("manifestType") manifestType: ManifestTypeTrackManifestsIdGet,
        @Query("uriScheme") uriScheme: UriSchemeTrackManifestsIdGet,
        @Query("usage") usage: UsageTrackManifestsIdGet,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<TrackManifestsSingleResourceDataDocument>
}
