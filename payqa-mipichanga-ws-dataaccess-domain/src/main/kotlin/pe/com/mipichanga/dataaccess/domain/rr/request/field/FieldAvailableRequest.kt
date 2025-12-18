package pe.com.mipichanga.dataaccess.domain.rr.request.field

data class FieldAvailableRequest(

    var date: String? = null,
    var hours: List<String>? = null

) {

    object Fields {
        const val date = "date"
        const val hours = "hours"
    }

}