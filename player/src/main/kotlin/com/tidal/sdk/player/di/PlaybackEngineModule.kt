package com.tidal.sdk.player.di

import android.content.Context
import android.net.ConnectivityManager
import com.google.gson.Gson
import com.tidal.sdk.player.common.Configuration
import com.tidal.sdk.player.common.UUIDWrapper
import com.tidal.sdk.player.commonandroid.Base64Codec
import com.tidal.sdk.player.commonandroid.TrueTimeWrapper
import com.tidal.sdk.player.events.EventReporter
import com.tidal.sdk.player.offlineplay.OfflinePlayProvider
import com.tidal.sdk.player.playbackengine.PlaybackEngine
import com.tidal.sdk.player.playbackengine.PlaybackEngineModuleRoot
import com.tidal.sdk.player.playbackengine.model.AssetTimeoutConfig
import com.tidal.sdk.player.playbackengine.model.BufferConfiguration
import com.tidal.sdk.player.playbackengine.model.Event
import com.tidal.sdk.player.playbackengine.playbackprivilege.PlaybackPrivilegeProvider
import com.tidal.sdk.player.playbackengine.player.CacheProvider
import com.tidal.sdk.player.streamingapi.StreamingApi
import com.tidal.sdk.player.streamingprivileges.StreamingPrivileges
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import java.io.File
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow
import okhttp3.OkHttpClient

@BindingContainer
internal object PlaybackEngineModule {

    @Provides
    @SingleIn(AppScope::class)
    fun events(): MutableSharedFlow<Event> = MutableSharedFlow<Event>()

    @Provides
    @SingleIn(AppScope::class)
    fun configuration(@Named("isOfflineMode") isOfflineMode: Boolean): Configuration =
        Configuration(isOfflineMode)

    @Provides
    @SingleIn(AppScope::class)
    fun playbackEngine(
        context: Context,
        connectivityManager: ConnectivityManager,
        @Named("enableDecoderFallback") enableDecoderFallback: Boolean,
        @Named("enableFloatOutput") enableFloatOutput: Boolean,
        @Named("enableCrossfade") enableCrossfade: Boolean,
        events: MutableSharedFlow<Event>,
        bufferConfiguration: BufferConfiguration,
        assetTimeoutConfig: AssetTimeoutConfig,
        cacheProvider: CacheProvider,
        configuration: Configuration,
        @Named("appSpecificCacheDir") appSpecificCacheDir: File,
        streamingApi: StreamingApi,
        @Local okHttpClient: OkHttpClient,
        @LocalWithAuth okHttpClientWithAuth: OkHttpClient,
        gson: Gson,
        eventReporter: EventReporter,
        streamingPrivileges: StreamingPrivileges,
        uuidWrapper: UUIDWrapper,
        trueTimeWrapper: TrueTimeWrapper,
        playbackPrivilegeProvider: PlaybackPrivilegeProvider,
        offlinePlayProvider: OfflinePlayProvider?,
        base64Codec: Base64Codec,
        coroutineDispatcher: CoroutineDispatcher,
        coroutineScope: CoroutineScope,
    ): PlaybackEngine =
        PlaybackEngineModuleRoot(
                context,
                connectivityManager,
                enableDecoderFallback,
                enableFloatOutput,
                enableCrossfade,
                events,
                bufferConfiguration,
                assetTimeoutConfig,
                cacheProvider,
                configuration,
                appSpecificCacheDir,
                streamingApi,
                okHttpClient,
                okHttpClientWithAuth,
                gson,
                eventReporter,
                streamingPrivileges,
                uuidWrapper,
                trueTimeWrapper,
                playbackPrivilegeProvider,
                offlinePlayProvider?.offlineCacheProvider,
                offlinePlayProvider?.encryption,
                base64Codec,
                coroutineDispatcher,
                coroutineScope,
            )
            .playbackEngine
}
