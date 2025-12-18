package pe.com.mipichanga.dataaccess.service

import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.dataaccess.domain.models.SubDivisionDetailModel
import pe.com.mipichanga.dataaccess.domain.models.SubDivisionModel

interface SubDivisionService {

    fun listByField(fieldId: Int): Data<SubDivisionModel>

    fun findById(fieldId: Int, code: String): SubDivisionModel

    fun register(subDivision: SubDivisionModel): SubDivisionModel

    fun registerDetail(subDivisionDetail: SubDivisionDetailModel): SubDivisionDetailModel

    fun deleteDetail(detailId: Int)

    fun deleteByField(fieldId: Int)

}