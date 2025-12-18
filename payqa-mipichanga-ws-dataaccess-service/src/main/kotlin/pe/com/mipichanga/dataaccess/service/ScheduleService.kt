package pe.com.mipichanga.dataaccess.service

import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.dataaccess.domain.models.ScheduleModel
import pe.com.mipichanga.dataaccess.domain.rr.response.schedule.Hours
import java.math.BigInteger

interface ScheduleService {

    fun listByField(fieldId: Int, date: String): Data<ScheduleModel>

    fun listByField(fieldId: Int, startDate: String, endDate: String): Data<ScheduleModel>

    fun listLockedByField(fieldId: Int, startDate: String, endDate: String): Data<ScheduleModel>

    fun listAvailableHours(date: String, hour: String): Hours

    fun listAvailableHoursByField(date: String, hour: String, fieldId: Int): Hours

    fun listNotDeletableHoursByFieldAndRange(fieldId: Int, hours: List<String>): Hours

    fun findByKey(fieldId: Int, date: String, startHour: String, endHour: String): ScheduleModel

    fun register(schedule: ScheduleModel): ScheduleModel

    fun toggle(fieldId: Int, date: String, startHour: String, endHour: String)

    fun deleteByField(fieldId: Int)

    fun delete(id: BigInteger)

}