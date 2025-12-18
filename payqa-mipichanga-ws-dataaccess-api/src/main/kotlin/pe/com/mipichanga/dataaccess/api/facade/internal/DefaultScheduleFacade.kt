package pe.com.mipichanga.dataaccess.api.facade.internal

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.utils.common.DateUtils
import dev.payqa.scaffolding.utils.common.enums.DateFormat
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import pe.com.mipichanga.dataaccess.api.facade.ScheduleFacade
import pe.com.mipichanga.dataaccess.domain.models.ScheduleModel
import pe.com.mipichanga.dataaccess.domain.rr.request.schedule.ToggleScheduleRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.schedule.assembler.ToggleScheduleRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.response.schedule.Hours
import pe.com.mipichanga.dataaccess.service.ScheduleService
import java.text.SimpleDateFormat
import java.util.*

@Service
open class DefaultScheduleFacade(
    private val scheduleService: ScheduleService
) : ScheduleFacade {

    companion object {
        private val log = LoggerFactory.getLogger(ScheduleFacade::class.java.simpleName)
    }

    override fun listByField(fieldId: Int, startDate: Long, endDate: Long, onlyLocked: Boolean): Data<ScheduleModel> {
        log.info("Method listByField in ScheduleFacade. [fieldId=$fieldId]")

        val parsedStartDate = SimpleDateFormat("yyyyMMddHHmm").parse(startDate.toString())
        val parsedEndDate = SimpleDateFormat("yyyyMMddHHmm").parse(endDate.toString())

        ValidationException.checkTrue(
            DateUtils.get(parsedStartDate, Calendar.MINUTE) == 0,
            "Minute on start date must be 0"
        )
        ValidationException.checkTrue(
            DateUtils.get(parsedStartDate, Calendar.SECOND) == 0,
            "Second on start date must be 0"
        )
        ValidationException.checkTrue(
            DateUtils.get(parsedEndDate, Calendar.MINUTE) == 0,
            "Minute on end date must be 0"
        )
        ValidationException.checkTrue(
            DateUtils.get(parsedEndDate, Calendar.SECOND) == 0,
            "Second on end date must be 0"
        )

        val formattedStartDate = DateUtils.format(parsedStartDate, DateFormat.ENGLISH_DATE)
        val formattedEndDate = DateUtils.format(parsedEndDate, DateFormat.ENGLISH_DATE)

        val data = when (onlyLocked) {
            false -> scheduleService.listByField(fieldId, formattedStartDate, formattedEndDate)
            true -> scheduleService.listLockedByField(fieldId, formattedStartDate, formattedEndDate)
        }

        log.info("Method listByField in ScheduleFacade. [data=$data]")

        return data
    }

    override fun listAvailableHours(date: Long): Hours {
        log.info("Method listAvailableHours in ScheduleFacade. [date=$date]")

        val parsedDate = SimpleDateFormat("yyyyMMddHHmm").parse(date.toString())
        val hours = scheduleService.listAvailableHours(
            DateUtils.format(parsedDate, DateFormat.ENGLISH_DATE),
            DateUtils.format(parsedDate, DateFormat.TIME)
        )

        log.info("Method listAvailableHours in ScheduleFacade. [hours=$hours]")

        return hours
    }

    override fun listAvailableHoursByField(date: Long, fieldId: Int): Hours {
        log.info("Method listAvailableHoursByField in ScheduleFacade. [date=$date, fieldId=$fieldId]")

        val parsedDate = SimpleDateFormat("yyyyMMddHHmm").parse(date.toString())
        val hours = scheduleService.listAvailableHoursByField(
            DateUtils.format(parsedDate, DateFormat.ENGLISH_DATE),
            DateUtils.format(parsedDate, DateFormat.TIME),
            fieldId
        )

        log.info("Method listAvailableHoursByField in ScheduleFacade. [hours=$hours]")

        return hours
    }

    override fun listNotDeletableHoursByField(fieldId: Int, hours: String): Hours {
        log.info("[listNotDeletableHoursByField] init. [fieldId=$fieldId, hours=$hours]")

        val notDeletableHours = scheduleService.listNotDeletableHoursByFieldAndRange(
            fieldId, hours.split(",").toList()
        )

        log.info("[listNotDeletableHoursByField] end. [hours=$notDeletableHours]")

        return notDeletableHours
    }

    @Transactional
    override fun toggle(request: ToggleScheduleRequest): ScheduleModel {
        log.info("Method lock in ScheduleFacade. [request=$request]")

        scheduleService.toggle(
            ToggleScheduleRequestAssembler.toFieldId(request),
            ToggleScheduleRequestAssembler.toDate(request),
            ToggleScheduleRequestAssembler.toStartHour(request),
            ToggleScheduleRequestAssembler.toEndHour(request)
        )

        val schedule = scheduleService.findByKey(
            ToggleScheduleRequestAssembler.toFieldId(request),
            ToggleScheduleRequestAssembler.toDate(request),
            ToggleScheduleRequestAssembler.toStartHour(request),
            ToggleScheduleRequestAssembler.toEndHour(request)
        )

        log.info("Method lock in ScheduleFacade. [schedule=$schedule]")

        return schedule
    }

}