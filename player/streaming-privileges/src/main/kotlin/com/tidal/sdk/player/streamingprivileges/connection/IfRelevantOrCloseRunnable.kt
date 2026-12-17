package com.tidal.sdk.player.streamingprivileges.connection

import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.AssistedInject

internal class IfRelevantOrCloseRunnable
@AssistedInject
constructor(
    @Assisted private val connectionMutableState: ConnectionMutableState,
    @Assisted private val block: () -> Unit,
    private val disconnectRunnable: DisconnectRunnable,
) : Runnable {

    override fun run() {
        if (connectionMutableState.isConnectionRelevant) {
            block()
        } else {
            disconnectRunnable.run()
        }
    }

    @AssistedFactory
    interface Factory {

        fun create(
            connectionMutableState: ConnectionMutableState,
            block: () -> Unit,
        ): IfRelevantOrCloseRunnable
    }
}
