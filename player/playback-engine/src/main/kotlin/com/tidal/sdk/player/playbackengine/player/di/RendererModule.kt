package com.tidal.sdk.player.playbackengine.player.di

import android.content.Context
import androidx.media3.common.audio.AudioProcessor
import androidx.media3.exoplayer.RenderersFactory
import androidx.media3.exoplayer.audio.AudioCapabilities
import androidx.media3.exoplayer.audio.DefaultAudioSink
import androidx.media3.exoplayer.audio.DefaultAudioTrackBufferSizeProvider
import com.tidal.sdk.player.playbackengine.model.BufferConfiguration
import com.tidal.sdk.player.playbackengine.player.renderer.PlayerRenderersFactory
import com.tidal.sdk.player.playbackengine.player.renderer.audio.fallback.FallbackAudioRendererFactory
import com.tidal.sdk.player.playbackengine.player.renderer.video.MediaCodecVideoRendererFactory
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import kotlin.time.DurationUnit

@BindingContainer
internal object RendererModule {

    @Provides
    fun mediaCodecVideoRendererFactory(context: Context): MediaCodecVideoRendererFactory =
        MediaCodecVideoRendererFactory(context)

    @Provides
    fun audioCapabilities(context: Context): AudioCapabilities =
        AudioCapabilities.getCapabilities(context)

    @Provides
    fun defaultAudioTrackBufferSizeProvider(
        bufferConfiguration: BufferConfiguration
    ): DefaultAudioTrackBufferSizeProvider =
        DefaultAudioTrackBufferSizeProvider.Builder()
            .setMinPcmBufferDurationUs(
                bufferConfiguration.audioTrackBuffer.toInt(DurationUnit.MICROSECONDS)
            )
            .setMaxPcmBufferDurationUs(
                bufferConfiguration.audioTrackBuffer.toInt(DurationUnit.MICROSECONDS)
            )
            .build()

    @Provides fun audioProcessors(): Array<AudioProcessor> = emptyArray<AudioProcessor>()

    @Provides
    @ExtendedExoPlayerComponent.Scoped
    fun defaultAudioSink(
        audioCapabilities: AudioCapabilities,
        audioProcessors: Array<AudioProcessor>,
        defaultAudioTrackBufferSizeProvider: DefaultAudioTrackBufferSizeProvider,
        @Named("enableFloatOutput") enableFloatOutput: Boolean,
    ): DefaultAudioSink =
        DefaultAudioSink.Builder()
            .setAudioCapabilities(audioCapabilities)
            .setAudioProcessors(audioProcessors)
            // When on, keeps 24-bit tracks at 24-bit instead of converting them to 16-bit.
            .setEnableFloatOutput(enableFloatOutput)
            .setAudioTrackBufferSizeProvider(defaultAudioTrackBufferSizeProvider)
            .build()

    @Provides
    fun fallbackAudioRendererFactory(
        context: Context,
        defaultAudioSink: DefaultAudioSink,
        @Named("enableDecoderFallback") enableDecoderFallback: Boolean,
    ): FallbackAudioRendererFactory =
        FallbackAudioRendererFactory(context, defaultAudioSink, enableDecoderFallback)

    @Provides
    @Suppress("SpreadOperator")
    fun renderersFactory(
        mediaCodecVideoRendererFactory: MediaCodecVideoRendererFactory,
        fallbackAudioRendererFactory: FallbackAudioRendererFactory,
    ): RenderersFactory =
        PlayerRenderersFactory(mediaCodecVideoRendererFactory, fallbackAudioRendererFactory)
}
