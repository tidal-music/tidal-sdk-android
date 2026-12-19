package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.TrackFilesSingleResourceDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface TrackFiles {

    /** enum for parameter formats */
    @Serializable
    enum class FormatsTrackFilesIdGet(val value: kotlin.String) {
        @SerialName(value = "HEAACV1") HEAACV1("HEAACV1"),
        @SerialName(value = "AACLC") AACLC("AACLC"),
        @SerialName(value = "FLAC") FLAC("FLAC"),
        @SerialName(value = "FLAC_HIRES") FLAC_HIRES("FLAC_HIRES"),
        @SerialName(value = "EAC3_JOC") EAC3_JOC("EAC3_JOC"),
    }

    /** enum for parameter usage */
    @Serializable
    enum class UsageTrackFilesIdGet(val value: kotlin.String) {
        @SerialName(value = "PLAYBACK") PLAYBACK("PLAYBACK"),
        @SerialName(value = "DOWNLOAD") DOWNLOAD("DOWNLOAD"),
    }

    /**
     * GET trackFiles/{id} Get single trackFile. Retrieves single trackFile by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `CLIENT_NOT_ENTITLED`: Client cannot access this content `CONCURRENT_PLAYBACK`:
     *   Account is playing on another app or device `GEO_RESTRICTED`: Content is unavailable in
     *   your location `PREREQUISITE_MISSING`: Required playback prerequisites are missing
     *   `PURCHASE_REQUIRED`: Content must be purchased before playback `UNAUTHORIZED`: Access
     *   forbidden
     * - 404: `CONTENT_NOT_FOUND`: Content does not exist or is no longer available `NOT_FOUND`:
     *   Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Track file id
     * @param formats
     * @param usage
     * @return [TrackFilesSingleResourceDataDocument]
     */
    @GET("trackFiles/{id}")
    suspend fun trackFilesIdGet(
        @Path("id") id: kotlin.String,
        @Query("formats") formats: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("usage") usage: UsageTrackFilesIdGet,
    ): Response<TrackFilesSingleResourceDataDocument>
}
