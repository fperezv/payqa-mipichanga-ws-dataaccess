package pe.com.mipichanga.dataaccess.service.internal

import org.springframework.stereotype.Repository
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.NotificationModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.NotificationModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.NotificationJpaRepository
import pe.com.mipichanga.dataaccess.service.NotificationService

@Repository
open class DefaultNotificationService(
    private val notificationRepository: NotificationJpaRepository
) : NotificationService {

    override fun paginate(request: PaginateRequest<NotificationModel>): Page<NotificationModel> {
        val page = notificationRepository.findAll(request.forRepository(NotificationModel::class.java))
        return Page.of(
            page.totalElements,
            page.content.map { NotificationModelMapper.inverseMap(it) }
        )
    }

    override fun findById(id: Int): NotificationModel =
        NotificationModelMapper.inverseMap(
            with(notificationRepository.findById(id)) {
                if (!isPresent)
                    throw DataException(DataErrorEnum.NOT_FOUND, "Notification with id $id cannot be found")
                get()
            }
        )

    override fun listByCustomer(customerId: Int): Data<NotificationModel> =
        Data.of(
            NotificationModelMapper.inverseMap(
                notificationRepository.listByCustomer(customerId)
            )
        )

    override fun register(notification: NotificationModel): NotificationModel =
        NotificationModelMapper.inverseMap(
            notificationRepository.saveAndFlush(
                NotificationModelMapper.map(notification)
            )
        )

    override fun update(notification: NotificationModel): NotificationModel =
        NotificationModelMapper.inverseMap(
            notificationRepository.saveAndFlush(
                NotificationModelMapper.map(notification)
            )
        )

    override fun enable(id: Int) {
        if (notificationRepository.enable(id) != 1)
            throw DataException(
                DataErrorEnum.INVALID_OPERATION,
                "Ha ocurrido en la habilitación de la notificación, por favor revise el log"
            )
    }

    override fun disable(id: Int) {
        if (notificationRepository.disable(id) != 1)
            throw DataException(
                DataErrorEnum.INVALID_OPERATION,
                "Ha ocurrido en la inhabilitación de la notificación, por favor revise el log"
            )
    }

    override fun delete(id: Int) {
        notificationRepository.deleteById(id)
    }

}