package com.tidal.sdk.eventproducer.di

import com.tidal.sdk.eventproducer.network.service.SqsService
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import java.net.URI
import okhttp3.OkHttpClient
import retrofit2.Converter
import retrofit2.Retrofit

@BindingContainer
internal class NetworkModule {

    @Provides
    @SingleIn(AppScope::class)
    fun provideSqsService(
        tlConsumerUri: URI,
        okhttpClient: OkHttpClient,
        xmlConverter: Converter.Factory,
    ): SqsService {
        val retrofit =
            Retrofit.Builder()
                .baseUrl(tlConsumerUri.toURL())
                .client(okhttpClient)
                .addConverterFactory(xmlConverter)
                .build()
        return retrofit.create(SqsService::class.java)
    }
}
