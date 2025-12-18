package pe.com.mipichanga.dataaccess.service

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.DistrictModel

interface DistrictService {

    fun paginate(request: PaginateRequest<DistrictModel>): Page<DistrictModel>

    fun listAll(): Data<DistrictModel>

    fun findById(id: Int): DistrictModel

    fun register(district: DistrictModel): DistrictModel

    fun update(district: DistrictModel): DistrictModel

    fun delete(id: Int)

}