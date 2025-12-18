package pe.com.mipichanga.dataaccess.domain.rr.request.materialfield

data class MaterialFieldUpdateRequest(
    var id: Int? = null,
    var name: String? = null,
    var description: String? = null
) {

    object Fields {
        const val id = "id"
        const val name = "name"
        const val description = "description"
    }

}