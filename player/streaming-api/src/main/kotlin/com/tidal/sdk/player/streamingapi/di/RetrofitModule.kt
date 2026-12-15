package com.tidal.sdk.player.streamingapi.di

import com.tidal.sdk.player.streamingapi.StreamingApiTimeoutConfig
import com.tidal.sdk.player.streamingapi.drm.api.DrmLicenseService
import com.tidal.sdk.player.streamingapi.playbackinfo.api.PlaybackInfoService
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import kotlin.time.toJavaDuration
import okhttp3.OkHttpClient
import retrofit2.Converter
import retrofit2.Retrofit

@BindingContainer
internal object RetrofitModule {

    @Provides
    @StreamingApiComponent.Local
    fun okHttpClient(
        okHttpClient: OkHttpClient,
        streamingApiTimeoutConfig: StreamingApiTimeoutConfig,
    ): OkHttpClient =
        okHttpClient
            .newBuilder()
            .connectTimeout(streamingApiTimeoutConfig.connectTimeout.toJavaDuration())
            .readTimeout(streamingApiTimeoutConfig.readTimeout.toJavaDuration())
            .writeTimeout(streamingApiTimeoutConfig.writeTimeout.toJavaDuration())
            .build()

    @Provides
    @SingleIn(AppScope::class)
    fun provideRetrofit(
        @StreamingApiComponent.Local okHttpClient: OkHttpClient,
        converterFactory: Converter.Factory,
        @Named("apiEndpoint") apiEndpoint: String,
    ): Retrofit =
        Retrofit.Builder()
            .baseUrl(apiEndpoint)
            .client(okHttpClient)
            .addConverterFactory(converterFactory)
            .build()

    @Provides
    @SingleIn(AppScope::class)
    fun providePlaybackInfoService(retrofit: Retrofit): PlaybackInfoService {
        return retrofit.create(PlaybackInfoService::class.java)
    }

    @Provides
    @SingleIn(AppScope::class)
    fun provideDrmLicenseService(retrofit: Retrofit): DrmLicenseService {
        return retrofit.create(DrmLicenseService::class.java)
    }
}
