package com.tidal.sdk.player.playbackengine.player.di

import android.content.Context
import androidx.media3.common.C
import androidx.media3.datasource.DefaultDataSource
import androidx.media3.datasource.FileDataSource
import androidx.media3.datasource.cache.CacheDataSink
import androidx.media3.datasource.cache.CacheDataSource
import androidx.media3.datasource.cache.CacheKeyFactory
import androidx.media3.datasource.okhttp.OkHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.dash.DashMediaSource
import androidx.media3.exoplayer.dash.manifest.DashManifest
import androidx.media3.exoplayer.dash.manifest.DashManifestParser
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager
import androidx.media3.exoplayer.drm.FrameworkMediaDrm
import androidx.media3.exoplayer.hls.HlsMediaSource
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy
import androidx.media3.exoplayer.upstream.ParsingLoadable
import androidx.media3.extractor.ExtractorsFactory
import com.google.gson.Gson
import com.tidal.sdk.player.common.Configuration
import com.tidal.sdk.player.common.UUIDWrapper
import com.tidal.sdk.player.commonandroid.Base64Codec
import com.tidal.sdk.player.commonandroid.TrueTimeWrapper
import com.tidal.sdk.player.events.EventReporter
import com.tidal.sdk.player.playbackengine.Encryption
import com.tidal.sdk.player.playbackengine.NoRetryLoadErrorHandlingPolicy
import com.tidal.sdk.player.playbackengine.PlayerLoadErrorHandlingPolicy
import com.tidal.sdk.player.playbackengine.StreamingApiRepository
import com.tidal.sdk.player.playbackengine.TidalExtractorsFactory
import com.tidal.sdk.player.playbackengine.audiomode.AudioModeRepository
import com.tidal.sdk.player.playbackengine.bts.DefaultBtsManifestFactory
import com.tidal.sdk.player.playbackengine.cache.DefaultCacheKeyFactory
import com.tidal.sdk.player.playbackengine.dash.DashManifestFactory
import com.tidal.sdk.player.playbackengine.datasource.CacheKeyAesCipherDataSourceFactoryFactory
import com.tidal.sdk.player.playbackengine.datasource.DecryptedHeaderFileDataSourceFactoryFactory
import com.tidal.sdk.player.playbackengine.di.ExoPlayerPlaybackEngineComponent
import com.tidal.sdk.player.playbackengine.drm.DrmSessionManagerFactory
import com.tidal.sdk.player.playbackengine.drm.DrmSessionManagerProviderFactory
import com.tidal.sdk.player.playbackengine.drm.MediaDrmCallbackExceptionFactory
import com.tidal.sdk.player.playbackengine.drm.TidalMediaDrmCallbackFactory
import com.tidal.sdk.player.playbackengine.emu.EmuManifestFactory
import com.tidal.sdk.player.playbackengine.error.ErrorHandler
import com.tidal.sdk.player.playbackengine.mediasource.DashMediaSourceFactoryFactory
import com.tidal.sdk.player.playbackengine.mediasource.MediaSourcerer
import com.tidal.sdk.player.playbackengine.mediasource.PlaybackInfoMediaSourceFactory
import com.tidal.sdk.player.playbackengine.mediasource.PlayerAuthHlsMediaSourceFactory
import com.tidal.sdk.player.playbackengine.mediasource.PlayerDashMediaSourceFactory
import com.tidal.sdk.player.playbackengine.mediasource.PlayerDashOfflineMediaSourceFactory
import com.tidal.sdk.player.playbackengine.mediasource.PlayerDecryptedHeaderProgressiveOfflineMediaSourceFactory
import com.tidal.sdk.player.playbackengine.mediasource.PlayerHlsMediaSourceFactory
import com.tidal.sdk.player.playbackengine.mediasource.PlayerProgressiveMediaSourceFactory
import com.tidal.sdk.player.playbackengine.mediasource.PlayerProgressiveOfflineMediaSourceFactory
import com.tidal.sdk.player.playbackengine.mediasource.ProgressiveMediaSourceFactoryFactory
import com.tidal.sdk.player.playbackengine.mediasource.TidalMediaSourceCreator
import com.tidal.sdk.player.playbackengine.mediasource.loadable.PlaybackInfoLoadableFactory
import com.tidal.sdk.player.playbackengine.mediasource.loadable.PlaybackInfoLoadableLoaderCallbackFactory
import com.tidal.sdk.player.playbackengine.mediasource.streamingsession.StreamingSession
import com.tidal.sdk.player.playbackengine.model.AssetTimeoutConfig
import com.tidal.sdk.player.playbackengine.offline.OfflineDrmHelper
import com.tidal.sdk.player.playbackengine.offline.OfflinePlayDataSourceFactoryHelper
import com.tidal.sdk.player.playbackengine.offline.OfflinePlayDrmDataSourceFactoryHelper
import com.tidal.sdk.player.playbackengine.offline.OfflineStorageProvider
import com.tidal.sdk.player.playbackengine.offline.StorageDataSource
import com.tidal.sdk.player.playbackengine.offline.cache.OfflineCacheProvider
import com.tidal.sdk.player.playbackengine.playbackprivilege.PlaybackPrivilegeProvider
import com.tidal.sdk.player.playbackengine.player.ExtendedExoPlayerState
import com.tidal.sdk.player.playbackengine.player.PlayerCache
import com.tidal.sdk.player.playbackengine.quality.AudioQualityRepository
import com.tidal.sdk.player.playbackengine.quality.VideoQualityRepository
import com.tidal.sdk.player.streamingapi.StreamingApi
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import kotlin.time.toJavaDuration
import kotlinx.coroutines.CoroutineDispatcher
import okhttp3.OkHttpClient

private const val MINIMUM_LOADABLE_RETRY_COUNT = 10

@BindingContainer
internal object MediaSourcererModule {

    @Provides
    @ExtendedExoPlayerComponent.Local
    fun okHttpClient(
        @ExoPlayerPlaybackEngineComponent.Local okHttpClient: OkHttpClient,
        assetTimeoutConfig: AssetTimeoutConfig,
    ): OkHttpClient =
        okHttpClient
            .newBuilder()
            .connectTimeout(assetTimeoutConfig.connectTimeout.toJavaDuration())
            .readTimeout(assetTimeoutConfig.readTimeout.toJavaDuration())
            .writeTimeout(assetTimeoutConfig.writeTimeout.toJavaDuration())
            .build()

    @Provides
    @ExtendedExoPlayerComponent.LocalWithAuth
    fun okHttpClientWithAuth(
        @ExoPlayerPlaybackEngineComponent.LocalWithAuth okHttpClient: OkHttpClient,
        assetTimeoutConfig: AssetTimeoutConfig,
    ): OkHttpClient =
        okHttpClient
            .newBuilder()
            .connectTimeout(assetTimeoutConfig.connectTimeout.toJavaDuration())
            .readTimeout(assetTimeoutConfig.readTimeout.toJavaDuration())
            .writeTimeout(assetTimeoutConfig.writeTimeout.toJavaDuration())
            .build()

    @Provides
    @ExtendedExoPlayerComponent.Local
    fun okHttpDataSourceFactory(
        @ExtendedExoPlayerComponent.Local okHttpClient: OkHttpClient
    ): OkHttpDataSource.Factory {
        return OkHttpDataSource.Factory(okHttpClient)
    }

    @Provides
    @ExtendedExoPlayerComponent.LocalWithAuth
    fun okHttpDataSourceFactoryWithAuth(
        @ExtendedExoPlayerComponent.LocalWithAuth okHttpClient: OkHttpClient
    ): OkHttpDataSource.Factory {
        return OkHttpDataSource.Factory(okHttpClient)
    }

    @Provides fun fileDataSourceFactory(): FileDataSource.Factory = FileDataSource.Factory()

    @Provides fun cacheKeyFactory(): CacheKeyFactory = DefaultCacheKeyFactory()

    @Provides
    fun cacheDataSinkFactory(playerCache: PlayerCache): CacheDataSink.Factory =
        CacheDataSink.Factory().setCache(playerCache.cache)

    @Provides
    fun provideCacheDataSourceFactoryForOnline(
        playerCache: PlayerCache,
        @ExtendedExoPlayerComponent.Local okHttpDataSourceFactory: OkHttpDataSource.Factory,
        fileDataSourceFactory: FileDataSource.Factory,
        cacheKeyFactory: CacheKeyFactory,
        cacheDataSinkFactory: CacheDataSink.Factory,
    ): CacheDataSource.Factory {
        return CacheDataSource.Factory()
            .setCache(playerCache.cache)
            .setCacheKeyFactory(cacheKeyFactory)
            .setUpstreamDataSourceFactory(okHttpDataSourceFactory)
            .setCacheReadDataSourceFactory(fileDataSourceFactory)
            .setCacheWriteDataSinkFactory(cacheDataSinkFactory)
            .setFlags(CacheDataSource.FLAG_IGNORE_CACHE_ON_ERROR)
    }

    @Provides fun extractorsFactory(): ExtractorsFactory = TidalExtractorsFactory()

    @Provides
    fun progressiveMediaSourceFactoryFactory(
        extractorsFactory: ExtractorsFactory,
        loadErrorHandlingPolicy: LoadErrorHandlingPolicy,
    ): ProgressiveMediaSourceFactoryFactory =
        ProgressiveMediaSourceFactoryFactory(extractorsFactory, loadErrorHandlingPolicy)

    @Provides
    @Named("defaultLoadErrorHandlingPolicy")
    fun loadErrorHandlingPolicy(): LoadErrorHandlingPolicy =
        DefaultLoadErrorHandlingPolicy(MINIMUM_LOADABLE_RETRY_COUNT)

    @Provides
    internal fun providePlayerLoadErrorHandlingPolicy(
        @Named("defaultLoadErrorHandlingPolicy") loadErrorHandlingPolicy: LoadErrorHandlingPolicy
    ): LoadErrorHandlingPolicy = PlayerLoadErrorHandlingPolicy(loadErrorHandlingPolicy)

    @Provides
    @Named("noRetryLoadErrorHandlingPolicy")
    fun provideNoRetryLoadErrorHandlingPolicy(
        @Named("defaultLoadErrorHandlingPolicy") loadErrorHandlingPolicy: LoadErrorHandlingPolicy
    ): LoadErrorHandlingPolicy = NoRetryLoadErrorHandlingPolicy(loadErrorHandlingPolicy)

    @Provides
    fun dashMediaSourceFactory(
        cacheDataSourceFactoryForOnline: CacheDataSource.Factory,
        loadErrorHandlingPolicy: LoadErrorHandlingPolicy,
    ): DashMediaSource.Factory {
        return DashMediaSource.Factory(cacheDataSourceFactoryForOnline)
            .setLoadErrorHandlingPolicy(loadErrorHandlingPolicy)
    }

    @Provides
    @ExtendedExoPlayerComponent.Local
    fun hlsMediaSourceFactory(
        @ExtendedExoPlayerComponent.Local okHttpDataSourceFactory: OkHttpDataSource.Factory,
        loadErrorHandlingPolicy: LoadErrorHandlingPolicy,
    ): HlsMediaSource.Factory {
        return HlsMediaSource.Factory(okHttpDataSourceFactory)
            .setLoadErrorHandlingPolicy(loadErrorHandlingPolicy)
    }

    @Provides
    @ExtendedExoPlayerComponent.LocalWithAuth
    fun authHlsMediaSourceFactory(
        context: Context,
        @ExtendedExoPlayerComponent.LocalWithAuth okHttpDataSourceFactory: OkHttpDataSource.Factory,
        loadErrorHandlingPolicy: LoadErrorHandlingPolicy,
    ): HlsMediaSource.Factory {
        return HlsMediaSource.Factory(DefaultDataSource.Factory(context, okHttpDataSourceFactory))
            .setLoadErrorHandlingPolicy(loadErrorHandlingPolicy)
    }

    @Provides
    fun btsManifestFactory(gson: Gson, base64Codec: Base64Codec): DefaultBtsManifestFactory =
        DefaultBtsManifestFactory(gson, base64Codec)

    @Provides fun storageDataSource(): StorageDataSource = StorageDataSource()

    @Provides
    fun storageDataSourceFactory(storageDataSource: StorageDataSource): StorageDataSource.Factory =
        StorageDataSource.Factory(storageDataSource)

    @Provides
    @Named("cacheDataSourceFactoryForOfflinePlay")
    fun cacheDataSourceFactory(
        storageDataSourceFactory: StorageDataSource.Factory,
        cacheKeyFactory: CacheKeyFactory,
    ): CacheDataSource.Factory =
        CacheDataSource.Factory()
            .setCacheKeyFactory(cacheKeyFactory)
            .setUpstreamDataSourceFactory(storageDataSourceFactory)
            .setCacheWriteDataSinkFactory(null)

    @Provides
    fun cacheKeyAesCipherDataSourceFactoryFactory(
        @Named("cacheDataSourceFactoryForOfflinePlay")
        cacheDataSourceFactory: CacheDataSource.Factory,
        cacheKeyFactory: CacheKeyFactory,
        encryption: Encryption?,
    ): CacheKeyAesCipherDataSourceFactoryFactory =
        CacheKeyAesCipherDataSourceFactoryFactory(
            cacheDataSourceFactory,
            cacheKeyFactory,
            encryption,
        )

    @Provides
    fun offlinePlayDataSourceFactoryHelper(
        cacheKeyAesCipherDataSourceFactoryFactory: CacheKeyAesCipherDataSourceFactoryFactory,
        offlineCacheProvider: OfflineCacheProvider?,
    ): OfflinePlayDataSourceFactoryHelper =
        OfflinePlayDataSourceFactoryHelper(
            cacheKeyAesCipherDataSourceFactoryFactory,
            offlineCacheProvider,
        )

    @Provides
    fun offlinePlayDrmDataSourceFactoryHelper(
        @Named("cacheDataSourceFactoryForOfflinePlay")
        cacheDataSourceFactory: CacheDataSource.Factory,
        offlineCacheProvider: OfflineCacheProvider?,
    ): OfflinePlayDrmDataSourceFactoryHelper =
        OfflinePlayDrmDataSourceFactoryHelper(cacheDataSourceFactory, offlineCacheProvider)

    @Provides
    fun offlineStorageProvider(
        offlinePlayDataSourceFactoryHelper: OfflinePlayDataSourceFactoryHelper,
        offlinePlayDrmDataSourceFactoryHelper: OfflinePlayDrmDataSourceFactoryHelper,
    ): OfflineStorageProvider =
        OfflineStorageProvider(
            offlinePlayDataSourceFactoryHelper,
            offlinePlayDrmDataSourceFactoryHelper,
        )

    @Provides
    fun playerProgressiveOfflineMediaSourceFactory(
        progressiveMediaSourceFactoryFactory: ProgressiveMediaSourceFactoryFactory,
        btsManifestFactory: DefaultBtsManifestFactory,
        offlineStorageProvider: OfflineStorageProvider,
    ): PlayerProgressiveOfflineMediaSourceFactory =
        PlayerProgressiveOfflineMediaSourceFactory(
            progressiveMediaSourceFactoryFactory,
            btsManifestFactory,
            offlineStorageProvider,
        )

    @Provides
    fun decryptedHeaderFileDataSourceFactoryFactory(
        upstream: FileDataSource.Factory
    ): DecryptedHeaderFileDataSourceFactoryFactory =
        DecryptedHeaderFileDataSourceFactoryFactory(upstream)

    @Provides
    fun playerDecryptedHeaderProgressiveOfflineMediaSourceFactory(
        progressiveMediaSourceFactoryFactory: ProgressiveMediaSourceFactoryFactory,
        decryptedHeaderFileDataSourceFactoryFactory: DecryptedHeaderFileDataSourceFactoryFactory,
        encryption: Encryption?,
        btsManifestFactory: DefaultBtsManifestFactory,
    ): PlayerDecryptedHeaderProgressiveOfflineMediaSourceFactory =
        PlayerDecryptedHeaderProgressiveOfflineMediaSourceFactory(
            progressiveMediaSourceFactoryFactory,
            decryptedHeaderFileDataSourceFactoryFactory,
            encryption,
            btsManifestFactory,
        )

    @Provides fun dashManifestParser(): ParsingLoadable.Parser<DashManifest> = DashManifestParser()

    @Provides
    fun dashManifestMapper(
        base64Codec: Base64Codec,
        dashManifestParser: ParsingLoadable.Parser<DashManifest>,
    ): DashManifestFactory = DashManifestFactory(base64Codec, dashManifestParser)

    @Provides
    fun playerDashMediaSourceFactory(
        dashMediaSourceFactory: DashMediaSource.Factory,
        dashManifestFactory: DashManifestFactory,
    ): PlayerDashMediaSourceFactory =
        PlayerDashMediaSourceFactory(dashMediaSourceFactory, dashManifestFactory)

    @Provides
    fun dashMediaSourceFactoryFactory(
        loadErrorHandlingPolicy: LoadErrorHandlingPolicy
    ): DashMediaSourceFactoryFactory = DashMediaSourceFactoryFactory(loadErrorHandlingPolicy)

    @Provides
    fun offlineDrmHelper(base64Codec: Base64Codec): OfflineDrmHelper = OfflineDrmHelper(base64Codec)

    @Provides
    fun playerDashOfflineMediaSourceFactory(
        dashMediaSourceFactoryFactory: DashMediaSourceFactoryFactory,
        dashManifestFactory: DashManifestFactory,
        offlineStorageProvider: OfflineStorageProvider,
        offlineDrmHelper: OfflineDrmHelper,
    ): PlayerDashOfflineMediaSourceFactory =
        PlayerDashOfflineMediaSourceFactory(
            dashMediaSourceFactoryFactory,
            dashManifestFactory,
            offlineStorageProvider,
            offlineDrmHelper,
        )

    @Provides
    fun emuManifestFactory(gson: Gson, base64Codec: Base64Codec): EmuManifestFactory =
        EmuManifestFactory(gson, base64Codec)

    @Provides
    fun playerHlsMediaSourceFactory(
        @ExtendedExoPlayerComponent.Local hlsMediaSourceFactory: HlsMediaSource.Factory,
        emuManifestFactory: EmuManifestFactory,
    ): PlayerHlsMediaSourceFactory =
        PlayerHlsMediaSourceFactory(hlsMediaSourceFactory, emuManifestFactory)

    @Provides
    fun playerAuthHlsMediaSourceFactory(
        @ExtendedExoPlayerComponent.LocalWithAuth hlsMediaSourceFactory: HlsMediaSource.Factory
    ): PlayerAuthHlsMediaSourceFactory = PlayerAuthHlsMediaSourceFactory(hlsMediaSourceFactory)

    @Provides
    fun defaultDrmSessionManagerBuilder(
        loadErrorHandlingPolicy: LoadErrorHandlingPolicy
    ): DefaultDrmSessionManager.Builder =
        DefaultDrmSessionManager.Builder()
            .setLoadErrorHandlingPolicy(loadErrorHandlingPolicy)
            .setUseDrmSessionsForClearContent(C.TRACK_TYPE_AUDIO, C.TRACK_TYPE_VIDEO)
            .setPlayClearSamplesWithoutKeys(true)
            .setMultiSession(true)
            .setUuidAndExoMediaDrmProvider(C.WIDEVINE_UUID) { uuid ->
                FrameworkMediaDrm.DEFAULT_PROVIDER.acquireExoMediaDrm(uuid).apply {
                    setPropertyString("securityLevel", "L3")
                }
            }

    @Provides fun videoQualityRepository(): VideoQualityRepository = VideoQualityRepository()

    @Provides
    fun mediaDrmCallbackExceptionFactory(): MediaDrmCallbackExceptionFactory =
        MediaDrmCallbackExceptionFactory()

    @Provides
    fun streamingApiRepository(
        streamingApi: StreamingApi,
        audioQualityRepository: AudioQualityRepository,
        videoQualityRepository: VideoQualityRepository,
        audioModeRepository: AudioModeRepository,
        trueTimeWrapper: TrueTimeWrapper,
        mediaDrmCallbackExceptionFactory: MediaDrmCallbackExceptionFactory,
        eventReporter: EventReporter,
        errorHandler: ErrorHandler,
    ): StreamingApiRepository =
        StreamingApiRepository(
            streamingApi,
            audioQualityRepository,
            videoQualityRepository,
            audioModeRepository,
            trueTimeWrapper,
            mediaDrmCallbackExceptionFactory,
            eventReporter,
            errorHandler,
        )

    @Provides
    fun tidalMediaDrmCallbackFactory(
        streamingApiRepository: StreamingApiRepository,
        @ExtendedExoPlayerComponent.Local okHttpClient: OkHttpClient,
    ): TidalMediaDrmCallbackFactory =
        TidalMediaDrmCallbackFactory(streamingApiRepository, okHttpClient)

    @Provides
    fun drmSessionManagerFactory(
        defaultDrmSessionManagerBuilder: DefaultDrmSessionManager.Builder,
        tidalMediaDrmCallbackFactory: TidalMediaDrmCallbackFactory,
    ): DrmSessionManagerFactory =
        DrmSessionManagerFactory(defaultDrmSessionManagerBuilder, tidalMediaDrmCallbackFactory)

    @Provides
    fun drmSessionManagerProviderFactory(): DrmSessionManagerProviderFactory =
        DrmSessionManagerProviderFactory()

    @Provides
    fun tidalMediaSourceCreator(
        playerProgressiveMediaSourceFactory: PlayerProgressiveMediaSourceFactory,
        playerDashMediaSourceFactory: PlayerDashMediaSourceFactory,
        playerHlsMediaSourceFactory: PlayerHlsMediaSourceFactory,
        playerAuthHlsMediaSourceFactory: PlayerAuthHlsMediaSourceFactory,
        playerDecryptedHeaderProgressiveOfflineMediaSourceFactory:
            PlayerDecryptedHeaderProgressiveOfflineMediaSourceFactory, // ktlint-disable
        // max-line-length
        // parameter-wrapping
        playerProgressiveOfflineMediaSourceFactory: PlayerProgressiveOfflineMediaSourceFactory,
        playerDashOfflineMediaSourceFactory: PlayerDashOfflineMediaSourceFactory,
        drmSessionManagerFactory: DrmSessionManagerFactory,
        drmSessionManagerProviderFactory: DrmSessionManagerProviderFactory,
    ): TidalMediaSourceCreator =
        TidalMediaSourceCreator(
            playerProgressiveMediaSourceFactory,
            playerDashMediaSourceFactory,
            playerHlsMediaSourceFactory,
            playerAuthHlsMediaSourceFactory,
            playerDecryptedHeaderProgressiveOfflineMediaSourceFactory,
            playerProgressiveOfflineMediaSourceFactory,
            playerDashOfflineMediaSourceFactory,
            drmSessionManagerFactory,
            drmSessionManagerProviderFactory,
        )

    @Provides
    fun playbackInfoLoadableFactory(
        streamingApiRepository: StreamingApiRepository,
        coroutineDispatcher: CoroutineDispatcher,
        extendedExoPlayerState: ExtendedExoPlayerState,
        playbackPrivilegeProvider: PlaybackPrivilegeProvider,
    ): PlaybackInfoLoadableFactory =
        PlaybackInfoLoadableFactory(
            streamingApiRepository,
            coroutineDispatcher,
            extendedExoPlayerState,
            playbackPrivilegeProvider,
        )

    @Provides
    fun playbackInfoLoadableLoaderCallbackFactory(
        tidalMediaSourceCreator: TidalMediaSourceCreator
    ): PlaybackInfoLoadableLoaderCallbackFactory =
        PlaybackInfoLoadableLoaderCallbackFactory(tidalMediaSourceCreator)

    @Provides
    fun playbackInfoMediaSourceFactory(
        loadErrorHandlingPolicy: LoadErrorHandlingPolicy,
        @Named("noRetryLoadErrorHandlingPolicy")
        noRetryLoadErrorHandlingPolicy: LoadErrorHandlingPolicy,
        playbackInfoLoadableFactory: PlaybackInfoLoadableFactory,
        playbackInfoLoadableLoaderCallbackFactory: PlaybackInfoLoadableLoaderCallbackFactory,
    ): PlaybackInfoMediaSourceFactory =
        PlaybackInfoMediaSourceFactory(
            loadErrorHandlingPolicy,
            noRetryLoadErrorHandlingPolicy,
            playbackInfoLoadableFactory,
            playbackInfoLoadableLoaderCallbackFactory,
        )

    @Provides
    fun explicitStreamingSessionFactory(
        uuidWrapper: UUIDWrapper,
        configuration: Configuration,
    ): StreamingSession.Factory.Explicit =
        StreamingSession.Factory.Explicit(uuidWrapper, configuration)

    @Provides
    fun explicitStreamingSessionCreator(
        streamingSessionFactoryExplicit: StreamingSession.Factory.Explicit,
        trueTimeWrapper: TrueTimeWrapper,
        eventReporter: EventReporter,
        audioQualityRepository: AudioQualityRepository,
    ): StreamingSession.Creator.Explicit =
        StreamingSession.Creator.Explicit(
            streamingSessionFactoryExplicit,
            trueTimeWrapper,
            eventReporter,
            audioQualityRepository,
        )

    @Provides
    fun implicitStreamingSessionFactory(
        uuidWrapper: UUIDWrapper,
        configuration: Configuration,
    ): StreamingSession.Factory.Implicit =
        StreamingSession.Factory.Implicit(uuidWrapper, configuration)

    @Provides
    fun implicitStreamingSessionCreator(
        streamingSessionFactoryImplicit: StreamingSession.Factory.Implicit,
        trueTimeWrapper: TrueTimeWrapper,
        eventReporter: EventReporter,
        audioQualityRepository: AudioQualityRepository,
    ): StreamingSession.Creator.Implicit =
        StreamingSession.Creator.Implicit(
            streamingSessionFactoryImplicit,
            trueTimeWrapper,
            eventReporter,
            audioQualityRepository,
        )

    @Provides
    @ExtendedExoPlayerComponent.Scoped
    fun mediaSourcerer(
        exoPlayer: ExoPlayer,
        playbackInfoMediaSourceFactory: PlaybackInfoMediaSourceFactory,
        explicitStreamingSessionFactory: StreamingSession.Creator.Explicit,
        implicitStreamingSessionFactory: StreamingSession.Creator.Implicit,
        eventReporter: EventReporter,
        trueTimeWrapper: TrueTimeWrapper,
    ): MediaSourcerer =
        MediaSourcerer(
            exoPlayer,
            playbackInfoMediaSourceFactory,
            explicitStreamingSessionFactory,
            implicitStreamingSessionFactory,
            eventReporter,
            trueTimeWrapper,
        )
}
