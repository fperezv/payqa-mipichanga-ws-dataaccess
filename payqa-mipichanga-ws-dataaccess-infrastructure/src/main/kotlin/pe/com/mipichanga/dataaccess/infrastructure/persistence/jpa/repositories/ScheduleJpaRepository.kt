package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.ScheduleEntity
import java.math.BigInteger
import java.util.*

interface ScheduleJpaRepository : JpaRepository<ScheduleEntity, BigInteger>, ScheduleRepository {

    fun findAllByFieldIdAndDate(fieldId: Int, date: String): List<ScheduleEntity>

    fun findAllByFieldIdAndDateBetween(fieldId: Int, startDate: String, endDate: String): List<ScheduleEntity>

    fun findAllByFieldIdAndLockedAndDateBetween(
        fieldId: Int,
        locked: Boolean,
        startDate: String,
        endDate: String
    ): List<ScheduleEntity>

    fun findAllByFieldIdAndReserveIdNotNullAndStartHourNotIn(fieldId: Int, hours: List<String>): List<ScheduleEntity>

    fun findByFieldIdAndDateAndStartHourAndEndHour(
        fieldId: Int,
        date: String,
        startHour: String,
        endHour: String
    ): Optional<ScheduleEntity>

}