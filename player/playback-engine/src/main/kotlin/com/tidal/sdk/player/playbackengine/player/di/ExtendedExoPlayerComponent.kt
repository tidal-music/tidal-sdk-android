package com.tidal.sdk.player.playbackengine.player.di

import android.os.Handler
import com.tidal.sdk.player.playbackengine.player.ExtendedExoPlayer
import com.tidal.sdk.player.playbackengine.player.ExtendedExoPlayerStateUpdateRunnable
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Qualifier
import dev.zacsweers.metro.Scope

@GraphExtension(
    bindingContainers =
        [
            ExtendedExoPlayerModule::class,
            MediaSourcererModule::class,
            RendererModule::class,
            ProgressiveModule::class,
        ]
)
@ExtendedExoPlayerComponent.Scoped
internal interface ExtendedExoPlayerComponent {

    val extendedExoPlayer: ExtendedExoPlayer
    val handler: Handler
    val stateUpdateRunnable: ExtendedExoPlayerStateUpdateRunnable

    @GraphExtension.Factory
    interface Factory {

        fun create(): ExtendedExoPlayerComponent
    }

    @Scope @Retention(AnnotationRetention.RUNTIME) annotation class Scoped

    @Qualifier @Retention(AnnotationRetention.RUNTIME) annotation class Local

    @Qualifier @Retention(AnnotationRetention.RUNTIME) annotation class LocalWithAuth
}
