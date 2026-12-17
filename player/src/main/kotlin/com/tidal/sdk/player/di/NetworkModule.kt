package com.tidal.sdk.player.di

import android.content.Context
import com.google.gson.Gson
import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.auth.model.Credentials
import com.tidal.sdk.player.auth.AuthorizationInterceptor
import com.tidal.sdk.player.auth.DefaultAuthenticator
import com.tidal.sdk.player.auth.RequestAuthorizationDelegate
import com.tidal.sdk.player.interceptor.NonIntrusiveHttpLoggingInterceptor
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.Qualifier
import dev.zacsweers.metro.SingleIn
import java.io.File
import okhttp3.Cache
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

@BindingContainer
internal object NetworkModule {

    @Provides
    @Named("appSpecificCacheDir")
    fun appSpecificCacheDir(context: Context): File = context.cacheDir

    @Provides
    @Named("okHttpCacheDir")
    fun okHttpCacheDir(@Named("appSpecificCacheDir") appSpecificCacheDir: File): File =
        File(appSpecificCacheDir, OKHTTP_CACHE_DIR)

    @Provides
    fun cache(@Named("okHttpCacheDir") okHttpCacheDir: File): Cache =
        Cache(okHttpCacheDir, OKHTTP_CACHE_SIZE)

    @Provides
    fun endpointsRequiringCredentialLevels(
        @Named("apiEndpoint") apiEndpoint: String
    ): Map<String, Set<Credentials.Level>> =
        mapOf("${apiEndpoint}rt/connect" to setOf(Credentials.Level.USER))

    @Provides
    fun requestAuthorizationDelegate(
        endpointsRequiringCredentialLevels:
            @JvmSuppressWildcards
            Map<String, Set<Credentials.Level>>
    ): RequestAuthorizationDelegate =
        RequestAuthorizationDelegate(endpointsRequiringCredentialLevels)

    @Provides
    fun authorizationInterceptor(
        credentialsProvider: CredentialsProvider,
        requestAuthorizationDelegate: RequestAuthorizationDelegate,
    ): AuthorizationInterceptor =
        AuthorizationInterceptor(credentialsProvider, requestAuthorizationDelegate)

    @Provides
    fun defaultAuthenticator(
        gson: Gson,
        credentialsProvider: CredentialsProvider,
        requestAuthorizationDelegate: RequestAuthorizationDelegate,
    ): DefaultAuthenticator =
        DefaultAuthenticator(gson, credentialsProvider, requestAuthorizationDelegate)

    @Provides
    @Named("basicLevelHttpLoggingInterceptor")
    fun basicLevelHttpLoggingInterceptor(): HttpLoggingInterceptor =
        HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BASIC)

    @Provides
    @Named("bodyLevelHttpLoggingInterceptor")
    fun bodyLevelHttpLoggingInterceptor(): HttpLoggingInterceptor =
        HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)

    @Provides
    fun nonIntrusiveHttpLoggingInterceptor(
        @Named("basicLevelHttpLoggingInterceptor")
        basicLevelHttpLoggingInterceptor: HttpLoggingInterceptor,
        @Named("bodyLevelHttpLoggingInterceptor")
        bodyLevelHttpLoggingInterceptor: HttpLoggingInterceptor,
    ): NonIntrusiveHttpLoggingInterceptor =
        NonIntrusiveHttpLoggingInterceptor(
            basicLevelHttpLoggingInterceptor,
            bodyLevelHttpLoggingInterceptor,
        )

    @Provides
    @SingleIn(AppScope::class)
    @Local
    fun okHttpClient(
        okHttpClient: OkHttpClient,
        @Named("isDebuggable") isDebuggable: Boolean,
        httpLoggingInterceptor: Lazy<NonIntrusiveHttpLoggingInterceptor>,
    ): OkHttpClient =
        okHttpClient
            .newBuilder()
            .apply {
                if (isDebuggable) {
                    addNetworkInterceptor(httpLoggingInterceptor.value)
                }
            }
            .build()

    @Provides
    @SingleIn(AppScope::class)
    @LocalWithAuth
    fun okHttpClientWithAuth(
        @Local okHttpClient: OkHttpClient,
        authorizationInterceptor: AuthorizationInterceptor,
        defaultAuthenticator: DefaultAuthenticator,
        @Named("isDebuggable") isDebuggable: Boolean,
        httpLoggingInterceptor: Lazy<NonIntrusiveHttpLoggingInterceptor>,
    ): OkHttpClient =
        okHttpClient
            .newBuilder()
            .addInterceptor(authorizationInterceptor)
            .authenticator(defaultAuthenticator)
            .apply {
                if (isDebuggable) {
                    addNetworkInterceptor(httpLoggingInterceptor.value)
                }
            }
            .build()

    @Provides
    @SingleIn(AppScope::class)
    @LocalWithCacheAndAuth
    fun okHttpClientWithCacheAndAuth(
        @LocalWithAuth okHttpClient: OkHttpClient,
        okHttpCache: Cache,
    ): OkHttpClient = okHttpClient.newBuilder().cache(okHttpCache).build()
}

private const val OKHTTP_CACHE_DIR = "okhttp"
private const val OKHTTP_CACHE_SIZE = (1024 * 1024 * 50).toLong()

@Qualifier @Retention(AnnotationRetention.RUNTIME) internal annotation class Local

@Qualifier @Retention(AnnotationRetention.RUNTIME) internal annotation class LocalWithAuth

@Qualifier @Retention(AnnotationRetention.RUNTIME) internal annotation class LocalWithCacheAndAuth
