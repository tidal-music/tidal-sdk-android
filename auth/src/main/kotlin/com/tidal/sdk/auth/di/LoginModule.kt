package com.tidal.sdk.auth.di

import com.tidal.sdk.auth.Auth
import com.tidal.sdk.auth.login.CodeChallengeBuilder
import com.tidal.sdk.auth.login.LoginRepository
import com.tidal.sdk.auth.login.LoginUriBuilder
import com.tidal.sdk.auth.model.AuthConfig
import com.tidal.sdk.auth.network.LoginService
import com.tidal.sdk.auth.storage.TokensStore
import com.tidal.sdk.auth.util.RetryPolicy
import com.tidal.sdk.auth.util.TimeProvider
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
internal class LoginModule {

    @Provides
    @SingleIn(AppScope::class)
    fun provideLoginAssistant(loginRepository: LoginRepository): Auth = Auth(loginRepository)

    @Provides fun provideCodeChallengeBuilder(): CodeChallengeBuilder = CodeChallengeBuilder()

    @Provides
    @SingleIn(AppScope::class)
    fun provideLoginUriBuilder(authConfig: AuthConfig): LoginUriBuilder {
        return LoginUriBuilder(
            authConfig.clientId,
            authConfig.clientUniqueKey,
            authConfig.tidalLoginServiceBaseUrl,
            authConfig.scopes,
        )
    }

    @Provides
    @SingleIn(AppScope::class)
    fun provideLoginService(retrofit: Retrofit): LoginService {
        return retrofit.create(LoginService::class.java)
    }

    @Provides
    @SingleIn(AppScope::class)
    @Suppress("LongParameterList")
    fun provideLoginRepository(
        authConfig: AuthConfig,
        timeProvider: TimeProvider,
        codeChallengeBuilder: CodeChallengeBuilder,
        loginUriBuilder: LoginUriBuilder,
        loginService: LoginService,
        tokensStore: TokensStore,
        mutex: Mutex,
        @Named("default") retryPolicy: RetryPolicy,
        bus: MutableSharedFlow<TidalMessage>,
    ): LoginRepository =
        LoginRepository(
            authConfig,
            timeProvider,
            codeChallengeBuilder,
            loginUriBuilder,
            loginService,
            tokensStore,
            retryPolicy,
            mutex,
            bus,
        )
}
