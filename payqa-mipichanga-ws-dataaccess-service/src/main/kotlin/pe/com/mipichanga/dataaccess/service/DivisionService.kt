package pe.com.mipichanga.dataaccess.service

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.DivisionModel

interface DivisionService {

    fun paginate(request: PaginateRequest<DivisionModel>): Page<DivisionModel>

    fun listAll(): Data<DivisionModel>

    fun findById(id: Int): DivisionModel

    fun register(division: DivisionModel): DivisionModel

    fun update(division: DivisionModel): DivisionModel

    fun delete(id: Int)

}