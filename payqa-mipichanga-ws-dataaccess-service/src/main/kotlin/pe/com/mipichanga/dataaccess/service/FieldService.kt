package pe.com.mipichanga.dataaccess.service

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.FieldModel
import java.util.*

interface FieldService {

    fun paginate(request: PaginateRequest<FieldModel>): Page<FieldModel>

    fun listAvailable(date: Date, hour: Int): Data<FieldModel>

    fun listAvailable(date: Date, startHour: Date): Data<FieldModel>

    fun listByLocation(locationId: Int, onlyActive: Boolean): Data<FieldModel>

    fun listSubDivisionAvailable(id: Int, date: Date, hour: Int): Data<FieldModel>

    fun listFavoriteByCustomer(customerId: Int): Data<FieldModel>

    fun existsByLocation(locationId: Int): Boolean

    fun isFavorite(id: Int, customerId: Int): Boolean

    fun isAvailable(id: Int, startDate: Date? = null, endDate: Date? = null, hours: Array<Int>): Boolean

    fun findById(id: Int): FieldModel

    fun register(field: FieldModel): FieldModel

    fun update(field: FieldModel): FieldModel

    fun updatePhoto(id: Int, photo: String)

    fun updateFlag(id: Int, updating: Boolean = true)

    fun delete(id: Int)

}