package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import com.tidal.sdk.tidalapi.generated.models.UserCollectionAlbumsItemsAddMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.UserCollectionAlbumsItemsMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.UserCollectionAlbumsItemsRelationshipAddOperationPayload
import com.tidal.sdk.tidalapi.generated.models.UserCollectionAlbumsItemsRelationshipRemoveOperationPayload
import com.tidal.sdk.tidalapi.generated.models.UserCollectionAlbumsOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.UserCollectionAlbumsSingleResourceDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface UserCollectionAlbums {
    /**
     * GET userCollectionAlbums/{id} Get single userCollectionAlbum. Retrieves single
     * userCollectionAlbum by id. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id User collection albums id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: items, owners (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: items, owners (optional)
     * @param locale BCP 47 locale (e.g., en-US, nb-NO, pt-BR). Defaults to en-US if not provided or
     *   unsupported. (optional, default to "en-US")
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: items (optional)
     * @return [UserCollectionAlbumsSingleResourceDataDocument]
     */
    @GET("userCollectionAlbums/{id}")
    suspend fun userCollectionAlbumsIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("locale") locale: kotlin.String? = "en-US",
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<UserCollectionAlbumsSingleResourceDataDocument>

    /**
     * DELETE userCollectionAlbums/{id}/relationships/items Delete from items relationship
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
     * @param id User collection albums id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param userCollectionAlbumsItemsRelationshipRemoveOperationPayload (optional)
     * @return [MutationResponseDocument]
     */
    @HTTP(method = "DELETE", path = "userCollectionAlbums/{id}/relationships/items", hasBody = true)
    suspend fun userCollectionAlbumsIdRelationshipsItemsDelete(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        userCollectionAlbumsItemsRelationshipRemoveOperationPayload:
            UserCollectionAlbumsItemsRelationshipRemoveOperationPayload? =
            null,
    ): Response<MutationResponseDocument>

    /** enum for parameter sort */
    @Serializable
    enum class SortUserCollectionAlbumsIdRelationshipsItemsGet(val value: kotlin.String) {
        @SerialName(value = "addedAt") AddedAtAsc("addedAt"),
        @SerialName(value = "-addedAt") AddedAtDesc("-addedAt"),
        @SerialName(value = "artists.name") ArtistsNameAsc("artists.name"),
        @SerialName(value = "-artists.name") ArtistsNameDesc("-artists.name"),
        @SerialName(value = "releaseDate") ReleaseDateAsc("releaseDate"),
        @SerialName(value = "-releaseDate") ReleaseDateDesc("-releaseDate"),
        @SerialName(value = "title") TitleAsc("title"),
        @SerialName(value = "-title") TitleDesc("-title"),
    }

    /**
     * GET userCollectionAlbums/{id}/relationships/items Get items relationship
     * (\&quot;to-many\&quot;). Retrieves items relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden; filter[self][matchesQuery] requires INTERNAL access
     *   tier
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id User collection albums id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param filterSelfMatchesQuery Filter albums by a free-text query matched against the album
     *   title and artist names. Internal clients only (e.g. &#x60;love&#x60;) (optional)
     * @param include Include related resources. Available relationships: items (optional)
     * @param includeLinkage Return nested relationship linkage on included items resources without
     *   related content. (optional)
     * @param locale BCP 47 locale (e.g., en-US, nb-NO, pt-BR). Defaults to en-US if not provided or
     *   unsupported. (optional, default to "en-US")
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: items (optional)
     * @param sort Values prefixed with \&quot;-\&quot; are sorted descending; values without it are
     *   sorted ascending. (optional)
     * @return [UserCollectionAlbumsItemsMultiRelationshipDataDocument]
     */
    @GET("userCollectionAlbums/{id}/relationships/items")
    suspend fun userCollectionAlbumsIdRelationshipsItemsGet(
        @Path("id") id: kotlin.String,
        @Query("filter[self][matchesQuery]") filterSelfMatchesQuery: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("locale") locale: kotlin.String? = "en-US",
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("sort") sort: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
    ): Response<UserCollectionAlbumsItemsMultiRelationshipDataDocument>

    /**
     * POST userCollectionAlbums/{id}/relationships/items Add to items relationship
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
     * @param id User collection albums id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 409 error is returned. (optional)
     * @param userCollectionAlbumsItemsRelationshipAddOperationPayload (optional)
     * @return [UserCollectionAlbumsItemsAddMultiRelationshipDataDocument]
     */
    @POST("userCollectionAlbums/{id}/relationships/items")
    suspend fun userCollectionAlbumsIdRelationshipsItemsPost(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body
        userCollectionAlbumsItemsRelationshipAddOperationPayload:
            UserCollectionAlbumsItemsRelationshipAddOperationPayload? =
            null,
    ): Response<UserCollectionAlbumsItemsAddMultiRelationshipDataDocument>

    /**
     * GET userCollectionAlbums/{id}/relationships/owners Get owners relationship
     * (\&quot;to-many\&quot;). Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id User collection albums id. Use &#x60;me&#x60; for the authenticated user&#39;s
     *   resource
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [UserCollectionAlbumsOwnersMultiRelationshipDataDocument]
     */
    @GET("userCollectionAlbums/{id}/relationships/owners")
    suspend fun userCollectionAlbumsIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<UserCollectionAlbumsOwnersMultiRelationshipDataDocument>
}
