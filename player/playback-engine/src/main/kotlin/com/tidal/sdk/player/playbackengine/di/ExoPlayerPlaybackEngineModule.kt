package com.tidal.sdk.player.playbackengine.di

import android.content.Context
import android.media.AudioManager
import android.net.ConnectivityManager
import android.os.Handler
import android.os.HandlerThread
import android.os.Looper
import androidx.media3.database.DatabaseProvider
import androidx.media3.database.StandaloneDatabaseProvider
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor
import androidx.media3.datasource.cache.SimpleCache
import androidx.media3.exoplayer.drm.ExoMediaDrm
import androidx.media3.exoplayer.drm.FrameworkMediaDrm
import com.tidal.sdk.player.commonandroid.TrueTimeWrapper
import com.tidal.sdk.player.events.EventReporter
import com.tidal.sdk.player.playbackengine.ExoPlayerPlaybackEngine
import com.tidal.sdk.player.playbackengine.PlaybackContextFactory
import com.tidal.sdk.player.playbackengine.PlaybackEngine
import com.tidal.sdk.player.playbackengine.SingleHandlerPlaybackEngine
import com.tidal.sdk.player.playbackengine.audiomode.AudioModeRepository
import com.tidal.sdk.player.playbackengine.dj.DateParser
import com.tidal.sdk.player.playbackengine.dj.DjSessionManager
import com.tidal.sdk.player.playbackengine.dj.HlsTagsParser
import com.tidal.sdk.player.playbackengine.error.ErrorCodeFactory
import com.tidal.sdk.player.playbackengine.error.ErrorHandler
import com.tidal.sdk.player.playbackengine.mediasource.streamingsession.UndeterminedPlaybackSessionResolver
import com.tidal.sdk.player.playbackengine.mediasource.streamingsession.VersionedCdm
import com.tidal.sdk.player.playbackengine.model.Event
import com.tidal.sdk.player.playbackengine.network.NetworkTransportHelper
import com.tidal.sdk.player.playbackengine.outputdevice.OutputDeviceManager
import com.tidal.sdk.player.playbackengine.player.CacheProvider
import com.tidal.sdk.player.playbackengine.player.ExtendedExoPlayerFactory
import com.tidal.sdk.player.playbackengine.player.PlayerCache
import com.tidal.sdk.player.playbackengine.quality.AudioQualityRepository
import com.tidal.sdk.player.playbackengine.util.SynchronousSurfaceHolder
import com.tidal.sdk.player.playbackengine.volume.LoudnessNormalizer
import com.tidal.sdk.player.playbackengine.volume.VolumeHelper
import com.tidal.sdk.player.streamingprivileges.StreamingPrivileges
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import java.io.File
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow

@BindingContainer
internal object ExoPlayerPlaybackEngineModule {

    @Provides
    @SingleIn(AppScope::class)
    fun looper(): Looper =
        HandlerThread("ExoPlayerPlaybackEngineThread").let {
            it.start()
            it.looper
        }

    @Provides @SingleIn(AppScope::class) fun handler(looper: Looper): Handler = Handler(looper)

    @Provides
    fun audioManager(context: Context): AudioManager =
        context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    @Provides
    @Named("outputDeviceHandler")
    fun outputDeviceHandler(looper: Looper): Handler = Handler(looper)

    @Provides
    @SingleIn(AppScope::class)
    fun outputDeviceManager(
        audioManager: AudioManager,
        @Named("outputDeviceHandler") handler: Handler,
    ): OutputDeviceManager = OutputDeviceManager(audioManager, handler)

    @Provides
    @SingleIn(AppScope::class)
    @Named("internalHandler")
    fun internalHandler(looper: Looper): Handler = Handler(looper)

    @Provides fun playbackContextFactory(): PlaybackContextFactory = PlaybackContextFactory()

    @Provides
    fun networkTransportHelper(connectivityManager: ConnectivityManager): NetworkTransportHelper =
        NetworkTransportHelper(connectivityManager)

    @Provides
    @SingleIn(AppScope::class)
    fun audioQualityRepository(
        networkTransportHelper: NetworkTransportHelper
    ): AudioQualityRepository = AudioQualityRepository(networkTransportHelper)

    @Provides fun loudnessNormalizer(): LoudnessNormalizer = LoudnessNormalizer()

    @Provides
    @SingleIn(AppScope::class)
    fun volumeHelper(loudnessNormalizer: LoudnessNormalizer): VolumeHelper =
        VolumeHelper(loudnessNormalizer)

    @Provides fun errorCodeFactory(): ErrorCodeFactory = ErrorCodeFactory()

    @Provides
    fun errorHandler(errorCodeFactory: ErrorCodeFactory): ErrorHandler =
        ErrorHandler(errorCodeFactory)

    @Provides fun hlsTagsParser(): HlsTagsParser = HlsTagsParser()

    @Provides fun dateParser(): DateParser = DateParser()

    @Provides
    @Named("djSessionHandler")
    fun djSessionHandler(looper: Looper): Handler = Handler(looper)

    @Provides
    @SingleIn(AppScope::class)
    fun djSessionManager(
        hlsTagsParser: HlsTagsParser,
        dateParser: DateParser,
        @Named("djSessionHandler") handler: Handler,
    ): DjSessionManager = DjSessionManager(hlsTagsParser, dateParser, handler)

    @Provides fun exoMediaDrmProvider(): ExoMediaDrm.Provider = FrameworkMediaDrm.DEFAULT_PROVIDER

    @Provides
    fun versionedCdmCalculator(exoMediaDrmProvider: ExoMediaDrm.Provider): VersionedCdm.Calculator =
        VersionedCdm.Calculator(exoMediaDrmProvider)

    @Provides
    fun undeterminedPlaybackSessionResolver(
        versionedCdmCalculator: VersionedCdm.Calculator
    ): UndeterminedPlaybackSessionResolver =
        UndeterminedPlaybackSessionResolver(versionedCdmCalculator)

    @Provides
    @SingleIn(AppScope::class)
    fun audioModeRepository(): AudioModeRepository = AudioModeRepository()

    @Provides
    @SingleIn(AppScope::class)
    fun provideDatabaseProvider(context: Context): DatabaseProvider =
        StandaloneDatabaseProvider(context)

    @Provides
    @SingleIn(AppScope::class)
    fun cache(
        appSpecificCacheDir: File,
        databaseProvider: DatabaseProvider,
        cacheProvider: CacheProvider,
    ): PlayerCache {
        return when (cacheProvider) {
            is CacheProvider.External -> PlayerCache.Provided(cacheProvider.cache)
            is CacheProvider.Internal -> {
                val cacheDir = File(appSpecificCacheDir, CACHE_DIR)
                val cacheEvictor = LeastRecentlyUsedCacheEvictor(cacheProvider.cacheSizeBytes.value)
                PlayerCache.Internal(SimpleCache(cacheDir, cacheEvictor, databaseProvider))
            }
        }
    }

    @Provides
    @SingleIn(AppScope::class)
    fun exoPlayerPlaybackEngine(
        coroutineScope: CoroutineScope,
        extendedExoPlayerFactory: ExtendedExoPlayerFactory,
        @Named("internalHandler") internalHandler: Handler,
        events: MutableSharedFlow<Event>,
        synchronousSurfaceHolderFactory: SynchronousSurfaceHolder.Factory,
        streamingPrivileges: StreamingPrivileges,
        playbackContextFactory: PlaybackContextFactory,
        audioQualityRepository: AudioQualityRepository,
        audioModeRepository: AudioModeRepository,
        volumeHelper: VolumeHelper,
        trueTimeWrapper: TrueTimeWrapper,
        eventReporter: EventReporter,
        errorHandler: ErrorHandler,
        djSessionManager: DjSessionManager,
        undeterminedPlaybackSessionResolver: UndeterminedPlaybackSessionResolver,
        outputDeviceManager: OutputDeviceManager,
        playerCache: PlayerCache,
        @Named("enableCrossfade") enableCrossfade: Boolean,
    ): ExoPlayerPlaybackEngine =
        ExoPlayerPlaybackEngine(
            coroutineScope,
            extendedExoPlayerFactory,
            internalHandler,
            events,
            synchronousSurfaceHolderFactory,
            streamingPrivileges,
            playbackContextFactory,
            audioQualityRepository,
            audioModeRepository,
            volumeHelper,
            trueTimeWrapper,
            eventReporter,
            errorHandler,
            djSessionManager,
            undeterminedPlaybackSessionResolver,
            outputDeviceManager,
            playerCache,
            enableCrossfade,
        )

    @Provides
    fun singleThreadExoPlayerPlaybackEngine(
        handler: Handler,
        delegate: ExoPlayerPlaybackEngine,
    ): PlaybackEngine = SingleHandlerPlaybackEngine(handler, delegate)
}

private const val CACHE_DIR = "exoplayer-cache"
