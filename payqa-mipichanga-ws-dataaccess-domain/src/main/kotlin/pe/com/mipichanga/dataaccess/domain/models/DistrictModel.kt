package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import java.util.*

data class DistrictModel(

    val id: Int = 0,
    val name: String = "",
    val active: Boolean = true,
    val createDate: Date? = null,
    val updateDate: Date? = null

) : Model()