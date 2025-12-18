package pe.com.mipichanga.dataaccess.api.facade

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.FieldModel
import pe.com.mipichanga.dataaccess.domain.models.SubDivisionModel
import pe.com.mipichanga.dataaccess.domain.rr.request.field.FieldAvailableRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.field.FieldRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.field.FieldUpdateRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.field.SubDivisionRequest

interface FieldFacade {

    fun paginate(request: PaginateRequest<FieldModel>): Page<FieldModel>

    fun listAvailable(request: FieldAvailableRequest): Data<FieldModel>

    fun listAvailable(date: String): Data<FieldModel>

    fun listByLocation(locationId: Int, onlyActive: Boolean): Data<FieldModel>

    fun listSubDivisionAvailable(id: Int, request: FieldAvailableRequest): Data<FieldModel>

    fun listFavoriteByCustomer(customerId: Int): Data<FieldModel>

    fun findById(id: Int): FieldModel

    fun findById(id: Int, customerId: Int): FieldModel

    fun availability(id: Int, hours: Array<Int>): FieldModel

    fun register(request: FieldRegisterRequest): FieldModel

    fun registerSubDivision(request: SubDivisionRequest): SubDivisionModel

    fun enqueueDelete(id: Int)

    fun update(request: FieldUpdateRequest): FieldModel

    fun delete(id: Int)

}