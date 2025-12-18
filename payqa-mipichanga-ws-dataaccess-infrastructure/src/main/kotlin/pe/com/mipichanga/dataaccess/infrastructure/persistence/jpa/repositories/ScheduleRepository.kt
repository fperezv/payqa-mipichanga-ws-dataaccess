package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import java.util.*

interface ScheduleRepository {

    fun findAllAvailableHours(date: String, hour: String): List<String>

    fun findAllAvailableHoursByField(date: String, hour: String, fieldId: Int): List<String>

    fun toggle(fieldId: Int, date: String, startHour: String, endHour: String): Int

    fun deleteAllByFieldId(fieldId: Int)

}