package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.impl

import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Repository
import dev.payqa.scaffolding.apicrud.data.persistence.HelpRepository
import dev.payqa.scaffolding.apicrud.data.persistence.PageEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.enums.StoredProcedureParam
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FieldEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.FieldRepository
import java.math.BigDecimal
import java.math.BigInteger
import java.util.*
import javax.persistence.EntityManager

typealias FieldList = List<FieldEntity>

@Suppress("UNCHECKED_CAST")
@Repository
open class FieldRepositoryImpl(
    private val manager: EntityManager
) : HelpRepository(), FieldRepository {

    override fun paginate(
        pageable: Pageable, order: String?, column: String?, filter: String?
    ): PageEntity<FieldEntity> {
        val storedProcedureQuery = manager.createNamedStoredProcedureQuery("Field.Paginate")
            .setParameter(StoredProcedureParam.PAGE.key, pageable.pageNumber)
            .setParameter(StoredProcedureParam.SIZE.key, pageable.pageSize)
            .setParameter(StoredProcedureParam.SORT_ORDER.key, order)
            .setParameter(StoredProcedureParam.SORT_COLUMN.key, column)
            .setParameter(StoredProcedureParam.FILTER.key, super.convertForLike(filter))
        return PageEntity(
            items = storedProcedureQuery.resultList as FieldList,
            total = storedProcedureQuery.getOutputParameterValue(StoredProcedureParam.TOTAL.key) as Long,
            page = pageable.pageNumber
        )
    }

    override fun paginateByDistrict(
        pageable: Pageable, order: String?, column: String?, filter: String?, districtId: Int
    ): PageEntity<FieldEntity> {
        val storedProcedureQuery = manager.createNamedStoredProcedureQuery("Field.PaginateByDistrict")
            .setParameter(StoredProcedureParam.PAGE.key, pageable.pageNumber)
            .setParameter(StoredProcedureParam.SIZE.key, pageable.pageSize)
            .setParameter(StoredProcedureParam.SORT_ORDER.key, order)
            .setParameter(StoredProcedureParam.SORT_COLUMN.key, column)
            .setParameter(StoredProcedureParam.FILTER.key, super.convertForLike(filter))
            .setParameter(StoredProcedureParam.DISTRICT_ID.key, districtId)
        return PageEntity(
            items = storedProcedureQuery.resultList as FieldList,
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
    ): PageEntity<FieldEntity> {
        val storedProcedureQuery = manager.createNamedStoredProcedureQuery("Field.PaginateByCreateUser")
            .setParameter(StoredProcedureParam.PAGE.key, pageable.pageNumber)
            .setParameter(StoredProcedureParam.SIZE.key, pageable.pageSize)
            .setParameter(StoredProcedureParam.SORT_ORDER.key, order)
            .setParameter(StoredProcedureParam.SORT_COLUMN.key, column)
            .setParameter(StoredProcedureParam.FILTER.key, super.convertForLike(filter))
            .setParameter(StoredProcedureParam.CREATE_USER_ID.key, createUserId)
        return PageEntity(
            items = storedProcedureQuery.resultList as FieldList,
            total = storedProcedureQuery.getOutputParameterValue(StoredProcedureParam.TOTAL.key) as Long,
            page = pageable.pageNumber
        )
    }

    override fun listAvailable(date: Date, startHour: Date): List<FieldEntity> =
        manager.createNamedStoredProcedureQuery("Field.ListAvailable")
            .setParameter(StoredProcedureParam.DATE.key, date)
            .setParameter(StoredProcedureParam.START_HOUR.key, startHour)
            .resultList as FieldList

    override fun listFavoriteByCustomer(customerId: Int): List<FieldEntity> =
        manager.createNamedStoredProcedureQuery("Field.ListFavoriteByCustomer")
            .setParameter(StoredProcedureParam.CUSTOMER_ID.key, customerId)
            .resultList as FieldList

    override fun isFavorite(id: Int, customerId: Int): Boolean =
        (manager.createNamedQuery("Field.IsFavorite")
            .setParameter(1, customerId)
            .setParameter(2, id)
            .singleResult as BigInteger) > BigInteger.ZERO

    override fun isAvailable(id: Int, startDate: Date?, endDate: Date?, hour: Int): Boolean =
        (manager.createNamedQuery("Field.IsAvailable")
            .setParameter(1, id)
            .setParameter(2, startDate)
            .setParameter(3, endDate)
            .setParameter(4, hour)
            .singleResult as BigInteger) == BigInteger.ZERO

    override fun updatePhoto(id: Int, photo: String): Int =
        manager.createNamedQuery("Field.UpdatePhoto")
            .setParameter(1, photo)
            .setParameter(2, id)
            .executeUpdate()

    override fun updateFlag(id: Int, updating: Boolean): Int =
        manager.createNamedQuery("Field.UpdateFlag")
            .setParameter(1, if (updating) 1 else 0)
            .setParameter(2, id)
            .executeUpdate()

}