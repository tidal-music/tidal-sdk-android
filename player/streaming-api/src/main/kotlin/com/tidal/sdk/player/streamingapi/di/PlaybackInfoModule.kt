package com.tidal.sdk.player.streamingapi.di

import com.tidal.sdk.player.streamingapi.playbackinfo.api.PlaybackInfoService
import com.tidal.sdk.player.streamingapi.playbackinfo.mapper.ApiErrorMapper
import com.tidal.sdk.player.streamingapi.playbackinfo.offline.OfflinePlaybackInfoProvider
import com.tidal.sdk.player.streamingapi.playbackinfo.repository.PlaybackInfoRepository
import com.tidal.sdk.player.streamingapi.playbackinfo.repository.PlaybackInfoRepositoryDefault
import com.tidal.sdk.tidalapi.generated.apis.TrackManifests
import com.tidal.sdk.tidalapi.generated.apis.VideoManifests
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides

@BindingContainer
internal object PlaybackInfoModule {

    @Provides
    fun providePlaybackInfoRepository(
        offlinePlaybackInfoProvider: OfflinePlaybackInfoProvider?,
        playbackInfoService: PlaybackInfoService,
        trackManifests: TrackManifests,
        videoManifests: VideoManifests,
        apiErrorMapperLazy: Lazy<ApiErrorMapper>,
    ): PlaybackInfoRepository {
        return PlaybackInfoRepositoryDefault(
            offlinePlaybackInfoProvider,
            playbackInfoService,
            apiErrorMapperLazy,
            trackManifests,
            videoManifests,
        )
    }
}
