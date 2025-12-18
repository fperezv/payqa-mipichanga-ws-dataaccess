package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.NotificationEntity

interface NotificationJpaRepository : JpaRepository<NotificationEntity, Int>, NotificationRepository {
}