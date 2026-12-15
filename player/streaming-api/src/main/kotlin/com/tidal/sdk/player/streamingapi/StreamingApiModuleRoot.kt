package com.tidal.sdk.player.streamingapi

import com.google.gson.Gson
import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.player.common.model.ApiError
import com.tidal.sdk.player.streamingapi.di.StreamingApiComponent
import com.tidal.sdk.player.streamingapi.playbackinfo.offline.OfflinePlaybackInfoProvider
import dev.zacsweers.metro.createGraphFactory
import java.io.File
import okhttp3.OkHttpClient

class StreamingApiModuleRoot(
    okHttpClient: OkHttpClient,
    streamingApiTimeoutConfig: StreamingApiTimeoutConfig,
    gson: Gson,
    apiErrorFactory: ApiError.Factory,
    offlinePlaybackInfoProvider: OfflinePlaybackInfoProvider?,
    credentialsProvider: CredentialsProvider,
    tidalApiCacheDir: File?,
    apiEndpoint: String,
    openApiEndpoint: String,
) {

    val streamingApi =
        componentFactoryF()
            .create(
                okHttpClient,
                streamingApiTimeoutConfig,
                gson,
                apiErrorFactory,
                offlinePlaybackInfoProvider,
                credentialsProvider,
                tidalApiCacheDir,
                apiEndpoint,
                openApiEndpoint,
            )
            .streamingApi

    companion object {

        private var componentFactoryF = { createGraphFactory<StreamingApiComponent.Factory>() }
    }
}
