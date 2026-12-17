package com.tidal.sdk.player.streamingapi.di

import assertk.assertThat
import assertk.assertions.isSameInstanceAs
import java.security.KeyStore
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager
import okhttp3.OkHttpClient
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock

internal class StreamingApiModuleTest {

    @Test
    fun manifestClientUsesTheTlsSetupOfThePlayerClient() {
        val trustManager =
            TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm())
                .apply { init(null as KeyStore?) }
                .trustManagers
                .filterIsInstance<X509TrustManager>()
                .first()
        val socketFactory =
            SSLContext.getInstance("TLS")
                .apply { init(null, arrayOf(trustManager), null) }
                .socketFactory
        val playerClient =
            OkHttpClient.Builder().sslSocketFactory(socketFactory, trustManager).build()

        val manifestClient =
            StreamingApiModule.manifestRetrofitProvider(playerClient, cacheDir = null)
                .provideRetrofit("https://openapi.tidal.com/v2/", mock())
                .callFactory() as OkHttpClient

        assertThat(manifestClient.sslSocketFactory).isSameInstanceAs(socketFactory)
        assertThat(manifestClient.x509TrustManager).isSameInstanceAs(trustManager)
    }
}
