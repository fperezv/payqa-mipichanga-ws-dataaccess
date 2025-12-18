package pe.com.mipichanga.dataaccess.domain.rr.request.field

data class ScheduleItemRequest(
    var date: Long? = null,
    var startHour: Int? = null,
    var endHour: Int? = null
) {

    object Fields {
        const val date = "schedule.date"
        const val startHour = "schedule.startHour"
        const val endHour = "schedule.endHour"
    }

}