package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import com.tidal.sdk.tidalapi.generated.models.UserCollectionPlaylistsItemsAddMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.UserCollectionPlaylistsItemsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.UserCollectionPlaylistsItemsRelationshipAddOperationPayload
import com.tidal.sdk.tidalapi.generated.models.UserCollectionPlaylistsItemsRelationshipRemoveOperationPayload
import com.tidal.sdk.tidalapi.generated.models.UserCollectionPlaylistsOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.UserCollectionPlaylistsSingleResourceDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface UserCollectionPlaylists {
    /**
     * GET userCollectionPlaylists/{id} Get single userCollectionPlaylist. Retrieves single
     * userCollectionPlaylist by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id User collection playlists id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: items, owners (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: items, owners (optional)
     * @param locale BCP 47 locale (e.g., en-US, nb-NO, pt-BR). Defaults to en-US if not provided or
     *   unsupported. (optional, default to "en-US")
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: items.items (optional)
     * @return [UserCollectionPlaylistsSingleResourceDataDocument]
     */
    @GET("userCollectionPlaylists/{id}")
    suspend fun userCollectionPlaylistsIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("locale") locale: kotlin.String? = "en-US",
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<UserCollectionPlaylistsSingleResourceDataDocument>

    /**
     * DELETE userCollectionPlaylists/{id}/relationships/items Delete from items relationship
     * (\&quot;to-many\&quot;). Deletes item(s) from items relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id User collection playlists id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param userCollectionPlaylistsItemsRelationshipRemoveOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @HTTP(
        method = "DELETE",
        path = "userCollectionPlaylists/{id}/relationships/items",
        hasBody = true,
    )
    suspend fun userCollectionPlaylistsIdRelationshipsItemsDelete(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        userCollectionPlaylistsItemsRelationshipRemoveOperationPayload:
            UserCollectionPlaylistsItemsRelationshipRemoveOperationPayload? =
            null,
    ): Response<MutationResponseDocument>

    /** enum for parameter collectionView */
    @Serializable
    enum class CollectionViewUserCollectionPlaylistsIdRelationshipsItemsGet(
        val value: kotlin.String
    ) {
        @SerialName(value = "FLAT") FLAT("FLAT"),
        @SerialName(value = "FOLDERS") FOLDERS("FOLDERS"),
    }

    /** enum for parameter sort */
    @Serializable
    enum class SortUserCollectionPlaylistsIdRelationshipsItemsGet(val value: kotlin.String) {
        @SerialName(value = "addedAt") AddedAtAsc("addedAt"),
        @SerialName(value = "-addedAt") AddedAtDesc("-addedAt"),
        @SerialName(value = "lastModifiedAt") LastModifiedAtAsc("lastModifiedAt"),
        @SerialName(value = "-lastModifiedAt") LastModifiedAtDesc("-lastModifiedAt"),
        @SerialName(value = "name") NameAsc("name"),
        @SerialName(value = "-name") NameDesc("-name"),
    }

    /**
     * GET userCollectionPlaylists/{id}/relationships/items Get items relationship
     * (\&quot;to-many\&quot;). Retrieves items relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden; filter[self][matchesQuery] requires INTERNAL access
     *   tier
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id User collection playlists id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param collectionView (optional)
     * @param filterSelfMatchesQuery Filter playlists by a free-text query. Returns matching
     *   playlists only (no mixes or folders), including playlists inside folders. Cannot be
     *   combined with collectionView&#x3D;FOLDERS. Internal clients only (e.g. &#x60;summer&#x60;)
     *   (optional)
     * @param include Include related resources. Available relationships: items (optional)
     * @param includeLinkage Return nested relationship linkage on included items resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: items.items (optional)
     * @param sort Values prefixed with \&quot;-\&quot; are sorted descending; values without it are
     *   sorted ascending. (optional)
     * @return [UserCollectionPlaylistsItemsMultiRelationshipDataDocument]
     */
    @GET("userCollectionPlaylists/{id}/relationships/items")
    suspend fun userCollectionPlaylistsIdRelationshipsItemsGet(
        @Path("id") id: kotlin.String,
        @Query("collectionView")
        collectionView: CollectionViewUserCollectionPlaylistsIdRelationshipsItemsGet? = null,
        @Query("filter[self][matchesQuery]") filterSelfMatchesQuery: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("sort") sort: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
    ): Response<UserCollectionPlaylistsItemsMultiRelationshipDataDocument>

    /**
     * POST userCollectionPlaylists/{id}/relationships/items Add to items relationship
     * (\&quot;to-many\&quot;). Adds item(s) to items relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 409: `DUPLICATE_ITEMS_IN_COLLECTION`: Collection already contains one or more items
     *   `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     *   `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     *   `QUOTA_EXCEEDED`: Quota exceeded
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id User collection playlists id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param userCollectionPlaylistsItemsRelationshipAddOperationPayload (optional)
     * @return [UserCollectionPlaylistsItemsAddMultiRelationshipDataDocument]
     */
    @POST("userCollectionPlaylists/{id}/relationships/items")
    suspend fun userCollectionPlaylistsIdRelationshipsItemsPost(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        userCollectionPlaylistsItemsRelationshipAddOperationPayload:
            UserCollectionPlaylistsItemsRelationshipAddOperationPayload? =
            null,
    ): Response<UserCollectionPlaylistsItemsAddMultiRelationshipDataDocument>

    /**
     * GET userCollectionPlaylists/{id}/relationships/owners Get owners relationship
     * (\&quot;to-many\&quot;). Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id User collection playlists id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [UserCollectionPlaylistsOwnersMultiRelationshipDataDocument]
     */
    @GET("userCollectionPlaylists/{id}/relationships/owners")
    suspend fun userCollectionPlaylistsIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<UserCollectionPlaylistsOwnersMultiRelationshipDataDocument>
}
