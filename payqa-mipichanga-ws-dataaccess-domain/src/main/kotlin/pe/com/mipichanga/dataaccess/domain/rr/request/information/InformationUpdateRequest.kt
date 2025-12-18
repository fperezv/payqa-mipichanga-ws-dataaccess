package pe.com.mipichanga.dataaccess.domain.rr.request.information

data class InformationUpdateRequest(
    var code: String? = null,
    var name: String? = null,
    var description: String? = null
) {

    object Fields {
        const val code = "code"
        const val name = "name"
        const val description = "description"
    }

}