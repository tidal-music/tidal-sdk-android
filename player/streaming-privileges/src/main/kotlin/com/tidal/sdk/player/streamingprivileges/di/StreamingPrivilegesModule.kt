package com.tidal.sdk.player.streamingprivileges.di

import android.net.ConnectivityManager
import android.os.Handler
import android.os.HandlerThread
import android.os.Looper
import com.google.gson.Gson
import com.tidal.sdk.player.common.RequestBuilderFactory
import com.tidal.sdk.player.commonandroid.SystemClockWrapper
import com.tidal.sdk.player.commonandroid.TrueTimeWrapper
import com.tidal.sdk.player.streamingprivileges.MutableState
import com.tidal.sdk.player.streamingprivileges.RegisterDefaultNetworkCallbackRunnable
import com.tidal.sdk.player.streamingprivileges.ReleaseRunnable
import com.tidal.sdk.player.streamingprivileges.SetKeepAliveRunnable
import com.tidal.sdk.player.streamingprivileges.SetStreamingPrivilegesListenerRunnable
import com.tidal.sdk.player.streamingprivileges.StreamingPrivileges
import com.tidal.sdk.player.streamingprivileges.StreamingPrivilegesDefault
import com.tidal.sdk.player.streamingprivileges.StreamingPrivilegesEventDispatcher
import com.tidal.sdk.player.streamingprivileges.StreamingPrivilegesNetworkCallback
import com.tidal.sdk.player.streamingprivileges.acquire.AcquireRunnable
import com.tidal.sdk.player.streamingprivileges.connection.ConnectRunnable
import com.tidal.sdk.player.streamingprivileges.connection.DisconnectRunnable
import com.tidal.sdk.player.streamingprivileges.connection.SocketConnectionState
import com.tidal.sdk.player.streamingprivileges.connection.StreamingPrivilegesService
import com.tidal.sdk.player.streamingprivileges.connection.WebSocketConnectionRequestFactory
import com.tidal.sdk.player.streamingprivileges.connection.websocketevents.DumpCallbacksToHandlerWebSocketListener
import com.tidal.sdk.player.streamingprivileges.connection.websocketevents.OnWebSocketFailure
import com.tidal.sdk.player.streamingprivileges.connection.websocketevents.OnWebSocketMessage
import com.tidal.sdk.player.streamingprivileges.connection.websocketevents.OnWebSocketOpen
import com.tidal.sdk.player.streamingprivileges.messages.incoming.IncomingWebSocketMessageParser
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@BindingContainer
internal object StreamingPrivilegesModule {

    @Provides fun requestBuilderFactory(): RequestBuilderFactory = RequestBuilderFactory()

    @Provides
    fun incomingWebSocketMessageParser(gson: Gson): IncomingWebSocketMessageParser =
        IncomingWebSocketMessageParser(gson)

    @Provides
    fun webSocketConnectionRequestFactory(
        requestBuilderFactory: RequestBuilderFactory
    ): WebSocketConnectionRequestFactory = WebSocketConnectionRequestFactory(requestBuilderFactory)

    @Provides
    fun gsonConverterFactory(gson: Gson): GsonConverterFactory = GsonConverterFactory.create(gson)

    @Provides
    fun retrofit(
        okHttpClient: OkHttpClient,
        gsonConverterFactory: GsonConverterFactory,
        @Named("apiEndpoint") apiEndpoint: String,
    ): Retrofit =
        Retrofit.Builder()
            .client(okHttpClient)
            .baseUrl(apiEndpoint)
            .addConverterFactory(gsonConverterFactory)
            .build()!!

    @Provides
    fun streamingPrivilegeService(retrofit: Retrofit): StreamingPrivilegesService =
        retrofit.create(StreamingPrivilegesService::class.java)!!

    @Provides
    @SingleIn(AppScope::class)
    fun networkInteractionsLooper(): Looper =
        HandlerThread("StreamingPrivilegesNetworkInteractionsThread").let {
            it.start()
            it.looper
        }

    @Provides fun networkInteractionsHandler(looper: Looper): Handler = Handler(looper)

    @Provides fun systemClockWrapper(): SystemClockWrapper = SystemClockWrapper()

    @Provides @SingleIn(AppScope::class) fun mutableState(): MutableState = MutableState()

    @Provides
    fun streamingPrivilegesNetworkCallback(
        networkInteractionsHandler: Handler,
        connectRunnable: ConnectRunnable,
    ): StreamingPrivilegesNetworkCallback =
        StreamingPrivilegesNetworkCallback(networkInteractionsHandler, connectRunnable)

    @Provides
    fun streamingPrivilegesEventDispatcher(
        networkInteractionsHandler: Handler
    ): StreamingPrivilegesEventDispatcher =
        StreamingPrivilegesEventDispatcher(networkInteractionsHandler)

    @Provides
    fun connectRunnable(
        networkInteractionsHandler: Handler,
        mutableState: MutableState,
        streamingPrivilegesEventDispatcher: StreamingPrivilegesEventDispatcher,
        systemClockWrapper: SystemClockWrapper,
        okHttpClient: OkHttpClient,
        streamingPrivilegesService: StreamingPrivilegesService,
        webSocketConnectionRequestFactory: WebSocketConnectionRequestFactory,
        dumpCallbacksToHandlerWebSocketListenerFactory:
            DumpCallbacksToHandlerWebSocketListener.Factory, // ktlint-disable max-line-length
        // parameter-wrapping
        awaitingBackOffExpiryFactory:
            SocketConnectionState.Connecting.AwaitingBackOffExpiry.Factory, // ktlint-disable
        // max-line-length
        // parameter-wrapping
        forRealFactory: SocketConnectionState.Connecting.ForReal.Factory,
        registerDefaultNetworkCallbackRunnableFactory:
            RegisterDefaultNetworkCallbackRunnable.Factory, // ktlint-disable max-line-length
        // parameter-wrapping
    ): ConnectRunnable =
        ConnectRunnable(
            networkInteractionsHandler,
            mutableState,
            streamingPrivilegesEventDispatcher,
            systemClockWrapper,
            okHttpClient,
            streamingPrivilegesService,
            webSocketConnectionRequestFactory,
            dumpCallbacksToHandlerWebSocketListenerFactory,
            awaitingBackOffExpiryFactory,
            forRealFactory,
            registerDefaultNetworkCallbackRunnableFactory,
        )

    @Provides
    fun disconnectRunnable(
        mutableState: MutableState,
        connectivityManager: ConnectivityManager,
        streamingPrivilegesNetworkCallback: StreamingPrivilegesNetworkCallback,
    ): DisconnectRunnable =
        DisconnectRunnable(mutableState, connectivityManager, streamingPrivilegesNetworkCallback)

    @Provides
    fun releaseRunnable(
        mutableState: MutableState,
        networkInteractionsHandler: Handler,
    ): ReleaseRunnable = ReleaseRunnable(mutableState, networkInteractionsHandler)

    @Provides
    @SingleIn(AppScope::class)
    fun streamingPrivileges(
        networkInteractionsHandler: Handler,
        releaseRunnable: ReleaseRunnable,
        setKeepAliveRunnableFactory: SetKeepAliveRunnable.Factory,
        setStreamingPrivilegesListenerRunnableFactory:
            SetStreamingPrivilegesListenerRunnable.Factory, // ktlint-disable max-line-length
        // parameter-wrapping
        acquireRunnableFactory: AcquireRunnable.Factory,
        trueTimeWrapper: TrueTimeWrapper,
        mutableState: MutableState,
    ): StreamingPrivileges =
        StreamingPrivilegesDefault(
            networkInteractionsHandler,
            setKeepAliveRunnableFactory,
            setStreamingPrivilegesListenerRunnableFactory,
            releaseRunnable,
            acquireRunnableFactory,
            trueTimeWrapper,
            mutableState,
        )

    @Provides
    fun onWebSocketFailure(
        networkInteractionsHandler: Handler,
        connectRunnable: ConnectRunnable,
    ): OnWebSocketFailure = OnWebSocketFailure(networkInteractionsHandler, connectRunnable)

    @Provides
    fun onWebSocketMessage(
        networkInteractionsHandler: Handler,
        connectRunnable: ConnectRunnable,
        incomingWebSocketMessageParser: IncomingWebSocketMessageParser,
        streamingPrivilegesEventDispatcher: StreamingPrivilegesEventDispatcher,
    ): OnWebSocketMessage =
        OnWebSocketMessage(
            networkInteractionsHandler,
            connectRunnable,
            incomingWebSocketMessageParser,
            streamingPrivilegesEventDispatcher,
        )

    @Provides
    fun onWebSocketOpen(
        connectedFactory: SocketConnectionState.Connected.Factory,
        streamingPrivilegesEventDispatcher: StreamingPrivilegesEventDispatcher,
    ): OnWebSocketOpen = OnWebSocketOpen(connectedFactory, streamingPrivilegesEventDispatcher)
}
