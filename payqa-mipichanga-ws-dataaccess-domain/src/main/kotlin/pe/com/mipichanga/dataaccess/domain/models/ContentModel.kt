package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import java.math.BigInteger
import java.util.*

data class ContentModel(

    var id: BigInteger = BigInteger.ZERO,
    var path: String = "",
    var active: Boolean = false,
    var createDate: Date? = null

) : Model()