package pe.com.mipichanga.dataaccess.domain.rr.request.schedule

data class ToggleScheduleRequest(

    var fieldId: Int? = null,
    var date: String? = null,
    var startHour: String? = null,
    var endHour: String? = null

) {

    object Fields {
        const val fieldId = "fieldId"
        const val date = "startDate"
        const val startHour = "startHour"
        const val endHour = "endHour"
    }

}
