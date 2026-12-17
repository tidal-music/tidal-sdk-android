package com.tidal.sdk.player.streamingprivileges.di

import android.net.ConnectivityManager
import com.google.gson.Gson
import com.tidal.sdk.player.commonandroid.TrueTimeWrapper
import com.tidal.sdk.player.streamingprivileges.StreamingPrivileges
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import okhttp3.OkHttpClient

@DependencyGraph(AppScope::class, bindingContainers = [StreamingPrivilegesModule::class])
internal interface StreamingPrivilegesComponent {

    val streamingPrivileges: StreamingPrivileges

    @DependencyGraph.Factory
    interface Factory {

        fun create(
            @Provides connectivityManager: ConnectivityManager,
            @Provides okHttpClient: OkHttpClient,
            @Provides gson: Gson,
            @Provides trueTimeWrapper: TrueTimeWrapper,
            @Provides @Named("apiEndpoint") apiEndpoint: String,
        ): StreamingPrivilegesComponent
    }
}
