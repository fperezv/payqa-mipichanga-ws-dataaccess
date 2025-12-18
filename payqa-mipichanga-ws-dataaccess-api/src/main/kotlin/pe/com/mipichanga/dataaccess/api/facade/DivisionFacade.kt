package pe.com.mipichanga.dataaccess.api.facade

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.DivisionModel
import pe.com.mipichanga.dataaccess.domain.rr.request.division.DivisionRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.division.DivisionUpdateRequest

interface DivisionFacade {

    fun paginate(request: PaginateRequest<DivisionModel>): Page<DivisionModel>

    fun listAll(): Data<DivisionModel>

    fun findById(id: Int): DivisionModel

    fun register(request: DivisionRegisterRequest): DivisionModel

    fun update(request: DivisionUpdateRequest): DivisionModel

    fun delete(id: Int)

}