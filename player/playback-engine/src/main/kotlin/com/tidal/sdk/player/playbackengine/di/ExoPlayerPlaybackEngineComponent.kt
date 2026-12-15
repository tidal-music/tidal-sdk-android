package com.tidal.sdk.player.playbackengine.di

import android.content.Context
import android.net.ConnectivityManager
import com.google.gson.Gson
import com.tidal.sdk.player.common.Configuration
import com.tidal.sdk.player.common.UUIDWrapper
import com.tidal.sdk.player.commonandroid.Base64Codec
import com.tidal.sdk.player.commonandroid.TrueTimeWrapper
import com.tidal.sdk.player.events.EventReporter
import com.tidal.sdk.player.playbackengine.Encryption
import com.tidal.sdk.player.playbackengine.PlaybackEngine
import com.tidal.sdk.player.playbackengine.model.AssetTimeoutConfig
import com.tidal.sdk.player.playbackengine.model.BufferConfiguration
import com.tidal.sdk.player.playbackengine.model.Event
import com.tidal.sdk.player.playbackengine.offline.cache.OfflineCacheProvider
import com.tidal.sdk.player.playbackengine.playbackprivilege.PlaybackPrivilegeProvider
import com.tidal.sdk.player.playbackengine.player.CacheProvider
import com.tidal.sdk.player.playbackengine.player.di.ExtendedExoPlayerComponent
import com.tidal.sdk.player.streamingapi.StreamingApi
import com.tidal.sdk.player.streamingprivileges.StreamingPrivileges
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.Qualifier
import java.io.File
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow
import okhttp3.OkHttpClient

@DependencyGraph(
    AppScope::class,
    bindingContainers =
        [ExoPlayerPlaybackEngineModule::class, ExtendedExoPlayerFactoryModule::class],
)
internal interface ExoPlayerPlaybackEngineComponent : ExtendedExoPlayerComponent.Factory {

    val playbackEngine: PlaybackEngine

    @DependencyGraph.Factory
    interface Factory {
        @Suppress("LongParameterList")
        fun create(
            @Provides context: Context,
            @Provides connectivityManager: ConnectivityManager,
            @Provides events: MutableSharedFlow<Event>,
            @Provides bufferConfiguration: BufferConfiguration,
            @Provides assetTimeoutConfig: AssetTimeoutConfig,
            @Provides cacheProvider: CacheProvider,
            @Provides configuration: Configuration,
            @Provides @Named("enableDecoderFallback") enableDecoderFallback: Boolean,
            @Provides @Named("enableFloatOutput") enableFloatOutput: Boolean,
            @Provides @Named("enableCrossfade") enableCrossfade: Boolean,
            @Provides appSpecificCacheDir: File,
            @Provides streamingApi: StreamingApi,
            @Provides @Local okHttpClient: OkHttpClient,
            @Provides @LocalWithAuth okHttpClientWithAuth: OkHttpClient,
            @Provides gson: Gson,
            @Provides eventReporter: EventReporter,
            @Provides streamingPrivileges: StreamingPrivileges,
            @Provides uuidWrapper: UUIDWrapper,
            @Provides trueTimeWrapper: TrueTimeWrapper,
            @Provides playbackPrivilegeProvider: PlaybackPrivilegeProvider,
            @Provides offlineCacheProvider: OfflineCacheProvider?,
            @Provides encryption: Encryption?,
            @Provides base64Codec: Base64Codec,
            @Provides coroutineDispatcher: CoroutineDispatcher,
            @Provides coroutineScope: CoroutineScope,
        ): ExoPlayerPlaybackEngineComponent
    }

    @Qualifier @Retention(AnnotationRetention.RUNTIME) annotation class Local

    @Qualifier @Retention(AnnotationRetention.RUNTIME) annotation class LocalWithAuth
}
