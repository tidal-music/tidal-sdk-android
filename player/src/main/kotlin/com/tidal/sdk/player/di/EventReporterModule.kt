package com.tidal.sdk.player.di

import android.app.UiModeManager
import android.content.Context
import android.net.ConnectivityManager
import com.google.gson.Gson
import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.eventproducer.EventSender
import com.tidal.sdk.player.common.UUIDWrapper
import com.tidal.sdk.player.commonandroid.Base64Codec
import com.tidal.sdk.player.commonandroid.TrueTimeWrapper
import com.tidal.sdk.player.commonandroid.jwt.Base64JwtDecoder
import com.tidal.sdk.player.events.ClientSupplier
import com.tidal.sdk.player.events.EventReporter
import com.tidal.sdk.player.events.EventReporterModuleRoot
import com.tidal.sdk.player.events.UserSupplier
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import okhttp3.OkHttpClient

@BindingContainer
internal object EventReporterModule {

    @Provides
    fun base64JwtDecoder(base64Codec: Base64Codec): Base64JwtDecoder = Base64JwtDecoder(base64Codec)

    @Provides
    @SingleIn(AppScope::class)
    fun userSupplier(
        base64JwtDecoder: Base64JwtDecoder,
        credentialsProvider: CredentialsProvider,
        userClientIdSupplier: (() -> Int)?,
    ): UserSupplier = UserSupplier(base64JwtDecoder, credentialsProvider, userClientIdSupplier)

    @Provides
    fun uiModeManager(context: Context): UiModeManager =
        context.getSystemService(UiModeManager::class.java)

    @Provides
    @SingleIn(AppScope::class)
    fun clientSupplier(
        context: Context,
        uiModeManager: UiModeManager,
        base64JwtDecoder: Base64JwtDecoder,
        credentialsProvider: CredentialsProvider,
        version: String,
    ): ClientSupplier =
        ClientSupplier(context, uiModeManager, base64JwtDecoder, credentialsProvider, version)

    @Provides fun coroutineDispatcher(): CoroutineDispatcher = Dispatchers.Default

    @Provides
    @SingleIn(AppScope::class)
    fun coroutineScope(coroutineDispatcher: CoroutineDispatcher): CoroutineScope =
        CoroutineScope(coroutineDispatcher)

    @Provides
    @SingleIn(AppScope::class)
    fun eventReporter(
        context: Context,
        connectivityManager: ConnectivityManager,
        userSupplier: UserSupplier,
        clientSupplier: ClientSupplier,
        @LocalWithCacheAndAuth okHttpClient: OkHttpClient,
        gson: Gson,
        uuidWrapper: UUIDWrapper,
        trueTimeWrapper: TrueTimeWrapper,
        eventSender: EventSender,
        coroutineScope: CoroutineScope,
    ): EventReporter =
        EventReporterModuleRoot(
                context,
                connectivityManager,
                userSupplier,
                clientSupplier,
                okHttpClient,
                gson,
                uuidWrapper,
                trueTimeWrapper,
                eventSender,
                coroutineScope,
            )
            .eventReporter
}
