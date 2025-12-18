package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import org.springframework.data.domain.Pageable
import dev.payqa.scaffolding.apicrud.data.persistence.PageEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FieldEntity
import java.math.BigDecimal
import java.util.*

interface FieldRepository {

    fun paginate(
        pageable: Pageable, order: String?, column: String?, filter: String?
    ): PageEntity<FieldEntity>

    fun paginateByDistrict(
        pageable: Pageable, order: String?, column: String?, filter: String?, districtId: Int
    ): PageEntity<FieldEntity>

    fun paginateByCreateUser(
        pageable: Pageable, order: String?, column: String?, filter: String?, createUserId: Int
    ): PageEntity<FieldEntity>

    fun listAvailable(date: Date, startHour: Date): List<FieldEntity>

    fun listFavoriteByCustomer(customerId: Int): List<FieldEntity>

    fun isFavorite(id: Int, customerId: Int): Boolean

    fun isAvailable(id: Int, startDate: Date? = null, endDate: Date? = null, hour: Int): Boolean

    fun updatePhoto(id: Int, photo: String): Int

    fun updateFlag(id: Int, updating: Boolean): Int

}