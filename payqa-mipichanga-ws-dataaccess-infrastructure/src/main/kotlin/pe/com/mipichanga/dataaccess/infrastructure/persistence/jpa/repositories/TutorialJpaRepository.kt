package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.TutorialEntity
import java.util.*

interface TutorialJpaRepository : JpaRepository<TutorialEntity, Int>, TutorialRepository {

    @Query("Select tt From tutorial tt Order By tt.position")
    fun findAllOrderByPosition(): List<TutorialEntity>

    fun findByPosition(position: Int): Optional<TutorialEntity>

}