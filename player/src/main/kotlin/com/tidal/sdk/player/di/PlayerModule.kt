package com.tidal.sdk.player.di

import android.content.Context
import android.net.ConnectivityManager
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.tidal.sdk.player.common.UUIDWrapper
import com.tidal.sdk.player.common.model.Extra
import com.tidal.sdk.player.commonandroid.Base64Codec
import com.tidal.sdk.player.commonandroid.TrueTimeWrapper
import com.tidal.sdk.player.serialization.ExtrasSerializationAdapter
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides

@BindingContainer
internal object PlayerModule {

    @Provides
    fun connectivityManager(context: Context): ConnectivityManager =
        context.getSystemService(ConnectivityManager::class.java)

    @Provides
    fun gson(): Gson {
        return GsonBuilder()
            .disableHtmlEscaping()
            .registerTypeHierarchyAdapter(Extra::class.java, ExtrasSerializationAdapter())
            .create()
    }

    @Provides fun uuidWrapper(): UUIDWrapper = UUIDWrapper()

    @Provides fun trueTimeWrapper(): TrueTimeWrapper = TrueTimeWrapper()

    @Provides fun base64Codec(): Base64Codec = Base64Codec()
}
