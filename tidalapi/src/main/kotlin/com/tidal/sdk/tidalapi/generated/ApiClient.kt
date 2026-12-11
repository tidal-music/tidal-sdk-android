package com.tidal.sdk.tidalapi.generated

import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.tidalapi.generated.apis.AcceptedTerms
import com.tidal.sdk.tidalapi.generated.apis.AlbumStatistics
import com.tidal.sdk.tidalapi.generated.apis.Albums
import com.tidal.sdk.tidalapi.generated.apis.Appreciations
import com.tidal.sdk.tidalapi.generated.apis.ArtistBiographies
import com.tidal.sdk.tidalapi.generated.apis.ArtistClaimStatuses
import com.tidal.sdk.tidalapi.generated.apis.ArtistClaims
import com.tidal.sdk.tidalapi.generated.apis.ArtistRoles
import com.tidal.sdk.tidalapi.generated.apis.ArtistSalesStatistics
import com.tidal.sdk.tidalapi.generated.apis.ArtistStreamsStatistics
import com.tidal.sdk.tidalapi.generated.apis.Artists
import com.tidal.sdk.tidalapi.generated.apis.ArtworkLibraries
import com.tidal.sdk.tidalapi.generated.apis.Artworks
import com.tidal.sdk.tidalapi.generated.apis.CatalogSubscriptionProducts
import com.tidal.sdk.tidalapi.generated.apis.ClientCertificates
import com.tidal.sdk.tidalapi.generated.apis.Clients
import com.tidal.sdk.tidalapi.generated.apis.CollaborationInviteRedemptions
import com.tidal.sdk.tidalapi.generated.apis.CollaborationInvites
import com.tidal.sdk.tidalapi.generated.apis.CommentSummaries
import com.tidal.sdk.tidalapi.generated.apis.Comments
import com.tidal.sdk.tidalapi.generated.apis.ContentClaims
import com.tidal.sdk.tidalapi.generated.apis.Credits
import com.tidal.sdk.tidalapi.generated.apis.Downloads
import com.tidal.sdk.tidalapi.generated.apis.DspSharingLinks
import com.tidal.sdk.tidalapi.generated.apis.DynamicModules
import com.tidal.sdk.tidalapi.generated.apis.DynamicPages
import com.tidal.sdk.tidalapi.generated.apis.EditorialPromotions
import com.tidal.sdk.tidalapi.generated.apis.FolderItems
import com.tidal.sdk.tidalapi.generated.apis.Folders
import com.tidal.sdk.tidalapi.generated.apis.Genres
import com.tidal.sdk.tidalapi.generated.apis.Groups
import com.tidal.sdk.tidalapi.generated.apis.Installations
import com.tidal.sdk.tidalapi.generated.apis.Lyrics
import com.tidal.sdk.tidalapi.generated.apis.ManualArtistClaims
import com.tidal.sdk.tidalapi.generated.apis.OfflineTasks
import com.tidal.sdk.tidalapi.generated.apis.PlayQueues
import com.tidal.sdk.tidalapi.generated.apis.PlaylistGenerationSchedules
import com.tidal.sdk.tidalapi.generated.apis.PlaylistGenerations
import com.tidal.sdk.tidalapi.generated.apis.Playlists
import com.tidal.sdk.tidalapi.generated.apis.PriceConfigurations
import com.tidal.sdk.tidalapi.generated.apis.ProviderOwners
import com.tidal.sdk.tidalapi.generated.apis.ProviderProductInfos
import com.tidal.sdk.tidalapi.generated.apis.Providers
import com.tidal.sdk.tidalapi.generated.apis.Purchases
import com.tidal.sdk.tidalapi.generated.apis.ReactionSummaries
import com.tidal.sdk.tidalapi.generated.apis.Reactions
import com.tidal.sdk.tidalapi.generated.apis.ResourceGrantInvitations
import com.tidal.sdk.tidalapi.generated.apis.ResourceGrants
import com.tidal.sdk.tidalapi.generated.apis.SavedShares
import com.tidal.sdk.tidalapi.generated.apis.Scopes
import com.tidal.sdk.tidalapi.generated.apis.SearchHistoryEntries
import com.tidal.sdk.tidalapi.generated.apis.SearchResults
import com.tidal.sdk.tidalapi.generated.apis.SearchSuggestions
import com.tidal.sdk.tidalapi.generated.apis.Shares
import com.tidal.sdk.tidalapi.generated.apis.SharingSummaries
import com.tidal.sdk.tidalapi.generated.apis.SquareConnections
import com.tidal.sdk.tidalapi.generated.apis.SquareItemVariationPhysicalCounts
import com.tidal.sdk.tidalapi.generated.apis.SquareItemVariations
import com.tidal.sdk.tidalapi.generated.apis.SquareItems
import com.tidal.sdk.tidalapi.generated.apis.SquareSites
import com.tidal.sdk.tidalapi.generated.apis.StripeConnections
import com.tidal.sdk.tidalapi.generated.apis.StripeDashboardLinks
import com.tidal.sdk.tidalapi.generated.apis.StudioHomeEventTiles
import com.tidal.sdk.tidalapi.generated.apis.StudioHomeInsightTiles
import com.tidal.sdk.tidalapi.generated.apis.StudioHomeMerchTiles
import com.tidal.sdk.tidalapi.generated.apis.StudioHomeMusicTiles
import com.tidal.sdk.tidalapi.generated.apis.SubscriptionPriceChangeDecisions
import com.tidal.sdk.tidalapi.generated.apis.TemporaryUserTokens
import com.tidal.sdk.tidalapi.generated.apis.Terms
import com.tidal.sdk.tidalapi.generated.apis.TrackFiles
import com.tidal.sdk.tidalapi.generated.apis.TrackManifests
import com.tidal.sdk.tidalapi.generated.apis.TrackSourceFiles
import com.tidal.sdk.tidalapi.generated.apis.TrackStatistics
import com.tidal.sdk.tidalapi.generated.apis.Tracks
import com.tidal.sdk.tidalapi.generated.apis.TracksMetadataStatus
import com.tidal.sdk.tidalapi.generated.apis.UsageRules
import com.tidal.sdk.tidalapi.generated.apis.UserCollectionAlbums
import com.tidal.sdk.tidalapi.generated.apis.UserCollectionArtists
import com.tidal.sdk.tidalapi.generated.apis.UserCollectionFolders
import com.tidal.sdk.tidalapi.generated.apis.UserCollectionPlaylists
import com.tidal.sdk.tidalapi.generated.apis.UserCollectionSaveForLaters
import com.tidal.sdk.tidalapi.generated.apis.UserCollectionTracks
import com.tidal.sdk.tidalapi.generated.apis.UserCollectionVideos
import com.tidal.sdk.tidalapi.generated.apis.UserDailyMixes
import com.tidal.sdk.tidalapi.generated.apis.UserDataExportRequests
import com.tidal.sdk.tidalapi.generated.apis.UserDataExports
import com.tidal.sdk.tidalapi.generated.apis.UserDiscoveryMixes
import com.tidal.sdk.tidalapi.generated.apis.UserFeedItems
import com.tidal.sdk.tidalapi.generated.apis.UserFeeds
import com.tidal.sdk.tidalapi.generated.apis.UserNewReleaseMixes
import com.tidal.sdk.tidalapi.generated.apis.UserOfflineMixes
import com.tidal.sdk.tidalapi.generated.apis.UserPlaybackStates
import com.tidal.sdk.tidalapi.generated.apis.UserRecommendationBlocks
import com.tidal.sdk.tidalapi.generated.apis.UserReports
import com.tidal.sdk.tidalapi.generated.apis.UserSubscriptionPriceChanges
import com.tidal.sdk.tidalapi.generated.apis.Users
import com.tidal.sdk.tidalapi.generated.apis.VideoManifests
import com.tidal.sdk.tidalapi.generated.apis.Videos
import com.tidal.sdk.tidalapi.generated.apis.ViewerContexts
import com.tidal.sdk.tidalapi.networking.RetrofitProvider

class TidalApiClient(
    credentialsProvider: CredentialsProvider,
    baseUrl: String = DEFAULT_BASE_URL,
    retrofitProvider: RetrofitProvider = RetrofitProvider(),
) {

    private val retrofit by lazy { retrofitProvider.provideRetrofit(baseUrl, credentialsProvider) }

    /** Returns an instance of the [AcceptedTerms] which can be used to make API calls to the */
    fun createAcceptedTerms(): AcceptedTerms {
        return retrofit.create(AcceptedTerms::class.java)
    }

    /** Returns an instance of the [AlbumStatistics] which can be used to make API calls to the */
    fun createAlbumStatistics(): AlbumStatistics {
        return retrofit.create(AlbumStatistics::class.java)
    }

    /** Returns an instance of the [Albums] which can be used to make API calls to the */
    fun createAlbums(): Albums {
        return retrofit.create(Albums::class.java)
    }

    /** Returns an instance of the [Appreciations] which can be used to make API calls to the */
    fun createAppreciations(): Appreciations {
        return retrofit.create(Appreciations::class.java)
    }

    /** Returns an instance of the [ArtistBiographies] which can be used to make API calls to the */
    fun createArtistBiographies(): ArtistBiographies {
        return retrofit.create(ArtistBiographies::class.java)
    }

    /**
     * Returns an instance of the [ArtistClaimStatuses] which can be used to make API calls to the
     */
    fun createArtistClaimStatuses(): ArtistClaimStatuses {
        return retrofit.create(ArtistClaimStatuses::class.java)
    }

    /** Returns an instance of the [ArtistClaims] which can be used to make API calls to the */
    fun createArtistClaims(): ArtistClaims {
        return retrofit.create(ArtistClaims::class.java)
    }

    /** Returns an instance of the [ArtistRoles] which can be used to make API calls to the */
    fun createArtistRoles(): ArtistRoles {
        return retrofit.create(ArtistRoles::class.java)
    }

    /**
     * Returns an instance of the [ArtistSalesStatistics] which can be used to make API calls to the
     */
    fun createArtistSalesStatistics(): ArtistSalesStatistics {
        return retrofit.create(ArtistSalesStatistics::class.java)
    }

    /**
     * Returns an instance of the [ArtistStreamsStatistics] which can be used to make API calls to
     * the
     */
    fun createArtistStreamsStatistics(): ArtistStreamsStatistics {
        return retrofit.create(ArtistStreamsStatistics::class.java)
    }

    /** Returns an instance of the [Artists] which can be used to make API calls to the */
    fun createArtists(): Artists {
        return retrofit.create(Artists::class.java)
    }

    /** Returns an instance of the [ArtworkLibraries] which can be used to make API calls to the */
    fun createArtworkLibraries(): ArtworkLibraries {
        return retrofit.create(ArtworkLibraries::class.java)
    }

    /** Returns an instance of the [Artworks] which can be used to make API calls to the */
    fun createArtworks(): Artworks {
        return retrofit.create(Artworks::class.java)
    }

    /**
     * Returns an instance of the [CatalogSubscriptionProducts] which can be used to make API calls
     * to the
     */
    fun createCatalogSubscriptionProducts(): CatalogSubscriptionProducts {
        return retrofit.create(CatalogSubscriptionProducts::class.java)
    }

    /**
     * Returns an instance of the [ClientCertificates] which can be used to make API calls to the
     */
    fun createClientCertificates(): ClientCertificates {
        return retrofit.create(ClientCertificates::class.java)
    }

    /** Returns an instance of the [Clients] which can be used to make API calls to the */
    fun createClients(): Clients {
        return retrofit.create(Clients::class.java)
    }

    /**
     * Returns an instance of the [CollaborationInviteRedemptions] which can be used to make API
     * calls to the
     */
    fun createCollaborationInviteRedemptions(): CollaborationInviteRedemptions {
        return retrofit.create(CollaborationInviteRedemptions::class.java)
    }

    /**
     * Returns an instance of the [CollaborationInvites] which can be used to make API calls to the
     */
    fun createCollaborationInvites(): CollaborationInvites {
        return retrofit.create(CollaborationInvites::class.java)
    }

    /** Returns an instance of the [CommentSummaries] which can be used to make API calls to the */
    fun createCommentSummaries(): CommentSummaries {
        return retrofit.create(CommentSummaries::class.java)
    }

    /** Returns an instance of the [Comments] which can be used to make API calls to the */
    fun createComments(): Comments {
        return retrofit.create(Comments::class.java)
    }

    /** Returns an instance of the [ContentClaims] which can be used to make API calls to the */
    fun createContentClaims(): ContentClaims {
        return retrofit.create(ContentClaims::class.java)
    }

    /** Returns an instance of the [Credits] which can be used to make API calls to the */
    fun createCredits(): Credits {
        return retrofit.create(Credits::class.java)
    }

    /** Returns an instance of the [Downloads] which can be used to make API calls to the */
    fun createDownloads(): Downloads {
        return retrofit.create(Downloads::class.java)
    }

    /** Returns an instance of the [DspSharingLinks] which can be used to make API calls to the */
    fun createDspSharingLinks(): DspSharingLinks {
        return retrofit.create(DspSharingLinks::class.java)
    }

    /** Returns an instance of the [DynamicModules] which can be used to make API calls to the */
    fun createDynamicModules(): DynamicModules {
        return retrofit.create(DynamicModules::class.java)
    }

    /** Returns an instance of the [DynamicPages] which can be used to make API calls to the */
    fun createDynamicPages(): DynamicPages {
        return retrofit.create(DynamicPages::class.java)
    }

    /**
     * Returns an instance of the [EditorialPromotions] which can be used to make API calls to the
     */
    fun createEditorialPromotions(): EditorialPromotions {
        return retrofit.create(EditorialPromotions::class.java)
    }

    /** Returns an instance of the [FolderItems] which can be used to make API calls to the */
    fun createFolderItems(): FolderItems {
        return retrofit.create(FolderItems::class.java)
    }

    /** Returns an instance of the [Folders] which can be used to make API calls to the */
    fun createFolders(): Folders {
        return retrofit.create(Folders::class.java)
    }

    /** Returns an instance of the [Genres] which can be used to make API calls to the */
    fun createGenres(): Genres {
        return retrofit.create(Genres::class.java)
    }

    /** Returns an instance of the [Groups] which can be used to make API calls to the */
    fun createGroups(): Groups {
        return retrofit.create(Groups::class.java)
    }

    /** Returns an instance of the [Installations] which can be used to make API calls to the */
    fun createInstallations(): Installations {
        return retrofit.create(Installations::class.java)
    }

    /** Returns an instance of the [Lyrics] which can be used to make API calls to the */
    fun createLyrics(): Lyrics {
        return retrofit.create(Lyrics::class.java)
    }

    /**
     * Returns an instance of the [ManualArtistClaims] which can be used to make API calls to the
     */
    fun createManualArtistClaims(): ManualArtistClaims {
        return retrofit.create(ManualArtistClaims::class.java)
    }

    /** Returns an instance of the [OfflineTasks] which can be used to make API calls to the */
    fun createOfflineTasks(): OfflineTasks {
        return retrofit.create(OfflineTasks::class.java)
    }

    /** Returns an instance of the [PlayQueues] which can be used to make API calls to the */
    fun createPlayQueues(): PlayQueues {
        return retrofit.create(PlayQueues::class.java)
    }

    /**
     * Returns an instance of the [PlaylistGenerationSchedules] which can be used to make API calls
     * to the
     */
    fun createPlaylistGenerationSchedules(): PlaylistGenerationSchedules {
        return retrofit.create(PlaylistGenerationSchedules::class.java)
    }

    /**
     * Returns an instance of the [PlaylistGenerations] which can be used to make API calls to the
     */
    fun createPlaylistGenerations(): PlaylistGenerations {
        return retrofit.create(PlaylistGenerations::class.java)
    }

    /** Returns an instance of the [Playlists] which can be used to make API calls to the */
    fun createPlaylists(): Playlists {
        return retrofit.create(Playlists::class.java)
    }

    /**
     * Returns an instance of the [PriceConfigurations] which can be used to make API calls to the
     */
    fun createPriceConfigurations(): PriceConfigurations {
        return retrofit.create(PriceConfigurations::class.java)
    }

    /** Returns an instance of the [ProviderOwners] which can be used to make API calls to the */
    fun createProviderOwners(): ProviderOwners {
        return retrofit.create(ProviderOwners::class.java)
    }

    /**
     * Returns an instance of the [ProviderProductInfos] which can be used to make API calls to the
     */
    fun createProviderProductInfos(): ProviderProductInfos {
        return retrofit.create(ProviderProductInfos::class.java)
    }

    /** Returns an instance of the [Providers] which can be used to make API calls to the */
    fun createProviders(): Providers {
        return retrofit.create(Providers::class.java)
    }

    /** Returns an instance of the [Purchases] which can be used to make API calls to the */
    fun createPurchases(): Purchases {
        return retrofit.create(Purchases::class.java)
    }

    /** Returns an instance of the [ReactionSummaries] which can be used to make API calls to the */
    fun createReactionSummaries(): ReactionSummaries {
        return retrofit.create(ReactionSummaries::class.java)
    }

    /** Returns an instance of the [Reactions] which can be used to make API calls to the */
    fun createReactions(): Reactions {
        return retrofit.create(Reactions::class.java)
    }

    /**
     * Returns an instance of the [ResourceGrantInvitations] which can be used to make API calls to
     * the
     */
    fun createResourceGrantInvitations(): ResourceGrantInvitations {
        return retrofit.create(ResourceGrantInvitations::class.java)
    }

    /** Returns an instance of the [ResourceGrants] which can be used to make API calls to the */
    fun createResourceGrants(): ResourceGrants {
        return retrofit.create(ResourceGrants::class.java)
    }

    /** Returns an instance of the [SavedShares] which can be used to make API calls to the */
    fun createSavedShares(): SavedShares {
        return retrofit.create(SavedShares::class.java)
    }

    /** Returns an instance of the [Scopes] which can be used to make API calls to the */
    fun createScopes(): Scopes {
        return retrofit.create(Scopes::class.java)
    }

    /**
     * Returns an instance of the [SearchHistoryEntries] which can be used to make API calls to the
     */
    fun createSearchHistoryEntries(): SearchHistoryEntries {
        return retrofit.create(SearchHistoryEntries::class.java)
    }

    /** Returns an instance of the [SearchResults] which can be used to make API calls to the */
    fun createSearchResults(): SearchResults {
        return retrofit.create(SearchResults::class.java)
    }

    /** Returns an instance of the [SearchSuggestions] which can be used to make API calls to the */
    fun createSearchSuggestions(): SearchSuggestions {
        return retrofit.create(SearchSuggestions::class.java)
    }

    /** Returns an instance of the [Shares] which can be used to make API calls to the */
    fun createShares(): Shares {
        return retrofit.create(Shares::class.java)
    }

    /** Returns an instance of the [SharingSummaries] which can be used to make API calls to the */
    fun createSharingSummaries(): SharingSummaries {
        return retrofit.create(SharingSummaries::class.java)
    }

    /** Returns an instance of the [SquareConnections] which can be used to make API calls to the */
    fun createSquareConnections(): SquareConnections {
        return retrofit.create(SquareConnections::class.java)
    }

    /**
     * Returns an instance of the [SquareItemVariationPhysicalCounts] which can be used to make API
     * calls to the
     */
    fun createSquareItemVariationPhysicalCounts(): SquareItemVariationPhysicalCounts {
        return retrofit.create(SquareItemVariationPhysicalCounts::class.java)
    }

    /**
     * Returns an instance of the [SquareItemVariations] which can be used to make API calls to the
     */
    fun createSquareItemVariations(): SquareItemVariations {
        return retrofit.create(SquareItemVariations::class.java)
    }

    /** Returns an instance of the [SquareItems] which can be used to make API calls to the */
    fun createSquareItems(): SquareItems {
        return retrofit.create(SquareItems::class.java)
    }

    /** Returns an instance of the [SquareSites] which can be used to make API calls to the */
    fun createSquareSites(): SquareSites {
        return retrofit.create(SquareSites::class.java)
    }

    /** Returns an instance of the [StripeConnections] which can be used to make API calls to the */
    fun createStripeConnections(): StripeConnections {
        return retrofit.create(StripeConnections::class.java)
    }

    /**
     * Returns an instance of the [StripeDashboardLinks] which can be used to make API calls to the
     */
    fun createStripeDashboardLinks(): StripeDashboardLinks {
        return retrofit.create(StripeDashboardLinks::class.java)
    }

    /**
     * Returns an instance of the [StudioHomeEventTiles] which can be used to make API calls to the
     */
    fun createStudioHomeEventTiles(): StudioHomeEventTiles {
        return retrofit.create(StudioHomeEventTiles::class.java)
    }

    /**
     * Returns an instance of the [StudioHomeInsightTiles] which can be used to make API calls to
     * the
     */
    fun createStudioHomeInsightTiles(): StudioHomeInsightTiles {
        return retrofit.create(StudioHomeInsightTiles::class.java)
    }

    /**
     * Returns an instance of the [StudioHomeMerchTiles] which can be used to make API calls to the
     */
    fun createStudioHomeMerchTiles(): StudioHomeMerchTiles {
        return retrofit.create(StudioHomeMerchTiles::class.java)
    }

    /**
     * Returns an instance of the [StudioHomeMusicTiles] which can be used to make API calls to the
     */
    fun createStudioHomeMusicTiles(): StudioHomeMusicTiles {
        return retrofit.create(StudioHomeMusicTiles::class.java)
    }

    /**
     * Returns an instance of the [SubscriptionPriceChangeDecisions] which can be used to make API
     * calls to the
     */
    fun createSubscriptionPriceChangeDecisions(): SubscriptionPriceChangeDecisions {
        return retrofit.create(SubscriptionPriceChangeDecisions::class.java)
    }

    /**
     * Returns an instance of the [TemporaryUserTokens] which can be used to make API calls to the
     */
    fun createTemporaryUserTokens(): TemporaryUserTokens {
        return retrofit.create(TemporaryUserTokens::class.java)
    }

    /** Returns an instance of the [Terms] which can be used to make API calls to the */
    fun createTerms(): Terms {
        return retrofit.create(Terms::class.java)
    }

    /** Returns an instance of the [TrackFiles] which can be used to make API calls to the */
    fun createTrackFiles(): TrackFiles {
        return retrofit.create(TrackFiles::class.java)
    }

    /** Returns an instance of the [TrackManifests] which can be used to make API calls to the */
    fun createTrackManifests(): TrackManifests {
        return retrofit.create(TrackManifests::class.java)
    }

    /** Returns an instance of the [TrackSourceFiles] which can be used to make API calls to the */
    fun createTrackSourceFiles(): TrackSourceFiles {
        return retrofit.create(TrackSourceFiles::class.java)
    }

    /** Returns an instance of the [TrackStatistics] which can be used to make API calls to the */
    fun createTrackStatistics(): TrackStatistics {
        return retrofit.create(TrackStatistics::class.java)
    }

    /** Returns an instance of the [Tracks] which can be used to make API calls to the */
    fun createTracks(): Tracks {
        return retrofit.create(Tracks::class.java)
    }

    /**
     * Returns an instance of the [TracksMetadataStatus] which can be used to make API calls to the
     */
    fun createTracksMetadataStatus(): TracksMetadataStatus {
        return retrofit.create(TracksMetadataStatus::class.java)
    }

    /** Returns an instance of the [UsageRules] which can be used to make API calls to the */
    fun createUsageRules(): UsageRules {
        return retrofit.create(UsageRules::class.java)
    }

    /**
     * Returns an instance of the [UserCollectionAlbums] which can be used to make API calls to the
     */
    fun createUserCollectionAlbums(): UserCollectionAlbums {
        return retrofit.create(UserCollectionAlbums::class.java)
    }

    /**
     * Returns an instance of the [UserCollectionArtists] which can be used to make API calls to the
     */
    fun createUserCollectionArtists(): UserCollectionArtists {
        return retrofit.create(UserCollectionArtists::class.java)
    }

    /**
     * Returns an instance of the [UserCollectionFolders] which can be used to make API calls to the
     */
    fun createUserCollectionFolders(): UserCollectionFolders {
        return retrofit.create(UserCollectionFolders::class.java)
    }

    /**
     * Returns an instance of the [UserCollectionPlaylists] which can be used to make API calls to
     * the
     */
    fun createUserCollectionPlaylists(): UserCollectionPlaylists {
        return retrofit.create(UserCollectionPlaylists::class.java)
    }

    /**
     * Returns an instance of the [UserCollectionSaveForLaters] which can be used to make API calls
     * to the
     */
    fun createUserCollectionSaveForLaters(): UserCollectionSaveForLaters {
        return retrofit.create(UserCollectionSaveForLaters::class.java)
    }

    /**
     * Returns an instance of the [UserCollectionTracks] which can be used to make API calls to the
     */
    fun createUserCollectionTracks(): UserCollectionTracks {
        return retrofit.create(UserCollectionTracks::class.java)
    }

    /**
     * Returns an instance of the [UserCollectionVideos] which can be used to make API calls to the
     */
    fun createUserCollectionVideos(): UserCollectionVideos {
        return retrofit.create(UserCollectionVideos::class.java)
    }

    /** Returns an instance of the [UserDailyMixes] which can be used to make API calls to the */
    fun createUserDailyMixes(): UserDailyMixes {
        return retrofit.create(UserDailyMixes::class.java)
    }

    /**
     * Returns an instance of the [UserDataExportRequests] which can be used to make API calls to
     * the
     */
    fun createUserDataExportRequests(): UserDataExportRequests {
        return retrofit.create(UserDataExportRequests::class.java)
    }

    /** Returns an instance of the [UserDataExports] which can be used to make API calls to the */
    fun createUserDataExports(): UserDataExports {
        return retrofit.create(UserDataExports::class.java)
    }

    /**
     * Returns an instance of the [UserDiscoveryMixes] which can be used to make API calls to the
     */
    fun createUserDiscoveryMixes(): UserDiscoveryMixes {
        return retrofit.create(UserDiscoveryMixes::class.java)
    }

    /** Returns an instance of the [UserFeedItems] which can be used to make API calls to the */
    fun createUserFeedItems(): UserFeedItems {
        return retrofit.create(UserFeedItems::class.java)
    }

    /** Returns an instance of the [UserFeeds] which can be used to make API calls to the */
    fun createUserFeeds(): UserFeeds {
        return retrofit.create(UserFeeds::class.java)
    }

    /**
     * Returns an instance of the [UserNewReleaseMixes] which can be used to make API calls to the
     */
    fun createUserNewReleaseMixes(): UserNewReleaseMixes {
        return retrofit.create(UserNewReleaseMixes::class.java)
    }

    /** Returns an instance of the [UserOfflineMixes] which can be used to make API calls to the */
    fun createUserOfflineMixes(): UserOfflineMixes {
        return retrofit.create(UserOfflineMixes::class.java)
    }

    /**
     * Returns an instance of the [UserPlaybackStates] which can be used to make API calls to the
     */
    fun createUserPlaybackStates(): UserPlaybackStates {
        return retrofit.create(UserPlaybackStates::class.java)
    }

    /**
     * Returns an instance of the [UserRecommendationBlocks] which can be used to make API calls to
     * the
     */
    fun createUserRecommendationBlocks(): UserRecommendationBlocks {
        return retrofit.create(UserRecommendationBlocks::class.java)
    }

    /** Returns an instance of the [UserReports] which can be used to make API calls to the */
    fun createUserReports(): UserReports {
        return retrofit.create(UserReports::class.java)
    }

    /**
     * Returns an instance of the [UserSubscriptionPriceChanges] which can be used to make API calls
     * to the
     */
    fun createUserSubscriptionPriceChanges(): UserSubscriptionPriceChanges {
        return retrofit.create(UserSubscriptionPriceChanges::class.java)
    }

    /** Returns an instance of the [Users] which can be used to make API calls to the */
    fun createUsers(): Users {
        return retrofit.create(Users::class.java)
    }

    /** Returns an instance of the [VideoManifests] which can be used to make API calls to the */
    fun createVideoManifests(): VideoManifests {
        return retrofit.create(VideoManifests::class.java)
    }

    /** Returns an instance of the [Videos] which can be used to make API calls to the */
    fun createVideos(): Videos {
        return retrofit.create(Videos::class.java)
    }

    /** Returns an instance of the [ViewerContexts] which can be used to make API calls to the */
    fun createViewerContexts(): ViewerContexts {
        return retrofit.create(ViewerContexts::class.java)
    }

    companion object {
        const val DEFAULT_BASE_URL = "https://openapi.tidal.com/v2/"
    }
}
