package com.tidal.sdk.tidalapi.generated.apis

import com.tidal.sdk.tidalapi.generated.infrastructure.CollectionFormats.*
import com.tidal.sdk.tidalapi.generated.models.MutationResponseDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantsCreateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantsCreateSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantsGranteeSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantsInvitationSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantsMultiResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantsSingleResourceDataDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantsSubjectSingleRelationshipDataDocument
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantsUpdateOperationPayload
import com.tidal.sdk.tidalapi.generated.models.ResourceGrantsUpdateSingleResourceDataDocument
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface ResourceGrants {

    /** enum for parameter filterRole */
    @Serializable
    enum class FilterRoleResourceGrantsGet(val value: kotlin.String) {
        @SerialName(value = "VIEWER") VIEWER("VIEWER"),
        @SerialName(value = "COLLABORATOR") COLLABORATOR("COLLABORATOR"),
        @SerialName(value = "OWNER") OWNER("OWNER"),
    }

    /** enum for parameter includeLinkage */
    @Serializable
    enum class IncludeLinkageResourceGrantsGet(val value: kotlin.String) {
        @SerialName(value = "grantee") grantee("grantee"),
        @SerialName(value = "invitation") invitation("invitation"),
        @SerialName(value = "subject") subject("subject"),
    }

    /**
     * GET resourceGrants Get multiple resourceGrants. Retrieves multiple resourceGrants by
     * available filters, or without if applicable. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param filterGrantee Filter by grantee. Use &#x60;groups:everyone&#x60; for the Everyone
     *   group. Also accepts &#x60;users:me&#x60;. (optional)
     * @param filterRole One of: VIEWER, COLLABORATOR, OWNER (e.g. &#x60;VIEWER&#x60;) (optional)
     * @param filterSelfAppliesTo Album, track or folder whose grants are listed, including those on
     *   its ancestor folders and albums. Each grant keeps the subject it is stored on. Also accepts
     *   &#x60;folders:me&#x60;. (optional)
     * @param filterSubject Filter by subject. Required unless &#x60;filter[self][appliesTo]&#x60;
     *   is used. The subject&#39;s owner reads all its grants; other callers read only grants made
     *   directly to them. Also accepts &#x60;folders:me&#x60;. (optional)
     * @param include Include related resources. Available relationships: grantee, invitation,
     *   subject (optional)
     * @param includeLinkage Comma-separated direct relationships to return as linkage only, without
     *   related content. (optional)
     * @param pageCursor Server-generated cursor value pointing a certain page of items. Optional,
     *   targets first page if not specified (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: grantee.artist.albums (optional)
     * @return [ResourceGrantsMultiResourceDataDocument]
     */
    @GET("resourceGrants")
    suspend fun resourceGrantsGet(
        @Query("filter[grantee]") filterGrantee: kotlin.String? = null,
        @Query("filter[role]") filterRole: FilterRoleResourceGrantsGet? = null,
        @Query("filter[self][appliesTo]") filterSelfAppliesTo: kotlin.String? = null,
        @Query("filter[subject]") filterSubject: kotlin.String? = null,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("page[cursor]") pageCursor: kotlin.String? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ResourceGrantsMultiResourceDataDocument>

    /**
     * DELETE resourceGrants/{id} Delete single resourceGrant. Deletes existing resourceGrant.
     * Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `ACCESS_OPERATION_RETRY`: The operation could not finish; retry the request
     *   `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Opaque resource grant ID
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @return [MutationResponseDocument]
     */
    @DELETE("resourceGrants/{id}")
    suspend fun resourceGrantsIdDelete(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
    ): Response<MutationResponseDocument>

    /** enum for parameter includeLinkage */
    @Serializable
    enum class IncludeLinkageResourceGrantsIdGet(val value: kotlin.String) {
        @SerialName(value = "grantee") grantee("grantee"),
        @SerialName(value = "invitation") invitation("invitation"),
        @SerialName(value = "subject") subject("subject"),
    }

    /**
     * GET resourceGrants/{id} Get single resourceGrant. Retrieves single resourceGrant by id.
     * Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Opaque resource grant ID
     * @param include Include related resources. Available relationships: grantee, invitation,
     *   subject (optional)
     * @param includeLinkage Comma-separated direct relationships to return as linkage only, without
     *   related content. (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: grantee.artist.albums (optional)
     * @return [ResourceGrantsSingleResourceDataDocument]
     */
    @GET("resourceGrants/{id}")
    suspend fun resourceGrantsIdGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("includeLinkage") includeLinkage: CSVParams? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ResourceGrantsSingleResourceDataDocument>

    /**
     * PATCH resourceGrants/{id} Update single resourceGrant. Updates existing resourceGrant.
     * Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `ROOT_FOLDER_NOT_MODIFIABLE`: The root folder cannot be renamed or deleted
     *   `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent `VALUE_REGEX_MISMATCH`:
     *   Value does not match the required format `VALUE_TOO_HIGH`: Value too high `VALUE_TOO_LOW`:
     *   Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 409: `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `ACCESS_OPERATION_RETRY`: The operation could not finish; retry the request
     *   `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Opaque resource grant ID
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param resourceGrantsUpdateOperationPayload (optional)
     * @return [ResourceGrantsUpdateSingleResourceDataDocument]
     */
    @PATCH("resourceGrants/{id}")
    suspend fun resourceGrantsIdPatch(
        @Path("id") id: kotlin.String,
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body resourceGrantsUpdateOperationPayload: ResourceGrantsUpdateOperationPayload? = null,
    ): Response<ResourceGrantsUpdateSingleResourceDataDocument>

    /**
     * GET resourceGrants/{id}/relationships/grantee Get grantee relationship
     * (\&quot;to-one\&quot;). Retrieves grantee relationship. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Opaque resource grant ID
     * @param include Include related resources. Available relationships: grantee (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: grantee.artist.albums (optional)
     * @return [ResourceGrantsGranteeSingleRelationshipDataDocument]
     */
    @GET("resourceGrants/{id}/relationships/grantee")
    suspend fun resourceGrantsIdRelationshipsGranteeGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ResourceGrantsGranteeSingleRelationshipDataDocument>

    /**
     * GET resourceGrants/{id}/relationships/invitation Get invitation relationship
     * (\&quot;to-one\&quot;). Retrieves invitation relationship. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Opaque resource grant ID
     * @param include Include related resources. Available relationships: invitation (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: invitation.subject (optional)
     * @return [ResourceGrantsInvitationSingleRelationshipDataDocument]
     */
    @GET("resourceGrants/{id}/relationships/invitation")
    suspend fun resourceGrantsIdRelationshipsInvitationGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ResourceGrantsInvitationSingleRelationshipDataDocument>

    /**
     * GET resourceGrants/{id}/relationships/subject Get subject relationship
     * (\&quot;to-one\&quot;). Retrieves subject relationship. Responses:
     * - 200: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `VALUE_EMPTY`: Value is empty `VALUE_IS_ABSENT`: Value is absent
     *   `VALUE_REGEX_MISMATCH`: Value does not match the required format `VALUE_TOO_HIGH`: Value
     *   too high `VALUE_TOO_LOW`: Value too low
     * - 403: `UNAUTHORIZED`: Access forbidden
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 429: `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `SERVICE_UNAVAILABLE`: Service temporarily unavailable
     *
     * @param id Opaque resource grant ID
     * @param include Include related resources. Available relationships: subject (optional)
     * @param replaceMedia Applies context-dependent replacements to media resource identifiers in
     *   selected relationships without changing stored data. Paths are comma-separated and follow
     *   &#x60;include&#x60; syntax. Example: subject (optional)
     * @return [ResourceGrantsSubjectSingleRelationshipDataDocument]
     */
    @GET("resourceGrants/{id}/relationships/subject")
    suspend fun resourceGrantsIdRelationshipsSubjectGet(
        @Path("id") id: kotlin.String,
        @Query("include")
        include: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null,
        @Query("replaceMedia") replaceMedia: kotlin.String? = null,
    ): Response<ResourceGrantsSubjectSingleRelationshipDataDocument>

    /**
     * POST resourceGrants Create single resourceGrant. Create a direct grant from &#x60;role&#x60;,
     * &#x60;subject&#x60; and &#x60;grantee&#x60;. Alternatively, redeem an invitation with only
     * the &#x60;invitation&#x60; relationship: the caller receives the invitation&#39;s role on its
     * subject, and the response is the caller&#39;s grant. Redeeming again returns the same grant.
     * Every redemption, repeated ones included, needs a password-protected invitation&#39;s
     * password and counts as a use of a limited invitation; password attempts are rate limited. The
     * invitation&#39;s creator cannot redeem it. Responses:
     * - 201: Successful response
     * - 400: `GENERIC_REQUEST_ERROR`: Invalid request `INVALID_ARRAY_LENGTH`: Invalid array length
     *   `INVALID_CURSOR`: Invalid cursor `INVALID_ENUM_VALUE`: Invalid enum value
     *   `INVALID_OBJECT_SIZE`: Invalid object size `INVALID_REQUEST_BODY`: Invalid request body
     *   `INVALID_RESOURCE_ID`: Invalid resource ID `INVALID_STRING_LENGTH`: Invalid string length
     *   `INVALID_VALUE_TYPE`: Invalid value type `MISSING_REQUIRED_PARAMETER`: Missing required
     *   parameter `ROOT_FOLDER_NOT_MODIFIABLE`: The root folder cannot be renamed or deleted
     *   `TOO_MANY_COLLABORATORS`: Playlist cannot have more than 50 collaborators `VALUE_EMPTY`:
     *   Value is empty `VALUE_IS_ABSENT`: Value is absent `VALUE_REGEX_MISMATCH`: Value does not
     *   match the required format `VALUE_TOO_HIGH`: Value too high `VALUE_TOO_LOW`: Value too low
     * - 403: `GENERIC_REQUEST_ERROR`: Request not allowed `SHARE_PASSWORD_INVALID`: The invitation
     *   password is incorrect `SHARE_PASSWORD_REQUIRED`: The invitation is password protected; send
     *   its password `UNAUTHORIZED`: Access forbidden; This invitation can no longer be accepted
     * - 404: `NOT_FOUND`: Resource not found
     * - 405: `METHOD_NOT_ALLOWED`: HTTP method not allowed
     * - 406: `NOT_ACCEPTABLE`: No acceptable response media type
     * - 409: `CONFLICT`: Resource conflict `IDEMPOTENT_REQUEST_IN_PROGRESS`: Request already in
     *   progress for this idempotency key
     * - 415: `UNSUPPORTED_MEDIA_TYPE`: Unsupported request media type or encoding
     * - 422: `IDEMPOTENT_REQUEST_PAYLOAD_MISMATCH`: Idempotency key reused for a different request
     * - 429: `SHARE_PASSWORD_ATTEMPTS_EXCEEDED`: Too many invitation password attempts; try again
     *   later `TOO_MANY_REQUESTS`: Rate limit exceeded
     * - 500: `INTERNAL_SERVER_ERROR`: Internal server error
     * - 503: `ACCESS_OPERATION_RETRY`: The operation could not finish; retry the request
     *   `INTERNAL_SERVER_ERROR`: Service temporarily unavailable `SERVICE_UNAVAILABLE`: Service
     *   temporarily unavailable
     *
     * @param idempotencyKey Unique idempotency key for safe retry of mutation requests. If the same
     *   caller repeats a key with the same method, path, query and payload, the original response
     *   is replayed. If the request differs, a 422 error is returned. (optional)
     * @param resourceGrantsCreateOperationPayload (optional)
     * @return [ResourceGrantsCreateSingleResourceDataDocument]
     */
    @POST("resourceGrants")
    suspend fun resourceGrantsPost(
        @Header("Idempotency-Key") idempotencyKey: kotlin.String? = null,
        @Body resourceGrantsCreateOperationPayload: ResourceGrantsCreateOperationPayload? = null,
    ): Response<ResourceGrantsCreateSingleResourceDataDocument>
}
