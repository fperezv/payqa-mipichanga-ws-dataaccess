package pe.com.mipichanga.dataaccess.api.facade

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.MaterialFieldModel
import pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.MaterialFieldRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.MaterialFieldUpdateRequest

interface MaterialFieldFacade {

    fun paginate(request: PaginateRequest<MaterialFieldModel>): Page<MaterialFieldModel>

    fun listAll(): Data<MaterialFieldModel>

    fun findById(id: Int): MaterialFieldModel

    fun register(request: MaterialFieldRegisterRequest): MaterialFieldModel

    fun update(request: MaterialFieldUpdateRequest): MaterialFieldModel

    fun delete(id: Int)

}