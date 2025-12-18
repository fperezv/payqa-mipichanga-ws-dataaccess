package pe.com.mipichanga.dataaccess.domain.rr.request.division

data class DivisionRegisterRequest(

    var quantity: Int? = null,
    var name: String? = null,
    var description: String? = null

) {

    object Fields {
        const val quantity = "quantity"
        const val name = "name"
        const val description = "description"
    }

}