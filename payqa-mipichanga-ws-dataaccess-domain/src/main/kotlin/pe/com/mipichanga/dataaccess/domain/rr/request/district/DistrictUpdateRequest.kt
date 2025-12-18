package pe.com.mipichanga.dataaccess.domain.rr.request.district

data class DistrictUpdateRequest(
    val id: Int? = null,
    val name: String? = null
) {


    object Fields {
        const val id = "id"
        const val name = "name"
    }

}