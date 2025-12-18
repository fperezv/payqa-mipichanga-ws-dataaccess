package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.impl

import org.springframework.stereotype.Repository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.FieldExtraRepository
import javax.persistence.EntityManager

@Repository
open class FieldExtraRepositoryImpl(
    private val manager: EntityManager
) : FieldExtraRepository {

    override fun deleteAllByFieldId(fieldId: Int) {
        manager.createNamedQuery("FieldExtra.DeleteByField")
            .setParameter(1, fieldId)
            .executeUpdate()
    }


}