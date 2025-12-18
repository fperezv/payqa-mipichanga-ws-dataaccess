package pe.com.mipichanga.dataaccess.domain.models.queue

import com.fasterxml.jackson.databind.ObjectMapper
import pe.com.mipichanga.dataaccess.domain.rr.request.field.ScheduleItemRequest
import software.amazon.awssdk.services.sqs.model.Message
import software.amazon.awssdk.services.sqs.model.MessageAttributeValue
import software.amazon.awssdk.services.sqs.model.MessageSystemAttributeName

open class ScheduleMessage(
    var schedule: List<ScheduleItemRequest> = emptyList(),
    var fieldId: Int? = null,
    var subField: Boolean = false
) {

    fun content(): String = ObjectMapper().writeValueAsString(this)

    fun build(): Message =
        Message.builder()
            .body(content())
            .messageAttributes(
                mutableMapOf(
                    MessageSystemAttributeName.MESSAGE_DEDUPLICATION_ID.toString() to
                            MessageAttributeValue.builder().stringValue(fieldId.toString()).build(),
                    MessageSystemAttributeName.MESSAGE_GROUP_ID.toString() to
                            MessageAttributeValue.builder().stringValue(ScheduleMessage::class.java.name).build()
                )
            )
            .build()

    override fun toString(): String =
        "ScheduleMessage={" +
                "schedule: $schedule, " +
                "fieldId: $fieldId, " +
                "subField: $subField" +
                "}"

}
