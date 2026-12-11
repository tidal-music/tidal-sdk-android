package com.tidal.sdk.tidalapi.generated.models

import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.contextual
import kotlinx.serialization.modules.polymorphic

fun getOneOfSerializer() = SerializersModule {
    polymorphic(IncludedInner::class) {
        subclass(AcceptedTermsResourceObject::class, AcceptedTermsResourceObject.serializer())
        subclass(AlbumStatisticsResourceObject::class, AlbumStatisticsResourceObject.serializer())
        subclass(AlbumsResourceObject::class, AlbumsResourceObject.serializer())
        subclass(AppreciationsResourceObject::class, AppreciationsResourceObject.serializer())
        subclass(
            ArtistBiographiesResourceObject::class,
            ArtistBiographiesResourceObject.serializer(),
        )
        subclass(
            ArtistClaimStatusesResourceObject::class,
            ArtistClaimStatusesResourceObject.serializer(),
        )
        subclass(ArtistClaimsResourceObject::class, ArtistClaimsResourceObject.serializer())
        subclass(ArtistRolesResourceObject::class, ArtistRolesResourceObject.serializer())
        subclass(
            ArtistSalesStatisticsResourceObject::class,
            ArtistSalesStatisticsResourceObject.serializer(),
        )
        subclass(
            ArtistStreamsStatisticsResourceObject::class,
            ArtistStreamsStatisticsResourceObject.serializer(),
        )
        subclass(ArtistsResourceObject::class, ArtistsResourceObject.serializer())
        subclass(ArtworkLibrariesResourceObject::class, ArtworkLibrariesResourceObject.serializer())
        subclass(ArtworksResourceObject::class, ArtworksResourceObject.serializer())
        subclass(
            CatalogSubscriptionProductsResourceObject::class,
            CatalogSubscriptionProductsResourceObject.serializer(),
        )
        subclass(
            ChangeEventStreamsResourceObject::class,
            ChangeEventStreamsResourceObject.serializer(),
        )
        subclass(
            ClientCertificatesResourceObject::class,
            ClientCertificatesResourceObject.serializer(),
        )
        subclass(ClientsResourceObject::class, ClientsResourceObject.serializer())
        subclass(
            CollaborationInviteRedemptionsResourceObject::class,
            CollaborationInviteRedemptionsResourceObject.serializer(),
        )
        subclass(
            CollaborationInvitesResourceObject::class,
            CollaborationInvitesResourceObject.serializer(),
        )
        subclass(CommentSummariesResourceObject::class, CommentSummariesResourceObject.serializer())
        subclass(CommentsResourceObject::class, CommentsResourceObject.serializer())
        subclass(ContentClaimsResourceObject::class, ContentClaimsResourceObject.serializer())
        subclass(CreditsResourceObject::class, CreditsResourceObject.serializer())
        subclass(DownloadsResourceObject::class, DownloadsResourceObject.serializer())
        subclass(DspSharingLinksResourceObject::class, DspSharingLinksResourceObject.serializer())
        subclass(DynamicModulesResourceObject::class, DynamicModulesResourceObject.serializer())
        subclass(DynamicPagesResourceObject::class, DynamicPagesResourceObject.serializer())
        subclass(
            EditorialPromotionsResourceObject::class,
            EditorialPromotionsResourceObject.serializer(),
        )
        subclass(FolderItemsResourceObject::class, FolderItemsResourceObject.serializer())
        subclass(FoldersResourceObject::class, FoldersResourceObject.serializer())
        subclass(GenresResourceObject::class, GenresResourceObject.serializer())
        subclass(GroupsResourceObject::class, GroupsResourceObject.serializer())
        subclass(InstallationsResourceObject::class, InstallationsResourceObject.serializer())
        subclass(LyricsResourceObject::class, LyricsResourceObject.serializer())
        subclass(
            ManualArtistClaimsResourceObject::class,
            ManualArtistClaimsResourceObject.serializer(),
        )
        subclass(OfflineTasksResourceObject::class, OfflineTasksResourceObject.serializer())
        subclass(PlayQueuesResourceObject::class, PlayQueuesResourceObject.serializer())
        subclass(
            PlaylistGenerationSchedulesResourceObject::class,
            PlaylistGenerationSchedulesResourceObject.serializer(),
        )
        subclass(
            PlaylistGenerationsResourceObject::class,
            PlaylistGenerationsResourceObject.serializer(),
        )
        subclass(PlaylistsResourceObject::class, PlaylistsResourceObject.serializer())
        subclass(
            PriceConfigurationsResourceObject::class,
            PriceConfigurationsResourceObject.serializer(),
        )
        subclass(ProviderOwnersResourceObject::class, ProviderOwnersResourceObject.serializer())
        subclass(
            ProviderProductInfosResourceObject::class,
            ProviderProductInfosResourceObject.serializer(),
        )
        subclass(ProvidersResourceObject::class, ProvidersResourceObject.serializer())
        subclass(PurchasesResourceObject::class, PurchasesResourceObject.serializer())
        subclass(
            ReactionSummariesResourceObject::class,
            ReactionSummariesResourceObject.serializer(),
        )
        subclass(ReactionsResourceObject::class, ReactionsResourceObject.serializer())
        subclass(
            ResourceGrantInvitationsResourceObject::class,
            ResourceGrantInvitationsResourceObject.serializer(),
        )
        subclass(ResourceGrantsResourceObject::class, ResourceGrantsResourceObject.serializer())
        subclass(SavedSharesResourceObject::class, SavedSharesResourceObject.serializer())
        subclass(ScopesResourceObject::class, ScopesResourceObject.serializer())
        subclass(
            SearchHistoryEntriesResourceObject::class,
            SearchHistoryEntriesResourceObject.serializer(),
        )
        subclass(SearchResultsResourceObject::class, SearchResultsResourceObject.serializer())
        subclass(
            SearchSuggestionsResourceObject::class,
            SearchSuggestionsResourceObject.serializer(),
        )
        subclass(SharesResourceObject::class, SharesResourceObject.serializer())
        subclass(SharingSummariesResourceObject::class, SharingSummariesResourceObject.serializer())
        subclass(
            SquareConnectionsResourceObject::class,
            SquareConnectionsResourceObject.serializer(),
        )
        subclass(
            SquareItemVariationPhysicalCountsResourceObject::class,
            SquareItemVariationPhysicalCountsResourceObject.serializer(),
        )
        subclass(
            SquareItemVariationsResourceObject::class,
            SquareItemVariationsResourceObject.serializer(),
        )
        subclass(SquareItemsResourceObject::class, SquareItemsResourceObject.serializer())
        subclass(SquareSitesResourceObject::class, SquareSitesResourceObject.serializer())
        subclass(
            StripeConnectionsResourceObject::class,
            StripeConnectionsResourceObject.serializer(),
        )
        subclass(
            StripeDashboardLinksResourceObject::class,
            StripeDashboardLinksResourceObject.serializer(),
        )
        subclass(
            StudioHomeEventTilesResourceObject::class,
            StudioHomeEventTilesResourceObject.serializer(),
        )
        subclass(
            StudioHomeInsightTilesResourceObject::class,
            StudioHomeInsightTilesResourceObject.serializer(),
        )
        subclass(
            StudioHomeMerchTilesResourceObject::class,
            StudioHomeMerchTilesResourceObject.serializer(),
        )
        subclass(
            StudioHomeMusicTilesResourceObject::class,
            StudioHomeMusicTilesResourceObject.serializer(),
        )
        subclass(
            SubscriptionPriceChangeDecisionsResourceObject::class,
            SubscriptionPriceChangeDecisionsResourceObject.serializer(),
        )
        subclass(
            TemporaryUserTokensResourceObject::class,
            TemporaryUserTokensResourceObject.serializer(),
        )
        subclass(TermsResourceObject::class, TermsResourceObject.serializer())
        subclass(TrackFilesResourceObject::class, TrackFilesResourceObject.serializer())
        subclass(TrackManifestsResourceObject::class, TrackManifestsResourceObject.serializer())
        subclass(TrackSourceFilesResourceObject::class, TrackSourceFilesResourceObject.serializer())
        subclass(TrackStatisticsResourceObject::class, TrackStatisticsResourceObject.serializer())
        subclass(
            TracksMetadataStatusResourceObject::class,
            TracksMetadataStatusResourceObject.serializer(),
        )
        subclass(TracksResourceObject::class, TracksResourceObject.serializer())
        subclass(UsageRulesResourceObject::class, UsageRulesResourceObject.serializer())
        subclass(
            UserCollectionAlbumsResourceObject::class,
            UserCollectionAlbumsResourceObject.serializer(),
        )
        subclass(
            UserCollectionArtistsResourceObject::class,
            UserCollectionArtistsResourceObject.serializer(),
        )
        subclass(
            UserCollectionFoldersResourceObject::class,
            UserCollectionFoldersResourceObject.serializer(),
        )
        subclass(
            UserCollectionPlaylistsResourceObject::class,
            UserCollectionPlaylistsResourceObject.serializer(),
        )
        subclass(
            UserCollectionSaveForLatersResourceObject::class,
            UserCollectionSaveForLatersResourceObject.serializer(),
        )
        subclass(
            UserCollectionTracksResourceObject::class,
            UserCollectionTracksResourceObject.serializer(),
        )
        subclass(
            UserCollectionVideosResourceObject::class,
            UserCollectionVideosResourceObject.serializer(),
        )
        subclass(UserDailyMixesResourceObject::class, UserDailyMixesResourceObject.serializer())
        subclass(
            UserDataExportRequestsResourceObject::class,
            UserDataExportRequestsResourceObject.serializer(),
        )
        subclass(UserDataExportsResourceObject::class, UserDataExportsResourceObject.serializer())
        subclass(
            UserDiscoveryMixesResourceObject::class,
            UserDiscoveryMixesResourceObject.serializer(),
        )
        subclass(UserFeedItemsResourceObject::class, UserFeedItemsResourceObject.serializer())
        subclass(UserFeedsResourceObject::class, UserFeedsResourceObject.serializer())
        subclass(
            UserNewReleaseMixesResourceObject::class,
            UserNewReleaseMixesResourceObject.serializer(),
        )
        subclass(UserOfflineMixesResourceObject::class, UserOfflineMixesResourceObject.serializer())
        subclass(
            UserPlaybackStatesResourceObject::class,
            UserPlaybackStatesResourceObject.serializer(),
        )
        subclass(
            UserRecommendationBlocksResourceObject::class,
            UserRecommendationBlocksResourceObject.serializer(),
        )
        subclass(UserReportsResourceObject::class, UserReportsResourceObject.serializer())
        subclass(UserRewindsResourceObject::class, UserRewindsResourceObject.serializer())
        subclass(
            UserSubscriptionPriceChangesResourceObject::class,
            UserSubscriptionPriceChangesResourceObject.serializer(),
        )
        subclass(UsersResourceObject::class, UsersResourceObject.serializer())
        subclass(VideoManifestsResourceObject::class, VideoManifestsResourceObject.serializer())
        subclass(VideosResourceObject::class, VideosResourceObject.serializer())
        subclass(ViewerContextsResourceObject::class, ViewerContextsResourceObject.serializer())
    }
    contextual(LyricsProvider::class, LyricsProviderSerializer)
    polymorphic(PriceBilling::class) {
        subclass(OneTimePriceBilling::class, OneTimePriceBilling.serializer())
        subclass(RecurringPriceBilling::class, RecurringPriceBilling.serializer())
    }
    contextual(UserFeedItemActivityDetails::class, UserFeedItemActivityDetailsSerializer)
}
