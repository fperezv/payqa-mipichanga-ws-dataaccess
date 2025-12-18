package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.SubDivisionEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.constraints.SubDivisionId

interface SubDivisionJpaRepository : JpaRepository<SubDivisionEntity, SubDivisionId> {

    fun findAllByFieldId(fieldId: Int): List<SubDivisionEntity>

    fun deleteAllByFieldId(fieldId: Int)

}