package com.tidal.sdk.player.di

import com.google.gson.Gson
import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.player.common.model.ApiError
import com.tidal.sdk.player.offlineplay.OfflinePlayProvider
import com.tidal.sdk.player.streamingapi.StreamingApi
import com.tidal.sdk.player.streamingapi.StreamingApiModuleRoot
import com.tidal.sdk.player.streamingapi.StreamingApiTimeoutConfig
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import java.io.File
import okhttp3.OkHttpClient

private const val TIDAL_API_CACHE_DIR = "playerTidalApi"

@BindingContainer
internal object StreamingApiModule {

    @Provides fun apiErrorFactory(gson: Gson): ApiError.Factory = ApiError.Factory(gson)

    @Provides
    @Named("tidalApiCacheDir")
    fun tidalApiCacheDir(@Named("appSpecificCacheDir") appSpecificCacheDir: File): File =
        File(appSpecificCacheDir, TIDAL_API_CACHE_DIR)

    @Provides
    @SingleIn(AppScope::class)
    fun streamingApi(
        @LocalWithCacheAndAuth okHttpClient: OkHttpClient,
        streamingApiTimeoutConfig: StreamingApiTimeoutConfig,
        gson: Gson,
        apiErrorFactory: ApiError.Factory,
        offlinePlayProvider: OfflinePlayProvider?,
        credentialsProvider: CredentialsProvider,
        @Named("tidalApiCacheDir") tidalApiCacheDir: File,
        @Named("apiEndpoint") apiEndpoint: String,
        @Named("openApiEndpoint") openApiEndpoint: String,
    ): StreamingApi =
        StreamingApiModuleRoot(
                okHttpClient,
                streamingApiTimeoutConfig,
                gson,
                apiErrorFactory,
                offlinePlayProvider?.offlinePlaybackInfoProvider,
                credentialsProvider,
                tidalApiCacheDir,
                apiEndpoint,
                openApiEndpoint,
            )
            .streamingApi
}
