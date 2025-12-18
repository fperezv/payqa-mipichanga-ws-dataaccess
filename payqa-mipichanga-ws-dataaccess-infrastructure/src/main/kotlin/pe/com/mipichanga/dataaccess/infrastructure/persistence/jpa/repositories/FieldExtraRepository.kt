package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

interface FieldExtraRepository {

    fun deleteAllByFieldId(fieldId: Int)

}