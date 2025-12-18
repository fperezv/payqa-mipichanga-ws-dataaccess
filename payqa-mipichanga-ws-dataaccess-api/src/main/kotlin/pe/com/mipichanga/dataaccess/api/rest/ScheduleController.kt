package pe.com.mipichanga.dataaccess.api.rest

import dev.payqa.scaffolding.apicrud.design.models.Data
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import pe.com.mipichanga.dataaccess.api.facade.ScheduleFacade
import pe.com.mipichanga.dataaccess.domain.models.ScheduleModel
import pe.com.mipichanga.dataaccess.domain.rr.request.schedule.ToggleScheduleRequest
import pe.com.mipichanga.dataaccess.domain.rr.response.schedule.Hours

@RestController
@RequestMapping("/api-schedule")
class ScheduleController(
    private val scheduleFacade: ScheduleFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(ScheduleController::class.java.simpleName)
    }

    @GetMapping("/field/{field-id}")
    fun listByField(
        @PathVariable(name = "field-id") fieldId: Int,
        @RequestParam(name = "start-date") startDate: Long,
        @RequestParam(name = "end-date") endDate: Long,
        @RequestParam("onlyLocked", required = false) onlyLocked: Boolean?
    ): ResponseEntity<Data<ScheduleModel>> {
        log.info("Method listByField in ScheduleController. [fieldId=$fieldId, startDate=$startDate, endDate=$endDate, onlyLocked=$onlyLocked]")
        val data = scheduleFacade.listByField(fieldId, startDate, endDate, onlyLocked ?: false)
        log.info("Method listByField in ScheduleController. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/hours/{date}")
    fun listAvailableHours(@PathVariable date: Long): ResponseEntity<Hours> {
        log.info("Method listAvailableHours in ScheduleController. [date=$date]")
        val hours = scheduleFacade.listAvailableHours(date)
        log.info("Method listAvailableHours in ScheduleController. [response=$hours]")
        return ResponseEntity.ok(hours)
    }

    @GetMapping("/hours/{date}/field/{field-id}")
    fun listAvailableHoursByField(
        @PathVariable date: Long,
        @PathVariable("field-id") fieldId: Int
    ): ResponseEntity<Hours> {
        log.info("Method listAvailableHoursByField in ScheduleController. [date=$date]")
        val hours = scheduleFacade.listAvailableHoursByField(date, fieldId)
        log.info("Method listAvailableHoursByField in ScheduleController. [response=$hours]")
        return ResponseEntity.ok(hours)
    }

    @GetMapping("/hours-not-deletable/field/{field-id}")
    fun listNotDeletableHoursByField(
        @PathVariable("field-id") fieldId: Int,
        @RequestParam hours: String
    ): ResponseEntity<Hours> {
        log.info("[listNotDeletableHoursByField] init. [fieldId=$fieldId, hours=$hours]")
        val notDeletableHours = scheduleFacade.listNotDeletableHoursByField(fieldId, hours)
        log.info("[listNotDeletableHoursByField] end. [response=$notDeletableHours]")
        return ResponseEntity.ok(notDeletableHours)
    }

    @PatchMapping("/toggle")
    fun toggle(@RequestBody request: ToggleScheduleRequest): ResponseEntity<ScheduleModel> {
        log.info("Method toggle in ScheduleController. [request=$request]")
        val schedule = scheduleFacade.toggle(request)
        log.info("Method toggle in ScheduleController. [response=$schedule]")
        return ResponseEntity.ok(schedule)
    }

}