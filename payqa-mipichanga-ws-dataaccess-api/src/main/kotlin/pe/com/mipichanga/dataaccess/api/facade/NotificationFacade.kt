package pe.com.mipichanga.dataaccess.api.facade

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.NotificationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.notification.NotificationRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.notification.NotificationUpdateRequest

interface NotificationFacade {

    fun paginate(request: PaginateRequest<NotificationModel>): Page<NotificationModel>

    fun findById(id: Int): NotificationModel

    fun listByCustomer(customerId: Int): Data<NotificationModel>

    fun register(request: NotificationRegisterRequest): NotificationModel

    fun update(request: NotificationUpdateRequest): NotificationModel

    fun delete(id: Int)

}