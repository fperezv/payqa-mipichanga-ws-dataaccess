package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import java.math.BigInteger
import java.util.*

data class ScheduleModel(

    val id: BigInteger = BigInteger.ZERO,
    val field: FieldModel? = null,
    val date: String? = null,
    val startHour: String? = null,
    val endHour: String? = null,
    val locked: Boolean = false,
    val reserveId: BigInteger? = null,
    val divisionsAvailable: Boolean = false,
    val createDate: Date? = null

) : Model()