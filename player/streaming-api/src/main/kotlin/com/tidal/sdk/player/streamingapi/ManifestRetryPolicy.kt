package com.tidal.sdk.player.streamingapi

import com.tidal.sdk.tidalapi.networking.BackoffConfiguration
import com.tidal.sdk.tidalapi.networking.DefaultRetryPolicy
import com.tidal.sdk.tidalapi.networking.RetryPolicy

/**
 * Retry policy for manifest requests. Matches [DefaultRetryPolicy] except for transport failures
 * (DNS, connection), which get a small budget so that playback fails within seconds when the device
 * goes offline instead of waiting out the default budget of more than a minute.
 */
internal class ManifestRetryPolicy(defaults: RetryPolicy = DefaultRetryPolicy()) : RetryPolicy {

    override val httpStatus = defaults.httpStatus

    override val timeout = defaults.timeout

    override val network =
        BackoffConfiguration(
            baseMillis = NETWORK_BASE_MILLIS,
            maxMillis = NETWORK_MAX_MILLIS,
            maxRetries = NETWORK_RETRIES,
        )

    private companion object {
        const val NETWORK_BASE_MILLIS = 500L
        const val NETWORK_MAX_MILLIS = 2_000L
        const val NETWORK_RETRIES = 3
    }
}
