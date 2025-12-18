package pe.com.mipichanga.dataaccess.domain.rr.request.field

import java.math.BigDecimal

data class FieldUpdateRequest(
    var id: Int? = null,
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
    var active: Boolean? = null,
    var publicationDate: Long? = null,
    var updateUserId: Int? = null,
    var schedule: List<ScheduleItemRequest>? = null,
    var extras: List<ExtraItemRequest>? = null,
    var divisionsId: List<Int>? = null,
    var photoModified: Boolean = false,
    var scheduleModified: Boolean = false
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
        const val publicationDate = "publicationDate"
        const val updateUserId = "updateUserId"
        const val schedule = "schedule"
        const val divisionsId = "divisionsId"
        const val photoModified = "photoModified"
        const val scheduleModified = "scheduleModified"
    }

}