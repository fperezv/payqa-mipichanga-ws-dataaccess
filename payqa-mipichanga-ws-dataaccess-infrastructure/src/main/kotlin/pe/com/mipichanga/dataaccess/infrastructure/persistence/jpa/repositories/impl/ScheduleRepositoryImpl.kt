package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.impl

import org.springframework.stereotype.Repository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.ScheduleRepository
import java.util.*
import javax.persistence.EntityManager

typealias StringList = List<String>

@Suppress("UNCHECKED_CAST")
@Repository
open class ScheduleRepositoryImpl(
    private val manager: EntityManager
) : ScheduleRepository {

    override fun findAllAvailableHours(date: String, hour: String): List<String> =
        manager.createNamedStoredProcedureQuery("Schedule.ListAvailableHours")
            .setParameter("_date", date)
            .setParameter("_hour", hour)
            .resultList as StringList

    override fun findAllAvailableHoursByField(date: String, hour: String, fieldId: Int): List<String> =
        manager.createNamedStoredProcedureQuery("Schedule.ListAvailableHoursByField")
            .setParameter("_date", date)
            .setParameter("_hour", hour)
            .setParameter("_fieldId", fieldId)
            .resultList as StringList

    override fun toggle(fieldId: Int, date: String, startHour: String, endHour: String): Int =
        manager.createNamedStoredProcedureQuery("Schedule.Toggle")
            .setParameter("_fieldId", fieldId)
            .setParameter("_date", date)
            .setParameter("_startHour", startHour)
            .setParameter("_endHour", endHour)
            .executeUpdate()

    override fun deleteAllByFieldId(fieldId: Int) {
        manager.createNamedQuery("Schedule.DeleteByField")
            .setParameter(1, fieldId)
            .executeUpdate()
    }

}