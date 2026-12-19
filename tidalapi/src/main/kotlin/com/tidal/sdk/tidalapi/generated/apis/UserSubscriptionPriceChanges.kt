package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.UserSubscriptionPriceChangesDecisionSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.UserSubscriptionPriceChangesMultiResourceDataDocument
import retrofit2.Response
import retrofit2.http.*

interface UserSubscriptionPriceChanges {
    /**
     * GET userSubscriptionPriceChanges Get multiple userSubscriptionPriceChanges. Retrieves
     * multiple userSubscriptionPriceChanges by available filters, or without if applicable.
     * Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterOwnersId User id. Also accepts &#x60;me&#x60;.
     * @param include Include related resources. Available relationships: decision (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: decision (optional)
     * @return [UserSubscriptionPriceChangesMultiResourceDataDocument]
     */
    @GET("userSubscriptionPriceChanges")
    suspend fun userSubscriptionPriceChangesGet(
        @Query("filter[owners.id]")
        filterOwnersId: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<UserSubscriptionPriceChangesMultiResourceDataDocument>

    /**
     * GET userSubscriptionPriceChanges/{id}/relationships/decision Get decision relationship
     * (\&quot;to-one\&quot;). Retrieves decision relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Price change id
     * @param include Include related resources. Available relationships: decision (optional)
     * @param includeLinkage Return nested relationship linkage on included decision resources
     *   without related content. (optional)
     * @return [UserSubscriptionPriceChangesDecisionSingleRelationshipDataDocument]
     */
    @GET("userSubscriptionPriceChanges/{id}/relationships/decision")
    suspend fun userSubscriptionPriceChangesIdRelationshipsDecisionGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
    ): Response<UserSubscriptionPriceChangesDecisionSingleRelationshipDataDocument>
}
