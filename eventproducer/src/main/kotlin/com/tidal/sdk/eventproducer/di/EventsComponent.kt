package com.tidal.sdk.eventproducer.di

import android.content.Context
import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.eventproducer.EventProducer
import com.tidal.sdk.eventproducer.model.EventsConfigProvider
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import java.net.URI
import kotlinx.coroutines.CoroutineScope
import okhttp3.OkHttpClient

@DependencyGraph(
    AppScope::class,
    bindingContainers =
        [
            DatabaseModule::class,
            EventProducerModule::class,
            NetworkModule::class,
            OkHttpModule::class,
            ConvertersModule::class,
            UtilsModule::class,
        ],
)
internal interface EventsComponent {

    fun inject(eventsSender: EventProducer)

    @DependencyGraph.Factory
    interface Factory {
        fun create(
            @Provides context: Context,
            @Provides coroutineScope: CoroutineScope,
            @Provides credentialsProvider: CredentialsProvider,
            @Provides configProvider: EventsConfigProvider,
            @Provides tlConsumerUri: URI,
            @Provides okHttpClientCustomizer: (OkHttpClient.Builder) -> Unit,
        ): EventsComponent
    }
}
