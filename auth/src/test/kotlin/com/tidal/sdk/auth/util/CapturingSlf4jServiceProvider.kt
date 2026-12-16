package com.tidal.sdk.auth.util

import java.util.concurrent.CopyOnWriteArrayList
import org.slf4j.ILoggerFactory
import org.slf4j.IMarkerFactory
import org.slf4j.Marker
import org.slf4j.event.Level
import org.slf4j.helpers.AbstractLogger
import org.slf4j.helpers.BasicMarkerFactory
import org.slf4j.helpers.NOPMDCAdapter
import org.slf4j.spi.MDCAdapter
import org.slf4j.spi.SLF4JServiceProvider

/**
 * Records what the SDK logs through SLF4J so tests can assert on log content. MockK's logger is
 * ignored because it echoes call arguments.
 */
class CapturingSlf4jServiceProvider : SLF4JServiceProvider {

    private val loggerFactory = ILoggerFactory { name -> CapturingLogger(name) }
    private val markerFactory = BasicMarkerFactory()
    private val mdcAdapter = NOPMDCAdapter()

    override fun getLoggerFactory(): ILoggerFactory = loggerFactory

    override fun getMarkerFactory(): IMarkerFactory = markerFactory

    override fun getMDCAdapter(): MDCAdapter = mdcAdapter

    override fun getRequestedApiVersion(): String = "2.0.99"

    override fun initialize() = Unit

    private class CapturingLogger(name: String) : AbstractLogger() {

        init {
            this.name = name
        }

        override fun isTraceEnabled() = true

        override fun isTraceEnabled(marker: Marker?) = true

        override fun isDebugEnabled() = true

        override fun isDebugEnabled(marker: Marker?) = true

        override fun isInfoEnabled() = true

        override fun isInfoEnabled(marker: Marker?) = true

        override fun isWarnEnabled() = true

        override fun isWarnEnabled(marker: Marker?) = true

        override fun isErrorEnabled() = true

        override fun isErrorEnabled(marker: Marker?) = true

        override fun getFullyQualifiedCallerName(): String? = null

        override fun handleNormalizedLoggingCall(
            level: Level,
            marker: Marker?,
            messagePattern: String?,
            arguments: Array<out Any?>?,
            throwable: Throwable?,
        ) {
            if (!name.startsWith("io.mockk")) CapturedLogs.messages += messagePattern.orEmpty()
        }
    }
}

object CapturedLogs {
    val messages = CopyOnWriteArrayList<String>()

    fun clear() = messages.clear()
}
