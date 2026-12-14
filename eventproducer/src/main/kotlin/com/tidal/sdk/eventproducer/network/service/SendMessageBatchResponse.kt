package com.tidal.sdk.eventproducer.network.service

import kotlinx.serialization.Serializable
import nl.adaptivity.xmlutil.serialization.XmlElement
import nl.adaptivity.xmlutil.serialization.XmlSerialName

/**
 * Default namespace of SQS query API responses. xmlutil matches elements by namespace and name, so
 * every element must declare it, or it is skipped as unknown.
 */
internal const val SQS_NAMESPACE = "http://queue.amazonaws.com/doc/2012-11-05/"

@Serializable
@XmlSerialName("SendMessageBatchResponse", SQS_NAMESPACE)
internal data class SendMessageBatchResponse(
    @XmlElement(true)
    @XmlSerialName("SendMessageBatchResult", SQS_NAMESPACE)
    val result: SendMessageBatchResult
)

@Serializable
@XmlSerialName("SendMessageBatchResult", SQS_NAMESPACE)
internal data class SendMessageBatchResult(
    @XmlElement(true)
    @XmlSerialName("SendMessageBatchResultEntry", SQS_NAMESPACE)
    val successfullySentEntries: List<SendMessageBatchResultEntry>? = null
)

@Serializable
@XmlSerialName("SendMessageBatchResultEntry", SQS_NAMESPACE)
internal data class SendMessageBatchResultEntry(
    @XmlElement(true) @XmlSerialName("Id", SQS_NAMESPACE) val id: String
)
