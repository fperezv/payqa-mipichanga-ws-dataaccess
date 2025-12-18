package pe.com.mipichanga.dataaccess.domain.rr.request.district

data class DistrictRegisterRequest(
    val name: String? = null
) {

    object Fields {
        const val name = "name"
    }

}