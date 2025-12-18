package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import java.util.*

data class NotificationModel(

    val id: Int = 0,
    val description: String = "",
    val active: Boolean = false,
    val publicationDate: Date? = null,
    val createDate: Date? = null

) : Model()