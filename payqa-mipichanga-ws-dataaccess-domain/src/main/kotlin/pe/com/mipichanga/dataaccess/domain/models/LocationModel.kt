package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import java.math.BigDecimal
import java.math.BigInteger
import java.util.*

data class LocationModel(

    val id: Int = 0,
    val name: String = "",
    val district: DistrictModel? = null,
    val address: String? = null,
    val latitude: BigDecimal? = null,
    val longitude: BigDecimal? = null,
    val fields: BigInteger? = null,
    val active: Boolean = true,
    val publicationDate: Date? = null,
    val createUserId: Int? = null,
    val createDate: Date? = null,
    val updateUserId: Int? = null,
    val updateDate: Date? = null

) : Model()