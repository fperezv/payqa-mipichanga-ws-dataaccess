package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.LocationEntity
import java.math.BigInteger

interface LocationJpaRepository : JpaRepository<LocationEntity, Int>, LocationRepository {

    fun findAllByFieldsIsGreaterThan(minimumFieldsCount: BigInteger = BigInteger.ZERO): List<LocationEntity>

    fun findAllByCreateUserId(createUserId: Int): List<LocationEntity>

    fun findAllByCreateUserIdAndFieldsIsGreaterThan(
        createUserId: Int,
        minimumFieldsCount: BigInteger = BigInteger.ZERO
    ): List<LocationEntity>

}