package pe.com.mipichanga.dataaccess.service

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.NotificationModel

interface NotificationService {

    fun paginate(request: PaginateRequest<NotificationModel>): Page<NotificationModel>

    fun findById(id: Int): NotificationModel

    fun listByCustomer(customerId: Int): Data<NotificationModel>

    fun register(notification: NotificationModel): NotificationModel

    fun update(notification: NotificationModel): NotificationModel

    fun enable(id: Int)

    fun disable(id: Int)

    fun delete(id: Int)

}