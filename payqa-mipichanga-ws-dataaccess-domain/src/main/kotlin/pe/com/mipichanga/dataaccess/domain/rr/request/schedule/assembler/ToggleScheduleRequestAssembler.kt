package pe.com.mipichanga.dataaccess.domain.rr.request.schedule.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.rr.request.schedule.ToggleScheduleRequest

object ToggleScheduleRequestAssembler {

    @JvmStatic
    fun toFieldId(request: ToggleScheduleRequest): Int {
        ValidationException.checkNotNull(request.fieldId, ToggleScheduleRequest.Fields.fieldId)
        return request.fieldId!!
    }

    fun toDate(request: ToggleScheduleRequest): String {
        ValidationException.checkNotNull(request.date, ToggleScheduleRequest.Fields.date)
        return request.date!!
    }

    @JvmStatic
    fun toStartHour(request: ToggleScheduleRequest): String {
        ValidationException.checkNotNull(request.startHour, ToggleScheduleRequest.Fields.startHour)
        return request.startHour!!
    }

    @JvmStatic
    fun toEndHour(request: ToggleScheduleRequest): String {
        ValidationException.checkNotNull(request.endHour, ToggleScheduleRequest.Fields.endHour)
        return request.endHour!!
    }

}