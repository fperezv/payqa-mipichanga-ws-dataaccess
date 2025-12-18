package pe.com.mipichanga.dataaccess.api.facade.internal

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.api.facade.NotificationFacade
import pe.com.mipichanga.dataaccess.domain.models.NotificationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.notification.NotificationRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.notification.NotificationUpdateRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.notification.assembler.NotificationRegisterRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.request.notification.assembler.NotificationUpdateRequestAssembler
import pe.com.mipichanga.dataaccess.service.NotificationService

@Service
open class DefaultNotificationFacade(
    private val notificationService: NotificationService
) : NotificationFacade {

    companion object {
        private val log = LoggerFactory.getLogger(NotificationFacade::class.java.simpleName)
    }

    override fun paginate(request: PaginateRequest<NotificationModel>): Page<NotificationModel> {
        log.info("Method paginate in NotificationFacade. [request=$request]")
        val page = notificationService.paginate(request)
        log.info("Method paginate in NotificationFacade. [page=$page]")
        return page
    }

    override fun findById(id: Int): NotificationModel {
        log.info("Method findById in NotificationFacade. [id=$id]")
        val notification = notificationService.findById(id)
        log.info("Method findById in NotificationFacade. [notification=$notification]")
        return notification
    }

    override fun listByCustomer(customerId: Int): Data<NotificationModel> {
        log.info("Method paginate in NotificationFacade. [customerId=$customerId]")
        val data = notificationService.listByCustomer(customerId)
        log.info("Method paginate in NotificationFacade. [data=$data]")
        return data
    }

    override fun register(request: NotificationRegisterRequest): NotificationModel {
        log.info("Method register in NotificationFacade. [request=$request]")
        val notification = notificationService.register(
            NotificationRegisterRequestAssembler.toModel(request)
        )
        log.info("Method register in NotificationFacade. [information=$notification]")
        return notification
    }

    override fun update(request: NotificationUpdateRequest): NotificationModel {
        log.info("Method update in NotificationFacade. [request=$request]")
        val notification = notificationService.update(
            NotificationUpdateRequestAssembler.toModel(request)
        )
        log.info("Method update in NotificationFacade. [information=$notification]")
        return notification
    }

    override fun delete(id: Int) {
        log.info("Method update in InformationFacade. [id=$id]")
        notificationService.delete(id)
    }

}