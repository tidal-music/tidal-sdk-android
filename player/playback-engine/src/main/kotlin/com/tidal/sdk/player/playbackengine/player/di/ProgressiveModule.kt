package com.tidal.sdk.player.playbackengine.player.di

import androidx.media3.datasource.cache.CacheDataSource
import com.tidal.sdk.player.playbackengine.bts.DefaultBtsManifestFactory
import com.tidal.sdk.player.playbackengine.mediasource.PlayerProgressiveMediaSourceFactory
import com.tidal.sdk.player.playbackengine.mediasource.ProgressiveMediaSourceFactoryFactory
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides

@BindingContainer
internal object ProgressiveModule {

    @Provides
    fun playerProgressiveMediaSourceFactory(
        progressiveMediaSourceFactoryFactory: ProgressiveMediaSourceFactoryFactory,
        cacheDataSourceFactory: CacheDataSource.Factory,
        btsManifestFactory: DefaultBtsManifestFactory,
    ): PlayerProgressiveMediaSourceFactory =
        PlayerProgressiveMediaSourceFactory(
            progressiveMediaSourceFactoryFactory,
            cacheDataSourceFactory,
            btsManifestFactory,
        )
}
