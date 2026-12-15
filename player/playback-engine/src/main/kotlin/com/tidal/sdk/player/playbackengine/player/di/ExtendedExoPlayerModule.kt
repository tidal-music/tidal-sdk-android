package com.tidal.sdk.player.playbackengine.player.di

import android.content.Context
import android.os.Handler
import android.os.Looper
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MimeTypes
import androidx.media3.common.PriorityTaskManager
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.LoadControl
import androidx.media3.exoplayer.RenderersFactory
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector
import androidx.media3.exoplayer.trackselection.ExoTrackSelection
import androidx.media3.exoplayer.trackselection.TrackSelector
import androidx.media3.exoplayer.upstream.BandwidthMeter
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter
import com.tidal.sdk.player.playbackengine.mediasource.MediaSourcerer
import com.tidal.sdk.player.playbackengine.model.BufferConfiguration
import com.tidal.sdk.player.playbackengine.player.ExtendedExoPlayer
import com.tidal.sdk.player.playbackengine.player.ExtendedExoPlayerState
import com.tidal.sdk.player.playbackengine.player.ExtendedExoPlayerStateUpdateRunnable
import com.tidal.sdk.player.playbackengine.player.trackselection.TidalTrackSelectionFactory
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import kotlin.time.DurationUnit

@BindingContainer
internal object ExtendedExoPlayerModule {

    @Provides
    fun bandwidthMeter(context: Context): BandwidthMeter =
        DefaultBandwidthMeter.Builder(context).setResetOnNetworkTypeChange(true).build()

    @Provides
    fun trackSelectionFactory(): ExoTrackSelection.Factory =
        TidalTrackSelectionFactory(AdaptiveTrackSelection.Factory())

    @Provides
    fun trackSelector(
        context: Context,
        trackSelectionFactory: ExoTrackSelection.Factory,
    ): TrackSelector =
        DefaultTrackSelector(context, trackSelectionFactory).apply {
            parameters =
                parameters
                    .buildUpon()
                    .setAllowAudioMixedMimeTypeAdaptiveness(true)
                    .setAllowAudioMixedSampleRateAdaptiveness(true)
                    .setAllowAudioMixedChannelCountAdaptiveness(true)
                    // E-AC-3 is only present in manifests when immersive audio was requested, so
                    // it is always preferred.
                    .setPreferredAudioMimeTypes(MimeTypes.AUDIO_E_AC3_JOC, MimeTypes.AUDIO_E_AC3)
                    .build()
        }

    @Provides
    @ExtendedExoPlayerComponent.Scoped
    fun loadControl(bufferConfiguration: BufferConfiguration): LoadControl =
        bufferConfiguration.run {
            DefaultLoadControl.Builder()
                .setBackBuffer(backBufferDuration.toInt(DurationUnit.MILLISECONDS), true)
                .setBufferDurationsMs(
                    minPlaybackBuffer.toInt(DurationUnit.MILLISECONDS),
                    maxPlaybackBuffer.toInt(DurationUnit.MILLISECONDS),
                    bufferForPlayback.toInt(DurationUnit.MILLISECONDS),
                    bufferForPlaybackAfterRebuffer.toInt(DurationUnit.MILLISECONDS),
                )
                .setPrioritizeTimeOverSizeThresholds(true)
                .build()
        }

    @Provides
    @ExtendedExoPlayerComponent.Scoped
    fun priorityTaskManager(): PriorityTaskManager = PriorityTaskManager()

    @Provides
    fun audioAttributes(): AudioAttributes =
        AudioAttributes.Builder()
            .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
            .setUsage(C.USAGE_MEDIA)
            .build()

    @Provides
    @ExtendedExoPlayerComponent.Scoped
    fun exoPlayer(
        context: Context,
        renderersFactory: RenderersFactory,
        trackSelector: TrackSelector,
        loadControl: LoadControl,
        bandwidthMeter: BandwidthMeter,
        looper: Looper,
        priorityTaskManager: PriorityTaskManager,
        audioAttributes: AudioAttributes,
    ): ExoPlayer =
        ExoPlayer.Builder(context, renderersFactory)
            .setTrackSelector(trackSelector)
            .setLoadControl(loadControl)
            .setBandwidthMeter(bandwidthMeter)
            .setLooper(looper)
            .setPriorityTaskManager(priorityTaskManager)
            .setHandleAudioBecomingNoisy(true)
            .setWakeMode(C.WAKE_MODE_NETWORK)
            .setAudioAttributes(audioAttributes, true)
            .build()

    @Provides
    @ExtendedExoPlayerComponent.Scoped
    fun extendedExoPlayerState(): ExtendedExoPlayerState = ExtendedExoPlayerState()

    @Provides
    @ExtendedExoPlayerComponent.Scoped
    fun extendedExoPlayer(
        exoPlayer: ExoPlayer,
        loadControl: LoadControl,
        mediaSourcerer: MediaSourcerer,
        extendedExoPlayerState: ExtendedExoPlayerState,
        stateUpdateRunnable: ExtendedExoPlayerStateUpdateRunnable,
    ): ExtendedExoPlayer =
        ExtendedExoPlayer(
            exoPlayer,
            loadControl,
            mediaSourcerer,
            extendedExoPlayerState,
            stateUpdateRunnable,
        )

    @Provides
    @ExtendedExoPlayerComponent.Scoped
    fun extendedExoPlayerStateUpdateRunnable(
        extendedExoPlayerState: ExtendedExoPlayerState,
        exoPlayer: ExoPlayer,
        handler: Handler,
    ): ExtendedExoPlayerStateUpdateRunnable =
        ExtendedExoPlayerStateUpdateRunnable(extendedExoPlayerState, exoPlayer, handler)
}
