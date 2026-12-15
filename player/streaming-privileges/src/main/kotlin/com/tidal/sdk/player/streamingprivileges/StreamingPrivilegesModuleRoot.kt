package com.tidal.sdk.player.streamingprivileges

import android.net.ConnectivityManager
import com.google.gson.Gson
import com.tidal.sdk.player.commonandroid.TrueTimeWrapper
import com.tidal.sdk.player.streamingprivileges.di.StreamingPrivilegesComponent
import dev.zacsweers.metro.createGraphFactory
import okhttp3.OkHttpClient

class StreamingPrivilegesModuleRoot(
    connectivityManager: ConnectivityManager,
    okHttpClient: OkHttpClient,
    gson: Gson,
    trueTimeWrapper: TrueTimeWrapper,
    apiEndpoint: String,
) {

    val streamingPrivileges =
        componentFactoryF()
            .create(connectivityManager, okHttpClient, gson, trueTimeWrapper, apiEndpoint)
            .streamingPrivileges

    companion object {

        private var componentFactoryF = {
            createGraphFactory<StreamingPrivilegesComponent.Factory>()
        }
    }
}
