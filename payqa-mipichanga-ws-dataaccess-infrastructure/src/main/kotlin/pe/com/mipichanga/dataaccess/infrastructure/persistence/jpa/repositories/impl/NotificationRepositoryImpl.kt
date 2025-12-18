package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.impl

import org.springframework.stereotype.Repository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.NotificationEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.NotificationRepository
import javax.persistence.EntityManager

typealias NotificationList = List<NotificationEntity>

@Suppress("UNCHECKED_CAST")
@Repository
open class NotificationRepositoryImpl(
    private val manager: EntityManager
) : NotificationRepository {

    override fun listByCustomer(customerId: Int): List<NotificationEntity> =
        manager.createNamedQuery("Notification.ListByCustomer")
            .setParameter(1, customerId)
            .resultList as NotificationList

    override fun enable(id: Int): Int =
        manager.createNamedQuery("Notification.Enable")
            .setParameter(1, id)
            .executeUpdate()

    override fun disable(id: Int): Int =
        manager.createNamedQuery("Notification.Disable")
            .setParameter(1, id)
            .executeUpdate()

}