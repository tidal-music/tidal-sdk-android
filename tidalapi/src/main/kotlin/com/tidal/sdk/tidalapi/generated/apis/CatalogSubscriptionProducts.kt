package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.CatalogSubscriptionProductsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.CatalogSubscriptionProductsPriceConfigurationsMultiRelationshipDataDocument
import retrofit2.Response
import retrofit2.http.*

interface CatalogSubscriptionProducts {
    /**
     * GET catalogSubscriptionProducts Get multiple catalogSubscriptionProducts. Retrieves multiple
     * catalogSubscriptionProducts by available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param countryCode Market whose catalog subscriptions are requested.
     * @param include Include related resources. Available relationships: priceConfigurations
     *   (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: priceConfigurations (optional)
     * @return [CatalogSubscriptionProductsMultiResourceDataDocument]
     */
    @GET("catalogSubscriptionProducts")
    suspend fun catalogSubscriptionProductsGet(
        @Query("countryCode") countryCode: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<CatalogSubscriptionProductsMultiResourceDataDocument>

    /**
     * GET catalogSubscriptionProducts/{id}/relationships/priceConfigurations Get
     * priceConfigurations relationship (\&quot;to-many\&quot;). Retrieves priceConfigurations
     * relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Catalog subscription product identifier
     * @param countryCode Market whose catalog subscriptions are requested.
     * @param include Include related resources. Available relationships: priceConfigurations
     *   (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [CatalogSubscriptionProductsPriceConfigurationsMultiRelationshipDataDocument]
     */
    @GET("catalogSubscriptionProducts/{id}/relationships/priceConfigurations")
    suspend fun catalogSubscriptionProductsIdRelationshipsPriceConfigurationsGet(
        @Path("id") id: kotlin.String,
        @Query("countryCode") countryCode: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<CatalogSubscriptionProductsPriceConfigurationsMultiRelationshipDataDocument>
}
