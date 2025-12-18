package pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra

data class FieldExtraRegisterRequest(
    var fieldId: Int? = null,
    var name: String? = null,
    var description: String? = null,
    var value: String? = null,
    var quantity: Int? = null
) {

    object Fields {
        const val fieldId = "fieldId"
        const val name = "name"
        const val description = "description"
        const val value = "value"
        const val quantity = "quantity"
    }

}