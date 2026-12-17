package com.tidal.sdk.player.streamingapi.di

import com.google.gson.Gson
import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.auth.network.NetworkLogLevel
import com.tidal.sdk.player.common.model.ApiError
import com.tidal.sdk.player.streamingapi.ManifestRetryPolicy
import com.tidal.sdk.player.streamingapi.StreamingApi
import com.tidal.sdk.player.streamingapi.StreamingApiDefault
import com.tidal.sdk.player.streamingapi.drm.repository.DrmLicenseRepository
import com.tidal.sdk.player.streamingapi.playbackinfo.mapper.ApiErrorMapper
import com.tidal.sdk.player.streamingapi.playbackinfo.model.ManifestMimeType
import com.tidal.sdk.player.streamingapi.playbackinfo.repository.PlaybackInfoRepository
import com.tidal.sdk.tidalapi.generated.TidalApiClient
import com.tidal.sdk.tidalapi.generated.apis.TrackManifests
import com.tidal.sdk.tidalapi.generated.apis.VideoManifests
import com.tidal.sdk.tidalapi.networking.RetrofitProvider
import dagger.Module
import dagger.Provides
import dagger.Reusable
import java.io.File
import javax.inject.Named
import okhttp3.OkHttpClient
import retrofit2.Converter
import retrofit2.converter.gson.GsonConverterFactory

@Module
internal object StreamingApiModule {

    @Provides
    @Reusable
    @StreamingApiComponent.Local
    fun provideGson(gson: Gson): Gson {
        return gson
            .newBuilder()
            .registerTypeAdapter(
                ManifestMimeType::class.java,
                ManifestMimeType.Converter.Deserializer(),
            )
            .create()
    }

    @Provides
    @Reusable
    fun provideConverterFactory(@StreamingApiComponent.Local gson: Gson): Converter.Factory {
        return GsonConverterFactory.create(gson)
    }

    @Provides
    @Reusable
    fun provideApiErrorMapper(apiErrorFactory: ApiError.Factory, gson: Gson) =
        ApiErrorMapper(apiErrorFactory, gson)

    @Provides
    @Reusable
    fun provideTidalApiClient(
        okHttpClient: OkHttpClient,
        credentialsProvider: CredentialsProvider,
        @Named("tidalApiCacheDir") cacheDir: File?,
        @Named("openApiEndpoint") openApiEndpoint: String,
    ): TidalApiClient =
        TidalApiClient(
            credentialsProvider,
            baseUrl = openApiEndpoint,
            retrofitProvider = manifestRetrofitProvider(okHttpClient, cacheDir),
        )

    /** Manifest requests use the TLS setup of the [OkHttpClient] the app passed to the player. */
    internal fun manifestRetrofitProvider(okHttpClient: OkHttpClient, cacheDir: File?) =
        RetrofitProvider(
            cacheDir,
            retryPolicy = ManifestRetryPolicy(),
            logLevel = NetworkLogLevel.NONE,
            okHttpClientCustomizer = { builder ->
                okHttpClient.x509TrustManager?.let {
                    builder.sslSocketFactory(okHttpClient.sslSocketFactory, it)
                }
            },
        )

    @Provides
    @Reusable
    fun provideTrackManifests(tidalApiClient: TidalApiClient): TrackManifests =
        tidalApiClient.createTrackManifests()

    @Provides
    @Reusable
    fun provideVideoManifests(tidalApiClient: TidalApiClient): VideoManifests =
        tidalApiClient.createVideoManifests()

    @Provides
    @Reusable
    fun streamingApiDefault(
        playbackInfoRepository: PlaybackInfoRepository,
        drmLicenseRepository: DrmLicenseRepository,
    ): StreamingApi = StreamingApiDefault(playbackInfoRepository, drmLicenseRepository)
}
