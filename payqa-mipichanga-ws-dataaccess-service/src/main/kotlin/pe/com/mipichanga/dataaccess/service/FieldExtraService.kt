package pe.com.mipichanga.dataaccess.service

import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.FieldExtraModel

interface FieldExtraService {

    fun paginate(request: PaginateRequest<FieldExtraModel>): Page<FieldExtraModel>

    fun findById(id: Int): FieldExtraModel

    fun register(fieldExtra: FieldExtraModel): FieldExtraModel

    fun update(fieldExtra: FieldExtraModel): FieldExtraModel

    fun deleteByField(fieldId: Int)

    fun delete(id: Int)

}