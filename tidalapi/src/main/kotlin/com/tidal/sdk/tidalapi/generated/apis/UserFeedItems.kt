package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.UserFeedItemsActorsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.UserFeedItemsCommentSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.UserFeedItemsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.UserFeedItemsSubjectSingleRelationshipDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface UserFeedItems {

    /** enum for parameter filterSurface */
    @Serializable
    enum class FilterSurfaceUserFeedItemsGet(val value: kotlin.String) {
        @SerialName(value = "INBOX") INBOX("INBOX"),
        @SerialName(value = "FEED") FEED("FEED"),
    }

    /**
     * GET userFeedItems Get multiple userFeedItems. The authenticated user&#39;s activity on the
     * selected feed surface. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterOwnersId User id. Also accepts &#x60;me&#x60;.
     * @param filterSurface Feed surface to read (e.g. &#x60;INBOX&#x60;)
     * @param include Include related resources. Available relationships: actors, comment, subject
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: actors, comment, subject (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: actors.albums (optional)
     * @return [UserFeedItemsMultiResourceDataDocument]
     */
    @GET("userFeedItems")
    suspend fun userFeedItemsGet(
        @Query("filter[owners.id]")
        filterOwnersId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("filter[surface]") filterSurface: FilterSurfaceUserFeedItemsGet,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<UserFeedItemsMultiResourceDataDocument>

    /**
     * GET userFeedItems/{id}/relationships/actors Get actors relationship (\&quot;to-many\&quot;).
     * Artists attributed to the activity: for &#x60;ALBUM_RELEASED&#x60;, the album&#39;s artists,
     * with the ones the listener follows first. Always empty for activities that are counts only or
     * that nobody else acted on. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Opaque identifier of a user feed item.
     * @param include Include related resources. Available relationships: actors (optional)
     * @param includeLinkage Return nested relationship linkage on included actors resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: actors.albums (optional)
     * @return [UserFeedItemsActorsMultiRelationshipDataDocument]
     */
    @GET("userFeedItems/{id}/relationships/actors")
    suspend fun userFeedItemsIdRelationshipsActorsGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<UserFeedItemsActorsMultiRelationshipDataDocument>

    /**
     * GET userFeedItems/{id}/relationships/comment Get comment relationship (\&quot;to-one\&quot;).
     * The newest comment the activity counts. Empty for every activity type except
     * &#x60;TRACK_SOURCE_FILE_COMMENTED&#x60;, and when that comment is unavailable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Opaque identifier of a user feed item.
     * @param include Include related resources. Available relationships: comment (optional)
     * @param includeLinkage Return nested relationship linkage on included comment resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: comment.author.albums (optional)
     * @return [UserFeedItemsCommentSingleRelationshipDataDocument]
     */
    @GET("userFeedItems/{id}/relationships/comment")
    suspend fun userFeedItemsIdRelationshipsCommentGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<UserFeedItemsCommentSingleRelationshipDataDocument>

    /**
     * GET userFeedItems/{id}/relationships/subject Get subject relationship (\&quot;to-one\&quot;).
     * The resource the activity concerns. For &#x60;HISTORY_MIX_READY&#x60;, the viewer&#39;s
     * history mix as a playlist. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Opaque identifier of a user feed item.
     * @param include Include related resources. Available relationships: subject (optional)
     * @param includeLinkage Return nested relationship linkage on included subject resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: subject (optional)
     * @return [UserFeedItemsSubjectSingleRelationshipDataDocument]
     */
    @GET("userFeedItems/{id}/relationships/subject")
    suspend fun userFeedItemsIdRelationshipsSubjectGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<UserFeedItemsSubjectSingleRelationshipDataDocument>
}
