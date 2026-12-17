package com.tidal.sdk.player.playbackengine.di

import com.tidal.sdk.player.playbackengine.player.ExtendedExoPlayerFactory
import com.tidal.sdk.player.playbackengine.player.di.ExtendedExoPlayerComponent
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides

@BindingContainer
internal object ExtendedExoPlayerFactoryModule {

    @Provides
    fun extendedExoPlayerFactory(
        extendedExoPlayerComponentFactory: ExtendedExoPlayerComponent.Factory
    ): ExtendedExoPlayerFactory = ExtendedExoPlayerFactory(extendedExoPlayerComponentFactory)
}
