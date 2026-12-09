package com.tidal.eventproducer.di

import assertk.assertThat
import assertk.assertions.isEqualTo
import com.tidal.eventproducer.fakes.FakeCredentialsProvider
import com.tidal.sdk.eventproducer.auth.DefaultAuthenticator
import com.tidal.sdk.eventproducer.di.OkHttpModule
import java.util.concurrent.TimeUnit
import okhttp3.Interceptor
import okhttp3.logging.HttpLoggingInterceptor
import org.junit.jupiter.api.Test

class OkHttpModuleTest {

    @Test
    fun `applies the client customizer after SDK configuration`() {
        val headerInterceptor = Interceptor { it.proceed(it.request()) }
        val authenticator = DefaultAuthenticator(FakeCredentialsProvider())

        val client =
            OkHttpModule().provideBaseOkHttpClient(
                HttpLoggingInterceptor(),
                headerInterceptor,
                authenticator,
            ) {
                it.callTimeout(42, TimeUnit.SECONDS)
            }

        assertThat(client.callTimeoutMillis).isEqualTo(42_000)
        assertThat(client.interceptors.first()).isEqualTo(headerInterceptor)
        assertThat(client.authenticator).isEqualTo(authenticator)
    }
}
