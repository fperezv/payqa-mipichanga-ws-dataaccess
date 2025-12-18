package pe.com.mipichanga.dataaccess.service

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.MaterialFieldModel

interface MaterialFieldService {

    fun paginate(request: PaginateRequest<MaterialFieldModel>): Page<MaterialFieldModel>

    fun listAll(): Data<MaterialFieldModel>

    fun findById(id: Int): MaterialFieldModel

    fun register(material: MaterialFieldModel): MaterialFieldModel

    fun update(material: MaterialFieldModel): MaterialFieldModel

    fun delete(id: Int)

}