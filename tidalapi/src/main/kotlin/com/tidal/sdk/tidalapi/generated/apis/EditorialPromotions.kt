package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.EditorialPromotionsCoverArtMultiRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.EditorialPromotionsSubjectSingleRelationshipDataDocument
import retrofit2.Response
import retrofit2.http.*

interface EditorialPromotions {
    /**
     * GET editorialPromotions/{id}/relationships/coverArt Get coverArt relationship
     * (\&quot;to-many\&quot;). Retrieves coverArt relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Editorial promotion id
     * @param include Include related resources. Available relationships: coverArt (optional)
     * @param includeLinkage Return nested relationship linkage on included coverArt resources
     *   without related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @return [EditorialPromotionsCoverArtMultiRelationshipDataDocument]
     */
    @GET("editorialPromotions/{id}/relationships/coverArt")
    suspend fun editorialPromotionsIdRelationshipsCoverArtGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
    ): Response<EditorialPromotionsCoverArtMultiRelationshipDataDocument>

    /**
     * GET editorialPromotions/{id}/relationships/subject Get subject relationship
     * (\&quot;to-one\&quot;). Retrieves subject relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Editorial promotion id
     * @param include Include related resources. Available relationships: subject (optional)
     * @param includeLinkage Return nested relationship linkage on included subject resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: subject (optional)
     * @return [EditorialPromotionsSubjectSingleRelationshipDataDocument]
     */
    @GET("editorialPromotions/{id}/relationships/subject")
    suspend fun editorialPromotionsIdRelationshipsSubjectGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<EditorialPromotionsSubjectSingleRelationshipDataDocument>
}
