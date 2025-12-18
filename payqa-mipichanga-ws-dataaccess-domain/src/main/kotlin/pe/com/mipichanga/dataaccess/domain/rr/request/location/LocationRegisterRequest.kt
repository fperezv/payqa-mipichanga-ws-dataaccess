package pe.com.mipichanga.dataaccess.domain.rr.request.location

import java.math.BigDecimal

data class LocationRegisterRequest(
    var name: String? = null,
    var districtId: Int? = null,
    var address: String? = null,
    var latitude: BigDecimal? = null,
    var longitude: BigDecimal? = null,
    var active: Boolean = true,
    var publicationDate: Long? = null,
    var createUserId: Int? = null
) {

    object Fields {
        const val name = "name"
        const val districtId = "districtId"
        const val address = "address"
        const val latitude = "latitude"
        const val longitude = "longitude"
        const val active = "active"
        const val publicationDate = "publicationDate"
        const val createUserId = "createUserId"
    }

}