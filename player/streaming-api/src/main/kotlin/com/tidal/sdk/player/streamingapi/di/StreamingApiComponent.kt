package com.tidal.sdk.player.streamingapi.di

import com.google.gson.Gson
import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.player.common.model.ApiError
import com.tidal.sdk.player.streamingapi.StreamingApi
import com.tidal.sdk.player.streamingapi.StreamingApiTimeoutConfig
import com.tidal.sdk.player.streamingapi.playbackinfo.offline.OfflinePlaybackInfoProvider
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.Qualifier
import java.io.File
import okhttp3.OkHttpClient

@DependencyGraph(
    AppScope::class,
    bindingContainers =
        [
            StreamingApiModule::class,
            PlaybackInfoModule::class,
            DrmLicenseModule::class,
            RetrofitModule::class,
        ],
)
interface StreamingApiComponent {

    val streamingApi: StreamingApi

    @DependencyGraph.Factory
    interface Factory {

        fun create(
            @Provides okHttpClient: OkHttpClient,
            @Provides streamingApiTimeoutConfig: StreamingApiTimeoutConfig,
            @Provides gson: Gson,
            @Provides apiErrorFactory: ApiError.Factory,
            @Provides offlinePlaybackInfoProvider: OfflinePlaybackInfoProvider?,
            @Provides credentialsProvider: CredentialsProvider,
            @Provides @Named("tidalApiCacheDir") tidalApiCacheDir: File?,
            @Provides @Named("apiEndpoint") apiEndpoint: String,
            @Provides @Named("openApiEndpoint") openApiEndpoint: String,
        ): StreamingApiComponent
    }

    @Qualifier @Retention(AnnotationRetention.RUNTIME) annotation class Local
}
