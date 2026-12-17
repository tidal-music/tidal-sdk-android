package com.tidal.sdk.player.events.model

import androidx.annotation.Keep
import com.tidal.sdk.player.common.model.AssetPresentation
import com.tidal.sdk.player.common.model.AudioMode
import com.tidal.sdk.player.common.model.AudioQuality
import com.tidal.sdk.player.common.model.Extras
import com.tidal.sdk.player.common.model.MediaStorage
import com.tidal.sdk.player.common.model.ProductType
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.AssistedInject
import java.util.UUID

@Keep
data class BroadcastPlaybackStatistics
@AssistedInject
constructor(
    @Assisted override val ts: Long,
    @Assisted override val uuid: UUID,
    @Assisted override val user: User,
    @Assisted override val client: Client,
    @Assisted override val payload: Payload,
    @Assisted override val extras: Extras?,
) : PlaybackStatistics<BroadcastPlaybackStatistics.Payload>() {

    @Keep
    data class Payload(
        override val streamingSessionId: String,
        override val idealStartTimestamp: Long,
        override val actualStartTimestamp: Long?,
        override val actualProductId: String,
        override val actualQuality: AudioQuality,
        override val mediaStorage: MediaStorage,
        override val cdm: PlaybackStatistics.Payload.Cdm,
        override val cdmVersion: String?,
        override val stalls: List<PlaybackStatistics.Payload.Stall>,
        override val adaptations: List<PlaybackStatistics.Payload.Adaptation>,
        override val endTimestamp: Long,
        override val endReason: EndReason,
        override val errorMessage: String?,
        override val errorCode: String?,
        override val tags: List<String> = emptyList(),
    ) : PlaybackStatistics.Payload {

        override val actualAudioMode = AudioMode.STEREO
        override val actualAssetPresentation = AssetPresentation.FULL
        override val productType = ProductType.BROADCAST
        override val hasAds = false // TODO Send actual value
        override val actualStreamType = null
    }

    @AssistedFactory
    internal interface Factory {

        @Suppress("LongParameterList")
        fun create(
            ts: Long,
            uuid: UUID,
            user: User,
            client: Client,
            payload: Payload,
            extras: Extras?,
        ): BroadcastPlaybackStatistics
    }
}
