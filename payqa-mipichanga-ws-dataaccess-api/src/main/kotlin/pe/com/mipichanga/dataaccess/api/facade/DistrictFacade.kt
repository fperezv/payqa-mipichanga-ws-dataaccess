package pe.com.mipichanga.dataaccess.api.facade

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.DistrictModel
import pe.com.mipichanga.dataaccess.domain.rr.request.district.DistrictRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.district.DistrictUpdateRequest

interface DistrictFacade {

    fun paginate(request: PaginateRequest<DistrictModel>): Page<DistrictModel>

    fun listAll(): Data<DistrictModel>

    fun findById(id: Int): DistrictModel

    fun register(request: DistrictRegisterRequest): DistrictModel

    fun update(request: DistrictUpdateRequest): DistrictModel

    fun delete(id: Int)

}