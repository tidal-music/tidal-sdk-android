package com.tidal.sdk.auth.di

import com.tidal.sdk.auth.TokenRepository
import com.tidal.sdk.auth.model.AuthConfig
import com.tidal.sdk.auth.storage.TokensStore
import com.tidal.sdk.auth.token.TokenService
import com.tidal.sdk.auth.util.RetryPolicy
import com.tidal.sdk.auth.util.TimeProvider
import com.tidal.sdk.auth.util.UpgradeTokenRetryPolicy
import com.tidal.sdk.common.TidalMessage
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.sync.Mutex
import retrofit2.Retrofit

@BindingContainer
internal class CredentialsModule {

    @Provides
    @SingleIn(AppScope::class)
    @Named("upgrade")
    fun provideUpgradeRetryPolicy(): RetryPolicy = UpgradeTokenRetryPolicy()

    @Provides
    @SingleIn(AppScope::class)
    fun provideTokenService(retrofit: Retrofit): TokenService {
        return retrofit.create(TokenService::class.java)
    }

    @SingleIn(AppScope::class)
    @Provides
    fun provideTokenRepository(
        authConfig: AuthConfig,
        timeProvider: TimeProvider,
        tokensStore: TokensStore,
        tokenService: TokenService,
        @Named("default") defaultBackoffPolicy: RetryPolicy,
        @Named("upgrade") upgradeBackoffPolicy: RetryPolicy,
        mutex: Mutex,
        bus: MutableSharedFlow<TidalMessage>,
    ): TokenRepository =
        TokenRepository(
            authConfig,
            timeProvider,
            tokensStore,
            tokenService,
            defaultBackoffPolicy,
            upgradeBackoffPolicy,
            mutex,
            bus,
        )
}
