package pe.com.mipichanga.dataaccess.api.facade

import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.dataaccess.domain.models.ScheduleModel
import pe.com.mipichanga.dataaccess.domain.rr.request.schedule.ToggleScheduleRequest
import pe.com.mipichanga.dataaccess.domain.rr.response.schedule.Hours

interface ScheduleFacade {

    fun listByField(fieldId: Int, startDate: Long, endDate: Long, onlyLocked: Boolean): Data<ScheduleModel>

    fun listAvailableHours(date: Long): Hours

    fun listAvailableHoursByField(date: Long, fieldId: Int): Hours

    fun listNotDeletableHoursByField(fieldId: Int, hours: String): Hours

    fun toggle(request: ToggleScheduleRequest): ScheduleModel

}