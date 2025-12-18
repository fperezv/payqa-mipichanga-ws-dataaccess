package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.impl

import org.springframework.stereotype.Repository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.TutorialRepository
import javax.persistence.EntityManager

@Repository
open class TutorialRepositoryImpl(
    private val manager: EntityManager
) : TutorialRepository {

    override fun reset() {
        manager.createNamedQuery("Tutorial.Reset").executeUpdate()
    }

}