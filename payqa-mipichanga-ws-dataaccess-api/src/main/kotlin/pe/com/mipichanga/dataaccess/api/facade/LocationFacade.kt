package pe.com.mipichanga.dataaccess.api.facade

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.LocationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.location.LocationRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.location.LocationUpdateRequest
import java.math.BigDecimal

interface LocationFacade {

    fun paginate(request: PaginateRequest<LocationModel>): Page<LocationModel>

    fun listAll(showEmpty: Boolean, createUserId: Int?): Data<LocationModel>

    fun listByLocation(latitude: BigDecimal, longitude: BigDecimal, ratio: Int?): Data<LocationModel>

    fun findById(id: Int): LocationModel

    fun register(request: LocationRegisterRequest): LocationModel

    fun update(request: LocationUpdateRequest): LocationModel

    fun delete(id: Int)

}