package com.tidal.sdk.player.events.di

import android.content.Context
import android.net.ConnectivityManager
import com.google.gson.Gson
import com.tidal.sdk.eventproducer.EventSender
import com.tidal.sdk.player.common.UUIDWrapper
import com.tidal.sdk.player.commonandroid.TrueTimeWrapper
import com.tidal.sdk.player.events.ClientSupplier
import com.tidal.sdk.player.events.EventReporter
import com.tidal.sdk.player.events.UserSupplier
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import kotlinx.coroutines.CoroutineScope
import okhttp3.OkHttpClient

@DependencyGraph(
    AppScope::class,
    bindingContainers = [DefaultEventReporterModule::class, EventFactoryModule::class],
)
interface DefaultEventReporterComponent {

    val eventReporter: EventReporter

    @DependencyGraph.Factory
    interface Factory {
        @Suppress("LongParameterList")
        fun create(
            @Provides context: Context,
            @Provides connectivityManager: ConnectivityManager,
            @Provides userSupplier: UserSupplier,
            @Provides clientSupplier: ClientSupplier,
            @Provides okHttpClient: OkHttpClient,
            @Provides gson: Gson,
            @Provides uuidWrapper: UUIDWrapper,
            @Provides trueTimeWrapper: TrueTimeWrapper,
            @Provides eventSender: EventSender,
            @Provides coroutineScope: CoroutineScope,
        ): DefaultEventReporterComponent
    }
}
