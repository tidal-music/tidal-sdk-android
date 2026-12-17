package com.tidal.sdk.player.di

import android.content.Context
import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.eventproducer.EventSender
import com.tidal.sdk.player.common.Configuration
import com.tidal.sdk.player.offlineplay.OfflinePlayProvider
import com.tidal.sdk.player.playbackengine.PlaybackEngine
import com.tidal.sdk.player.playbackengine.model.AssetTimeoutConfig
import com.tidal.sdk.player.playbackengine.model.BufferConfiguration
import com.tidal.sdk.player.playbackengine.playbackprivilege.PlaybackPrivilegeProvider
import com.tidal.sdk.player.playbackengine.player.CacheProvider
import com.tidal.sdk.player.streamingapi.StreamingApi
import com.tidal.sdk.player.streamingapi.StreamingApiTimeoutConfig
import com.tidal.sdk.player.streamingprivileges.StreamingPrivileges
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import okhttp3.OkHttpClient

@DependencyGraph(
    AppScope::class,
    bindingContainers =
        [
            PlayerModule::class,
            EventReporterModule::class,
            NetworkModule::class,
            PlaybackEngineModule::class,
            StreamingApiModule::class,
            StreamingPrivilegesModule::class,
        ],
)
internal interface PlayerComponent {

    val configuration: Configuration
    val playbackEngine: PlaybackEngine
    val streamingApi: StreamingApi
    val streamingPrivileges: StreamingPrivileges

    @DependencyGraph.Factory
    interface Factory {

        @Suppress("LongParameterList")
        fun create(
            @Provides context: Context,
            @Provides credentialsProvider: CredentialsProvider,
            @Provides eventSender: EventSender,
            @Provides @Named("enableDecoderFallback") enableDecoderFallback: Boolean,
            @Provides @Named("enableFloatOutput") enableFloatOutput: Boolean,
            @Provides @Named("enableCrossfade") enableCrossfade: Boolean,
            @Provides userClientIdSupplier: (() -> Int)?,
            @Provides version: String,
            @Provides bufferConfiguration: BufferConfiguration,
            @Provides assetTimeoutConfig: AssetTimeoutConfig,
            @Provides streamingApiTimeoutConfig: StreamingApiTimeoutConfig,
            @Provides cacheProvider: CacheProvider,
            @Provides @Named("isOfflineMode") isOfflineMode: Boolean,
            @Provides okHttpClient: OkHttpClient,
            @Provides @Named("isDebuggable") isDebuggable: Boolean,
            @Provides playbackPrivilegeProvider: PlaybackPrivilegeProvider,
            @Provides offlinePlayProvider: OfflinePlayProvider?,
            @Provides @Named("apiEndpoint") apiEndpoint: String,
            @Provides @Named("openApiEndpoint") openApiEndpoint: String,
        ): PlayerComponent
    }
}
