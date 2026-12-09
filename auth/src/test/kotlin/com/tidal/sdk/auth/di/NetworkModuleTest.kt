package com.tidal.sdk.auth.di

import com.tidal.sdk.auth.model.AuthConfig
import okhttp3.CertificatePinner
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NetworkModuleTest {

    @Test
    fun `applies the client customizer after SDK configuration`() {
        val config = AuthConfig(clientId = "client", credentialsKey = "credentials")
        val defaultClient = NetworkModule().provideOkHttpClient(config) {}
        assertTrue(defaultClient.certificatePinner.pins.isNotEmpty())

        val customizedClient =
            NetworkModule().provideOkHttpClient(config) {
                it.certificatePinner(CertificatePinner.DEFAULT)
            }

        assertTrue(customizedClient.certificatePinner.pins.isEmpty())
    }
}
