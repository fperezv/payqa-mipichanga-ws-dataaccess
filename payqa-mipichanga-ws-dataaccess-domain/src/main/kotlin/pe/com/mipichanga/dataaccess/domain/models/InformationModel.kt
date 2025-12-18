package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import java.util.*

data class InformationModel(

    val code: String = "",
    val name: String = "",
    val description: String? = null,
    val createDate: Date? = null

) : Model()