package com.tidal.sdk.auth.di

import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.auth.DefaultCredentialsProvider
import com.tidal.sdk.auth.TokenRepository
import com.tidal.sdk.auth.util.DefaultRetryPolicy
import com.tidal.sdk.auth.util.DefaultTimeProvider
import com.tidal.sdk.auth.util.RetryPolicy
import com.tidal.sdk.auth.util.TimeProvider
import com.tidal.sdk.common.TidalMessage
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.MutableSharedFlow

@BindingContainer
internal class AuthModule {

    @Provides
    @SingleIn(AppScope::class)
    @Named("default")
    fun provideRetryPolicy(): RetryPolicy = DefaultRetryPolicy()

    @Provides
    @SingleIn(AppScope::class)
    fun provideTimeProvider(): TimeProvider = DefaultTimeProvider()

    @Provides
    @SingleIn(AppScope::class)
    fun provideCredentialsBus(): MutableSharedFlow<TidalMessage> = MutableSharedFlow()

    @Provides
    @SingleIn(AppScope::class)
    @JvmSuppressWildcards
    fun provideCredentialsProvider(
        bus: MutableSharedFlow<TidalMessage>,
        tokenRepository: TokenRepository,
    ): CredentialsProvider = DefaultCredentialsProvider(bus, tokenRepository)
}
