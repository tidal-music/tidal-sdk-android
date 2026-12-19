package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.VideoManifestsSingleResourceDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface VideoManifests {

    /** enum for parameter uriScheme */
    @Serializable
    enum class UriSchemeVideoManifestsIdGet(val value: kotlin.String) {
        @SerialName(value = "HTTPS") HTTPS("HTTPS"),
        @SerialName(value = "DATA") DATA("DATA"),
    }

    /** enum for parameter usage */
    @Serializable
    enum class UsageVideoManifestsIdGet(val value: kotlin.String) {
        @SerialName(value = "PLAYBACK") PLAYBACK("PLAYBACK"),
        @SerialName(value = "DOWNLOAD") DOWNLOAD("DOWNLOAD"),
    }

    /**
     * GET videoManifests/{id} Get single videoManifest. Retrieves single videoManifest by id.
     * Responses:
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
     * @param id Video manifest id
     * @param uriScheme
     * @param usage
     * @return [VideoManifestsSingleResourceDataDocument]
     */
    @GET("videoManifests/{id}")
    suspend fun videoManifestsIdGet(
        @Path("id") id: kotlin.String,
        @Query("uriScheme") uriScheme: UriSchemeVideoManifestsIdGet,
        @Query("usage") usage: UsageVideoManifestsIdGet,
    ): Response<VideoManifestsSingleResourceDataDocument>
}
