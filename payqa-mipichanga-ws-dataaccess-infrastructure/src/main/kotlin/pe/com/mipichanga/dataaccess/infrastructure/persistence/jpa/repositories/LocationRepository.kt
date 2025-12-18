package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import org.springframework.data.domain.Pageable
import dev.payqa.scaffolding.apicrud.data.persistence.PageEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.LocationEntity

interface LocationRepository {

    fun paginate(
        pageable: Pageable, order: String?, column: String?, filter: String?
    ): PageEntity<LocationEntity>

    fun paginateByCreateUser(
        pageable: Pageable, order: String?, column: String?, filter: String?, createUserId: Int
    ): PageEntity<LocationEntity>

}