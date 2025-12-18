package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.ContentEntity
import java.math.BigInteger

interface ContentJpaRepository : JpaRepository<ContentEntity, BigInteger>