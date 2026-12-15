package com.tidal.sdk.player.streamingapi.di

import com.google.gson.Gson
import com.tidal.sdk.auth.CredentialsProvider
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
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import java.io.File
import retrofit2.Converter
import retrofit2.converter.gson.GsonConverterFactory

@BindingContainer
internal object StreamingApiModule {

    @Provides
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
    fun provideConverterFactory(@StreamingApiComponent.Local gson: Gson): Converter.Factory {
        return GsonConverterFactory.create(gson)
    }

    @Provides
    fun provideApiErrorMapper(apiErrorFactory: ApiError.Factory, gson: Gson): ApiErrorMapper =
        ApiErrorMapper(apiErrorFactory, gson)

    @Provides
    fun provideTidalApiClient(
        credentialsProvider: CredentialsProvider,
        @Named("tidalApiCacheDir") cacheDir: File?,
        @Named("openApiEndpoint") openApiEndpoint: String,
    ): TidalApiClient =
        TidalApiClient(
            credentialsProvider,
            baseUrl = openApiEndpoint,
            retrofitProvider = RetrofitProvider(cacheDir, retryPolicy = ManifestRetryPolicy()),
        )

    @Provides
    fun provideTrackManifests(tidalApiClient: TidalApiClient): TrackManifests =
        tidalApiClient.createTrackManifests()

    @Provides
    fun provideVideoManifests(tidalApiClient: TidalApiClient): VideoManifests =
        tidalApiClient.createVideoManifests()

    @Provides
    fun streamingApiDefault(
        playbackInfoRepository: PlaybackInfoRepository,
        drmLicenseRepository: DrmLicenseRepository,
    ): StreamingApi = StreamingApiDefault(playbackInfoRepository, drmLicenseRepository)
}
