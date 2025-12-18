package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model

data class SubDivisionModel(

    val code: String = "",
    val fieldId: Int = 0,
    val detail: MutableList<SubDivisionDetailModel> = mutableListOf()

) : Model()