package pe.com.mipichanga.dataaccess.api.facade

import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.FieldExtraModel
import pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.FieldExtraRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.FieldExtraUpdateRequest

interface FieldExtraFacade {

    fun paginate(request: PaginateRequest<FieldExtraModel>): Page<FieldExtraModel>

    fun findById(id: Int): FieldExtraModel

    fun register(request: FieldExtraRegisterRequest): FieldExtraModel

    fun update(request: FieldExtraUpdateRequest): FieldExtraModel

    fun delete(id: Int)

}