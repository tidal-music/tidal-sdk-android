package com.tidal.sdk.player.streamingapi

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isGreaterThan
import com.tidal.sdk.tidalapi.networking.DefaultRetryPolicy
import com.tidal.sdk.tidalapi.networking.RetryPolicy
import com.tidal.sdk.tidalapi.networking.TidalApiRetryInterceptor
import java.net.UnknownHostException
import okhttp3.OkHttpClient
import okhttp3.Request
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

internal class ManifestRetryPolicyTest {

    @Test
    fun offlineManifestRequestGivesUpAfterThreeRetriesWithinFourSeconds() {
        val result = runOffline(ManifestRetryPolicy())

        assertThat(result).isEqualTo(OfflineResult(attempts = 4, totalBackoffMillis = 3_500L))
    }

    @Test
    fun defaultPolicyWaitsMoreThanAMinuteBeforeFailingOffline() {
        val result = runOffline(DefaultRetryPolicy())

        assertThat(result.totalBackoffMillis).isGreaterThan(60_000L)
    }

    @Test
    fun httpStatusAndTimeoutBudgetsMatchTheDefaultPolicy() {
        val defaults = DefaultRetryPolicy()
        val policy = ManifestRetryPolicy(defaults)

        assertThat(policy.httpStatus).isEqualTo(defaults.httpStatus)
        assertThat(policy.timeout).isEqualTo(defaults.timeout)
    }

    private fun runOffline(policy: RetryPolicy): OfflineResult {
        var attempts = 0
        var totalBackoffMillis = 0L
        val client =
            OkHttpClient.Builder()
                .addInterceptor(
                    TidalApiRetryInterceptor(
                        policy,
                        random = { 1.0 },
                        sleep = { totalBackoffMillis += it },
                    )
                )
                .addInterceptor {
                    attempts++
                    throw UnknownHostException("offline")
                }
                .build()

        assertThrows<UnknownHostException> {
            client.newCall(Request.Builder().url("https://example.com").build()).execute()
        }
        return OfflineResult(attempts, totalBackoffMillis)
    }

    private data class OfflineResult(val attempts: Int, val totalBackoffMillis: Long)
}
