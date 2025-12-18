package pe.com.mipichanga.dataaccess.domain.rr.request.field

import java.math.BigDecimal

data class FieldRegisterRequest(
    var locationId: Int? = null,
    var divisionId: Int? = null,
    var materialId: Int? = null,
    var number: Int? = null,
    var name: String? = null,
    var pricePerHour: BigDecimal? = null,
    var photo: String? = null,
    var nightPricePerHour: BigDecimal? = null,
    var nightStartHour: Int? = null,
    var canDivided: Boolean = false,
    var active: Boolean = true,
    var publicationDate: Long? = null,
    var createUserId: Int? = null,
    var schedule: List<ScheduleItemRequest>? = null,
    var extras: List<ExtraItemRequest>? = null
) {

    object Fields {
        const val id = "id"
        const val locationId = "locationId"
        const val divisionId = "divisionId"
        const val materialId = "materialId"
        const val number = "number"
        const val name = "name"
        const val pricePerHour = "pricePerHour"
        const val photo = "photo"
        const val nightPricePerHour = "nightPricePerHour"
        const val nightStartHour = "nightStartHour"
        const val canDivided = "canDivided"
        const val active = "active"
        const val publicationDate = "publicationDate"
        const val createUserId = "createUserId"
        const val schedule = "schedule"
        const val divisionsId = "divisionsId"
    }

}