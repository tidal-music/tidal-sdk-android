package com.tidal.sdk.eventproducer.di

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.squareup.moshi.Moshi
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import kotlinx.serialization.ExperimentalSerializationApi
import nl.adaptivity.xmlutil.serialization.UnknownChildHandler
import nl.adaptivity.xmlutil.serialization.XML
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Converter

@BindingContainer
internal class ConvertersModule {

    @OptIn(ExperimentalSerializationApi::class)
    @Provides
    @SingleIn(AppScope::class)
    fun provideXmlConverter(): Converter.Factory {
        val xml = XML {
            autoPolymorphic = false
            // Skip unknown elements during deserialization
            unknownChildHandler = UnknownChildHandler { _, _, _, _, _ -> emptyList() }
        }
        return xml.asConverterFactory("application/xml".toMediaType())
    }

    @Provides @SingleIn(AppScope::class) fun provideMoshi(): Moshi = Moshi.Builder().build()
}
