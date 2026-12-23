package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.SharingSummariesMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.SharingSummariesSubjectSingleRelationshipDataDocument
import retrofit2.Response
import retrofit2.http.*

interface SharingSummaries {
    /**
     * GET sharingSummaries Get multiple sharingSummaries. Returns one current summary per distinct
     * owned subject, for up to 20 subjects. Live subjects with no sharing return false flags.
     * Missing or inaccessible subjects are omitted. IDs remain stable as sharing changes.
     * Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterSubject Filter by subject. Also accepts &#x60;folders:me&#x60;.
     * @param include Include related resources. Available relationships: subject (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: subject (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: subject (optional)
     * @return [SharingSummariesMultiResourceDataDocument]
     */
    @GET("sharingSummaries")
    suspend fun sharingSummariesGet(
        @Query("filter[subject]")
        filterSubject: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<SharingSummariesMultiResourceDataDocument>

    /**
     * GET sharingSummaries/{id}/relationships/subject Get subject relationship
     * (\&quot;to-one\&quot;). Retrieves subject relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Opaque sharing summary ID
     * @param include Include related resources. Available relationships: subject (optional)
     * @param includeLinkage Return nested relationship linkage on included subject resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: subject (optional)
     * @return [SharingSummariesSubjectSingleRelationshipDataDocument]
     */
    @GET("sharingSummaries/{id}/relationships/subject")
    suspend fun sharingSummariesIdRelationshipsSubjectGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<SharingSummariesSubjectSingleRelationshipDataDocument>
}
