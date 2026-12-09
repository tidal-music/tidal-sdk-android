package com.tidal.sdk.tidalapi.networking

import com.tidal.sdk.auth.CredentialsProvider
import com.tidal.sdk.auth.network.NetworkLogLevel
import com.tidal.sdk.common.d
import com.tidal.sdk.common.logger
import com.tidal.sdk.tidalapi.generated.models.getOneOfSerializer
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import okhttp3.Cache
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory

/**
 * @param[retryPolicy] The [RetryPolicy] driving automatic retry of failed requests. Defaults to
 *   [DefaultRetryPolicy] (the three-category model, retrying reads and mutations that carry an
 *   `Idempotency-Key` header). Pass `null` to disable retry entirely.
 * @param[readTimeoutMillis] The OkHttp read timeout, in milliseconds. Must be positive. Defaults to
 *   [DEFAULT_READ_TIMEOUT_MILLIS] (5s). A read that exceeds it surfaces a `SocketTimeoutException`,
 *   which the retry interceptor classifies as a timeout.
 * @param[logLevel] The [NetworkLogLevel] for request and response logging. Constructors without it
 *   use [NetworkLogLevel.NONE], so nothing is logged unless the consuming app opts in. Nothing is
 *   redacted, so [NetworkLogLevel.HEADERS] and [NetworkLogLevel.BODY] log the access token.
 * @param[okHttpClientCustomizer] Customizes the SDK's configured client before it is built.
 */
class RetrofitProvider(
    private val cacheDir: File? = null,
    private val cacheSize: Long = DEFAULT_CACHE_SIZE,
    private val retryPolicy: RetryPolicy? = DefaultRetryPolicy(),
    private val readTimeoutMillis: Long = DEFAULT_READ_TIMEOUT_MILLIS,
    private val logLevel: NetworkLogLevel,
    private val okHttpClientCustomizer: (OkHttpClient.Builder) -> Unit,
) {

    constructor(
        cacheDir: File? = null,
        cacheSize: Long = DEFAULT_CACHE_SIZE,
        retryPolicy: RetryPolicy? = DefaultRetryPolicy(),
        readTimeoutMillis: Long = DEFAULT_READ_TIMEOUT_MILLIS,
        logLevel: NetworkLogLevel,
    ) : this(cacheDir, cacheSize, retryPolicy, readTimeoutMillis, logLevel, {})

    // Keeps the constructor signatures of 0.3.62 and earlier, so binaries compiled against them
    // still link.
    @JvmOverloads
    constructor(
        cacheDir: File? = null,
        cacheSize: Long = DEFAULT_CACHE_SIZE,
        retryPolicy: RetryPolicy? = DefaultRetryPolicy(),
        readTimeoutMillis: Long = DEFAULT_READ_TIMEOUT_MILLIS,
    ) : this(cacheDir, cacheSize, retryPolicy, readTimeoutMillis, NetworkLogLevel.NONE)

    init {
        require(readTimeoutMillis > 0) {
            "readTimeoutMillis must be positive, was $readTimeoutMillis"
        }
    }

    // Built lazily so the ~100+ generated kotlinx.serialization descriptors are initialized on
    // first request rather than at construction, keeping serializer init off callers' hot paths.
    private val converterFactories: List<Converter.Factory> by lazy {
        val json = createJsonSerializer()
        listOf(
            ScalarsConverterFactory.create(),
            SkipUnknownIncludedConverterFactory(json),
            json.asConverterFactory("application/json".toMediaType()),
        )
    }

    private fun provideOkHttpClient(credentialsProvider: CredentialsProvider): OkHttpClient =
        OkHttpClient.Builder()
            .readTimeout(readTimeoutMillis, TimeUnit.MILLISECONDS)
            .apply { cacheDir?.let { cache(Cache(it, cacheSize)) } }
            .apply { retryPolicy?.let { addInterceptor(TidalApiRetryInterceptor(it)) } }
            .addInterceptor(AuthInterceptor(credentialsProvider))
            .authenticator(DefaultAuthenticator(credentialsProvider))
            .addInterceptor(createLoggingInterceptor(logLevel))
            .apply(okHttpClientCustomizer)
            .build()

    fun provideRetrofit(baseUrl: String, credentialsProvider: CredentialsProvider): Retrofit =
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(provideOkHttpClient(credentialsProvider))
            .apply { converterFactories.forEach { addConverterFactory(it) } }
            .build()

    companion object {
        const val DEFAULT_CACHE_SIZE = 10L * 1024 * 1024 // 10 MB
        const val DEFAULT_READ_TIMEOUT_MILLIS = 5_000L
    }

    private fun createJsonSerializer(): Json {
        val oneOfSerializer = SerializersModule { include(getOneOfSerializer()) }

        return Json {
            classDiscriminator = "type"
            ignoreUnknownKeys = true
            serializersModule = oneOfSerializer
        }
    }
}

internal fun createLoggingInterceptor(
    level: NetworkLogLevel,
    logger: HttpLoggingInterceptor.Logger = HttpLoggingInterceptor.Logger { String.logger.d { it } },
): HttpLoggingInterceptor =
    HttpLoggingInterceptor(logger).apply {
        setLevel(HttpLoggingInterceptor.Level.valueOf(level.name))
    }
