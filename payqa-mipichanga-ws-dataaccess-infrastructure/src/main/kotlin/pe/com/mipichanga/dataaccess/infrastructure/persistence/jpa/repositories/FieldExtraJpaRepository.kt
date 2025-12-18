package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FieldExtraEntity

interface FieldExtraJpaRepository : JpaRepository<FieldExtraEntity, Int>, FieldExtraRepository {

    fun findAllByFieldId(fieldId: Int): List<FieldExtraEntity>

}