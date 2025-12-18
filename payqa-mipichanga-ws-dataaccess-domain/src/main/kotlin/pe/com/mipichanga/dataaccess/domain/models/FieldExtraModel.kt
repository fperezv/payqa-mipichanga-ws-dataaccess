package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import java.util.*

data class FieldExtraModel(

    val id: Int = 0,
    val fieldId: Int = 0,
    val name: String = "",
    val description: String? = null,
    val value: String? = null,
    val quantity: Int? = null,
    val createDate: Date? = null,
    val updateDate: Date? = null

) : Model()