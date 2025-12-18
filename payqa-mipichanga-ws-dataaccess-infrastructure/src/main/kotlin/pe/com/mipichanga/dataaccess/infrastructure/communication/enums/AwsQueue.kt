package pe.com.mipichanga.dataaccess.infrastructure.communication.enums

enum class AwsQueue(val awsName: String) {

    FIELD("mi-pichanga-field.fifo"),
    SCHEDULE("mi-pichanga-schedule.fifo")

}