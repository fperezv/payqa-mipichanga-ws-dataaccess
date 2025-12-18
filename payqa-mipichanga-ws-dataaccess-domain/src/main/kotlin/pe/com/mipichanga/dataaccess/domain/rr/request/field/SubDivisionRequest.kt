package pe.com.mipichanga.dataaccess.domain.rr.request.field

data class SubDivisionRequest(

    var code: String,
    var fieldId: Int? = null,
    var divisionIds: List<Int>? = null

) {

    object Fields {
        const val code = "code"
        const val fieldId = "fieldId"
        const val divisionIds = "divisionIds"
    }

}