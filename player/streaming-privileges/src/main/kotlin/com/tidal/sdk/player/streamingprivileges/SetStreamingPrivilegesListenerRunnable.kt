package com.tidal.sdk.player.streamingprivileges

import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.AssistedInject

internal class SetStreamingPrivilegesListenerRunnable
@AssistedInject
constructor(
    private val mutableState: MutableState,
    @Assisted private val streamingPrivilegesListener: StreamingPrivilegesListener?,
) : Runnable {

    override fun run() {
        mutableState.streamingPrivilegesListener = streamingPrivilegesListener
        mutableState.connectionMutableState?.streamingPrivilegesListener =
            streamingPrivilegesListener
    }

    @AssistedFactory
    interface Factory {

        fun create(
            streamingPrivilegesListener: StreamingPrivilegesListener?
        ): SetStreamingPrivilegesListenerRunnable
    }
}
