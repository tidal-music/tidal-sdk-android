package com.tidal.sdk.player.di

import android.net.ConnectivityManager
import com.google.gson.Gson
import com.tidal.sdk.player.commonandroid.TrueTimeWrapper
import com.tidal.sdk.player.streamingprivileges.StreamingPrivileges
import com.tidal.sdk.player.streamingprivileges.StreamingPrivilegesModuleRoot
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import okhttp3.OkHttpClient

@BindingContainer
internal object StreamingPrivilegesModule {

    @Provides
    @SingleIn(AppScope::class)
    fun streamingPrivileges(
        connectivityManager: ConnectivityManager,
        gson: Gson,
        @LocalWithCacheAndAuth okHttpClient: OkHttpClient,
        trueTimeWrapper: TrueTimeWrapper,
        @Named("apiEndpoint") apiEndpoint: String,
    ): StreamingPrivileges =
        StreamingPrivilegesModuleRoot(
                connectivityManager,
                okHttpClient,
                gson,
                trueTimeWrapper,
                apiEndpoint,
            )
            .streamingPrivileges
}
