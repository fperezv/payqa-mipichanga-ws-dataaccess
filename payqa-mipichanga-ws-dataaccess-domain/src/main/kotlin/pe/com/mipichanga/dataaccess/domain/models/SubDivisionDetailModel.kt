package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import java.math.BigDecimal

data class SubDivisionDetailModel(

    val id: Int = 0,
    val subDivision: SubDivisionModel? = null,
    val fieldId: Int = 0,
    val division: DivisionModel? = null,
    val percentage: BigDecimal? = null

) : Model()