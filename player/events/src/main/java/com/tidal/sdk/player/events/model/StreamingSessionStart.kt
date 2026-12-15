package com.tidal.sdk.player.events.model

import androidx.annotation.Keep
import androidx.annotation.Px
import com.tidal.sdk.player.common.model.Extras
import com.tidal.sdk.player.common.model.ProductType
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.AssistedInject
import java.util.UUID

@Keep
@Suppress("UnusedPrivateMember")
data class StreamingSessionStart
@AssistedInject
constructor(
    @Assisted override val ts: Long,
    @Assisted override val uuid: UUID,
    @Assisted override val user: User,
    @Assisted override val client: Client,
    @Assisted override val payload: DecoratedPayload,
    @Assisted override val extras: Extras?,
) : StreamingMetrics<StreamingSessionStart.DecoratedPayload>(name = "streaming_session_start") {

    data class Payload(
        override val streamingSessionId: String,
        val timestamp: Long,
        val startReason: StartReason,
        val isOfflineModeStart: Boolean,
        val sessionProductType: ProductType,
        val sessionProductId: String,
    ) : StreamingMetrics.Payload {

        val sessionType = SessionType.PLAYBACK
    }

    @Keep
    data class DecoratedPayload
    @AssistedInject
    constructor(
        @Assisted override val streamingSessionId: String,
        @Assisted private val timestamp: Long,
        @Assisted private val isOfflineModeStart: Boolean,
        @Assisted private val startReason: StartReason,
        @Assisted private val hardwarePlatform: String,
        @Assisted private val operatingSystem: String,
        @Assisted private val operatingSystemVersion: String,
        @Assisted @Px private val screenWidth: Int,
        @Assisted @Px private val screenHeight: Int,
        @Assisted private val networkType: NetworkType,
        @Assisted private val mobileNetworkType: String,
        @Assisted private val sessionType: SessionType,
        @Assisted private val sessionProductType: ProductType,
        @Assisted private val sessionProductId: String,
    ) : StreamingMetrics.Payload {

        @AssistedFactory
        internal interface Factory {

            @Suppress("LongParameterList")
            fun create(
                @Assisted streamingSessionId: String,
                timestamp: Long,
                @Assisted isOfflineModeStart: Boolean,
                startReason: StartReason,
                @Assisted hardwarePlatform: String,
                @Assisted operatingSystem: String,
                @Assisted operatingSystemVersion: String,
                @Px @Assisted screenWidth: Int,
                @Px @Assisted screenHeight: Int,
                networkType: NetworkType,
                @Assisted mobileNetworkType: String,
                sessionType: SessionType,
                sessionProductType: ProductType,
                @Assisted sessionProductId: String,
            ): DecoratedPayload
        }
    }

    @Keep
    enum class StartReason {

        EXPLICIT,
        IMPLICIT,
    }

    @Keep
    enum class SessionType {

        PLAYBACK
    }

    @Keep
    enum class NetworkType {

        ETHERNET,
        WIFI,
        MOBILE,
        OTHER,
        NONE,
    }

    @AssistedFactory
    internal interface Factory {

        @Suppress("LongParameterList")
        fun create(
            ts: Long,
            uuid: UUID,
            user: User,
            client: Client,
            payload: DecoratedPayload,
            extras: Extras?,
        ): StreamingSessionStart
    }
}
