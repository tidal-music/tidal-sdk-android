package com.tidal.sdk.player.events.di

import com.google.gson.Gson
import com.tidal.sdk.eventproducer.EventSender
import com.tidal.sdk.player.events.DefaultEventReporter
import com.tidal.sdk.player.events.EventReporter
import com.tidal.sdk.player.events.converter.EventFactory
import com.tidal.sdk.player.events.model.Event
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import kotlin.reflect.KClass
import kotlinx.coroutines.CoroutineScope

@BindingContainer
internal object DefaultEventReporterModule {

    @Provides
    fun eventReporter(
        eventFactories: Map<KClass<out Event.Payload>, EventFactory<out Event.Payload>>,
        eventSender: EventSender,
        gson: Gson,
        coroutineScope: CoroutineScope,
    ): EventReporter =
        DefaultEventReporter(
            eventFactories.mapKeys { it.key.java },
            eventSender,
            gson,
            coroutineScope,
        )
}
