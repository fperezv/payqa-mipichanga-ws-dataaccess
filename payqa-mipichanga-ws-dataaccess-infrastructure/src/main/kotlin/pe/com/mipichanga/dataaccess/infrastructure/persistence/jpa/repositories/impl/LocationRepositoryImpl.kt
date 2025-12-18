package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.impl

import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Repository
import dev.payqa.scaffolding.apicrud.data.persistence.HelpRepository
import dev.payqa.scaffolding.apicrud.data.persistence.PageEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.enums.StoredProcedureParam
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.LocationEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.LocationRepository
import javax.persistence.EntityManager
import javax.xml.stream.Location

typealias LocationList = List<LocationEntity>

@Suppress("UNCHECKED_CAST")
@Repository
open class LocationRepositoryImpl(
    private val manager: EntityManager
) : HelpRepository(), LocationRepository {

    override fun paginate(
        pageable: Pageable,
        order: String?,
        column: String?,
        filter: String?
    ): PageEntity<LocationEntity> {
        val storedProcedureQuery = manager.createNamedStoredProcedureQuery("Location.Paginate")
            .setParameter(StoredProcedureParam.PAGE.key, pageable.pageNumber)
            .setParameter(StoredProcedureParam.SIZE.key, pageable.pageSize)
            .setParameter(StoredProcedureParam.SORT_ORDER.key, order)
            .setParameter(StoredProcedureParam.SORT_COLUMN.key, column)
            .setParameter(StoredProcedureParam.FILTER.key, super.convertForLike(filter))
        return PageEntity(
            items = storedProcedureQuery.resultList as LocationList,
            total = storedProcedureQuery.getOutputParameterValue(StoredProcedureParam.TOTAL.key) as Long,
            page = pageable.pageNumber
        )
    }

    override fun paginateByCreateUser(
        pageable: Pageable,
        order: String?,
        column: String?,
        filter: String?,
        createUserId: Int
    ): PageEntity<LocationEntity> {
        val storedProcedureQuery = manager.createNamedStoredProcedureQuery("Location.PaginateByCreateUser")
            .setParameter(StoredProcedureParam.PAGE.key, pageable.pageNumber)
            .setParameter(StoredProcedureParam.SIZE.key, pageable.pageSize)
            .setParameter(StoredProcedureParam.SORT_ORDER.key, order)
            .setParameter(StoredProcedureParam.SORT_COLUMN.key, column)
            .setParameter(StoredProcedureParam.FILTER.key, super.convertForLike(filter))
            .setParameter(StoredProcedureParam.CREATE_USER_ID.key, createUserId)
        return PageEntity(
            items = storedProcedureQuery.resultList as LocationList,
            total = storedProcedureQuery.getOutputParameterValue(StoredProcedureParam.TOTAL.key) as Long,
            page = pageable.pageNumber
        )
    }

}