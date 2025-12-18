package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FormRelationshipEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.constraints.FormRelationshipId

interface FormRelationshipRepository : JpaRepository<FormRelationshipEntity, FormRelationshipId> {

    fun findAllByType(type: Int): List<FormRelationshipEntity>

}