package com.tidal.sdk.eventproducer.di

import com.tidal.sdk.eventproducer.DefaultEventSender
import com.tidal.sdk.eventproducer.EventSender
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Binds

@BindingContainer
internal interface EventProducerModule {

    @Binds fun provideEventSender(defaultEventSender: DefaultEventSender): EventSender
}
