package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import java.math.BigDecimal
import java.util.*

const val WEB_IMAGE_SIZE = 300
const val MOBILE_IMAGE_SIZE = 70

data class FieldModel(

    val id: Int = 0,
    val location: LocationModel? = null,
    val division: DivisionModel? = null,
    val material: MaterialFieldModel? = null,
    val number: Int? = null,
    val name: String? = null,
    val pricePerHour: BigDecimal? = null,
    var photo: String? = null,
    val nightStartHour: Date? = null,
    val nightPricePerHour: BigDecimal? = null,
    var favorite: Boolean = false,
    var rating: Double = 0.0,
    val mainFieldId: Int? = null,
    val active: Boolean = true,
    val isUpdating: Boolean = true,
    val publicationDate: Date? = null,
    val createUserId: Int? = null,
    val createDate: Date? = null,
    val updateUserId: Int? = null,
    val updateDate: Date? = null,
    var schedule: List<ScheduleModel>? = emptyList(),
    var extras: List<FieldExtraModel>? = emptyList(),
    var subDivisions: List<SubDivisionModel>? = emptyList()

) : Model()