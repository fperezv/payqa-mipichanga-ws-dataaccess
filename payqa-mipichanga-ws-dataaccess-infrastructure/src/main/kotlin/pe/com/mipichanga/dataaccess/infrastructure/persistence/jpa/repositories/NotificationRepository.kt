package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.NotificationEntity

interface NotificationRepository {

    fun listByCustomer(customerId: Int): List<NotificationEntity>

    fun enable(id: Int): Int

    fun disable(id: Int): Int

}