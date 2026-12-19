package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.ProviderOwnersMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ProviderOwnersOwnersMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ProviderOwnersProviderSingleRelationshipDataDocument
import retrofit2.Response
import retrofit2.http.*

interface ProviderOwners {
    /**
     * GET providerOwners Get multiple providerOwners. Retrieves multiple providerOwners by
     * available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterOwnersId User id. Also accepts &#x60;me&#x60;.
     * @param include Include related resources. Available relationships: owners, provider
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: owners, provider (optional)
     * @return [ProviderOwnersMultiResourceDataDocument]
     */
    @GET("providerOwners")
    suspend fun providerOwnersGet(
        @Query("filter[owners.id]")
        filterOwnersId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<ProviderOwnersMultiResourceDataDocument>

    /**
     * GET providerOwners/{id}/relationships/owners Get owners relationship (\&quot;to-many\&quot;).
     * Retrieves owners relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Provider owner id
     * @param include Include related resources. Available relationships: owners (optional)
     * @param includeLinkage Return nested relationship linkage on included owners resources without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [ProviderOwnersOwnersMultiRelationshipDataDocument]
     */
    @GET("providerOwners/{id}/relationships/owners")
    suspend fun providerOwnersIdRelationshipsOwnersGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<ProviderOwnersOwnersMultiRelationshipDataDocument>

    /**
     * GET providerOwners/{id}/relationships/provider Get provider relationship
     * (\&quot;to-one\&quot;). Retrieves provider relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Provider owner id
     * @param include Include related resources. Available relationships: provider (optional)
     * @return [ProviderOwnersProviderSingleRelationshipDataDocument]
     */
    @GET("providerOwners/{id}/relationships/provider")
    suspend fun providerOwnersIdRelationshipsProviderGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
    ): Response<ProviderOwnersProviderSingleRelationshipDataDocument>
}
