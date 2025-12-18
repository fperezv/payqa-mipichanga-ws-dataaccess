package pe.com.mipichanga.dataaccess.service

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.LocationModel

interface LocationService {

    fun paginate(request: PaginateRequest<LocationModel>): Page<LocationModel>

    fun listAll(showEmpty: Boolean, createUserId: Int?): Data<LocationModel>

    fun findById(id: Int): LocationModel

    fun register(location: LocationModel): LocationModel

    fun update(location: LocationModel): LocationModel

    fun delete(id: Int)

}