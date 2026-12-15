package com.tidal.sdk.eventproducer.model

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
internal class EventsConfigProvider(var config: EventsConfig) {
    fun updateBlockedConsentCategories(blockedConsentCategories: Set<ConsentCategory>) {
        config = config.copy(blockedConsentCategories = blockedConsentCategories)
    }
}
