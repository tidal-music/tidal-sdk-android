package com.tidal.sdk.eventproducer.di

import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.eventproducer.model.EventsConfigProvider
import com.tidal.sdk.eventproducer.utils.HeadersUtils
import com.tidal.sdk.eventproducer.utils.TrueTimeWrapper
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides

@BindingContainer
internal class UtilsModule {

    @Provides
    fun provideHeadersUtils(
        configProvider: EventsConfigProvider,
        credentialsProvider: CredentialsProvider,
        trueTimeWrapper: TrueTimeWrapper,
    ): HeadersUtils =
        HeadersUtils(configProvider.config.appVersion, credentialsProvider, trueTimeWrapper)

    @Provides fun provideTrueTimeWrapper(): TrueTimeWrapper = TrueTimeWrapper()
}
