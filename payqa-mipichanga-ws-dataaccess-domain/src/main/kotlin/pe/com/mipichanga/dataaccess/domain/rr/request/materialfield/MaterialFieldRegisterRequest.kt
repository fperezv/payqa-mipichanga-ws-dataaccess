package pe.com.mipichanga.dataaccess.domain.rr.request.materialfield

data class MaterialFieldRegisterRequest(
    var name: String? = null,
    var description: String? = null
) {

    object Fields {
        const val name = "name"
        const val description = "description"
    }

}