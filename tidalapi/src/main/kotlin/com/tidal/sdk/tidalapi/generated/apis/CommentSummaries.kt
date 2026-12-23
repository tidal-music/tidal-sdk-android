package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.CommentSummariesMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.CommentSummariesSubjectSingleRelationshipDataDocument
import retrofit2.Response
import retrofit2.http.*

interface CommentSummaries {
    /**
     * GET commentSummaries Get multiple commentSummaries. Returns one current summary per
     * accessible subject, for up to 20 subjects. Duplicates are returned once. Inaccessible or
     * missing subjects are omitted. Empty supported subjects still have a summary. IDs remain
     * stable as counts change. Counts include root comments on source files and direct replies on
     * comments. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param filterSubject Subjects whose counts to return.
     * @param countryCode ISO 3166-1 alpha-2 country code (optional)
     * @param include Include related resources. Available relationships: subject (optional)
     * @param includeLinkage Return relationship linkage without related content. Available direct
     *   relationships: subject (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: subject.track (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [CommentSummariesMultiResourceDataDocument]
     */
    @GET("commentSummaries")
    suspend fun commentSummariesGet(
        @Query("filter[subject]")
        filterSubject: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>,
        @Query("countryCode") countryCode: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<CommentSummariesMultiResourceDataDocument>

    /**
     * GET commentSummaries/{id}/relationships/subject Get subject relationship
     * (\&quot;to-one\&quot;). Retrieves subject relationship. Responses:
     * - 200: Successful response
     * - 400: `INVALID_REQUEST`: Invalid request
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     *
     * @param id Opaque identifier of one subject&#39;s current summary
     * @param include Include related resources. Available relationships: subject (optional)
     * @param includeLinkage Return nested relationship linkage on included subject resources
     *   without related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: subject.track (optional)
     * @param shareCode Share code used as a bearer credential for the resource. (optional)
     * @return [CommentSummariesSubjectSingleRelationshipDataDocument]
     */
    @GET("commentSummaries/{id}/relationships/subject")
    suspend fun commentSummariesIdRelationshipsSubjectGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
        @Query("shareCode") shareCode: kotlin.String? = null,
    ): Response<CommentSummariesSubjectSingleRelationshipDataDocument>
}
