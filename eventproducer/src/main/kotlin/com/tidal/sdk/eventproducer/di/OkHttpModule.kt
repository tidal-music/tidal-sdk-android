package com.tidal.sdk.eventproducer.di

import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.eventproducer.BuildConfig
import com.tidal.sdk.eventproducer.auth.DefaultAuthenticator
import com.tidal.sdk.eventproducer.network.HeadersInterceptor
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

@BindingContainer
internal class OkHttpModule {

    @Provides
    @SingleIn(AppScope::class)
    @Named("loggingInterceptor")
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
    }

    @Provides
    @SingleIn(AppScope::class)
    @Named("headerInterceptor")
    fun provideHeadersInterceptor(credentialsProvider: CredentialsProvider): Interceptor =
        HeadersInterceptor(credentialsProvider)

    @Provides
    @SingleIn(AppScope::class)
    fun provideBaseOkHttpClient(
        @Named("loggingInterceptor") loggingInterceptor: HttpLoggingInterceptor,
        @Named("headerInterceptor") headerInterceptor: Interceptor,
        defaultAuthenticator: DefaultAuthenticator,
        okHttpClientCustomizer: (OkHttpClient.Builder) -> Unit,
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .apply {
                addInterceptor(headerInterceptor)
                authenticator(defaultAuthenticator)
                if (BuildConfig.DEBUG) {
                    addInterceptor(loggingInterceptor)
                }
                okHttpClientCustomizer(this)
            }
            .build()
    }
}
