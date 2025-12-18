package pe.com.mipichanga.dataaccess.domain.rr.request.field

data class ExtraItemRequest(
    var name: String? = null,
    var value: String? = null,
    var quantity: Int? = null
) {

    object Fields {
        const val name = "extras.name"
        const val value = "extras.value"
        const val quantity = "extras.quantity"
    }

}