package pe.com.mipichanga.dataaccess.api.rest

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityAccepted
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityNoContent
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import pe.com.mipichanga.dataaccess.api.facade.FieldFacade
import pe.com.mipichanga.dataaccess.domain.models.FieldModel
import pe.com.mipichanga.dataaccess.domain.models.SubDivisionModel
import pe.com.mipichanga.dataaccess.domain.rr.request.field.FieldAvailableRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.field.FieldRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.field.FieldUpdateRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.field.SubDivisionRequest

@RestController
@RequestMapping("/api-field")
open class FieldController(
    private val fieldFacade: FieldFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(FieldController::class.java.simpleName)
    }

    @PostMapping("/paginate")
    fun paginate(
        @RequestBody request: PaginateRequest<FieldModel>
    ): ResponseEntity<Page<FieldModel>> {
        log.info("Method paginate in FieldController. [request=$request]")
        val page = fieldFacade.paginate(request)
        log.info("Method paginate in FieldController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @PostMapping("/available")
    fun listAvailable(@RequestBody request: FieldAvailableRequest): ResponseEntity<Data<FieldModel>> {
        log.info("[listAvailable] init. [request=$request]")
        val data = fieldFacade.listAvailable(request)
        log.info("[listAvailable] end. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/available/{date}")
    fun listAvailable(@PathVariable date: String): ResponseEntity<Data<FieldModel>> {
        log.info("[listAvailable] init. [date=$date]")
        val data = fieldFacade.listAvailable(date)
        log.info("[listAvailable] end. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/location/{location-id}")
    fun listByLocation(
        @PathVariable("location-id") locationId: Int,
        @RequestParam("only-active", required = false) onlyActive: Boolean?
    ): ResponseEntity<Data<FieldModel>> {
        log.info("[listByLocation] init. [locationId=$locationId, onlyActive=$onlyActive]")
        val data = fieldFacade.listByLocation(locationId, onlyActive ?: true)
        log.info("[listByLocation] end. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/{id}/sub-division/available")
    fun listSubDivisionAvailable(
        @PathVariable id: Int,
        request: FieldAvailableRequest
    ): ResponseEntity<Data<FieldModel>> {
        log.info("[listSubDivisionAvailable] init. [id=$id, request=$request]")
        val data = fieldFacade.listSubDivisionAvailable(id, request)
        log.info("[listSubDivisionAvailable] end. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/favorite/{customer-id}")
    fun listFavoriteByCustomer(@PathVariable("customer-id") customerId: Int): ResponseEntity<Data<FieldModel>> {
        log.info("Method listFavorite in FieldController. [customerId=$customerId]")
        val data = fieldFacade.listFavoriteByCustomer(customerId)
        log.info("Method listFavorite in FieldController. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/{id}")
    fun findById(
        @PathVariable id: Int
    ): ResponseEntity<FieldModel> {
        log.info("Method findById in FieldController. [id=$id]")
        val district = fieldFacade.findById(id)
        log.info("Method findById in FieldController. [response=$district]")
        return ResponseEntity.ok(district)
    }

    @GetMapping("/{id}/customer/{customer-id}")
    fun findById(
        @PathVariable id: Int,
        @PathVariable("customer-id") customerId: Int
    ): ResponseEntity<FieldModel> {
        log.info("Method findById in FieldController. [id=$id, customerId=$customerId]")
        val district = fieldFacade.findById(id, customerId)
        log.info("Method findById in FieldController. [response=$district]")
        return ResponseEntity.ok(district)
    }

    @GetMapping("/{id}/availability")
    fun availability(
        @PathVariable id: Int,
        @RequestParam("hours") hours: Array<Int>
    ): ResponseEntity<FieldModel> {
        log.info("[availability] init. [id=$id, hours=$hours]")
        val available = fieldFacade.availability(id, hours)
        log.info("[availability] end. [response=$available]")
        return ResponseEntity.ok(available)
    }

    @PostMapping
    fun register(
        @RequestBody request: FieldRegisterRequest
    ): ResponseEntity<FieldModel> {
        log.info("Method register in FieldController. [request=$request]")
        val field = fieldFacade.register(request)
        log.info("Method register in FieldController. [response=$field]")
        return ResponseEntity.ok(field)
    }

    @PostMapping("/{id}/sub-division")
    fun registerSubDivision(
        @PathVariable id: Int,
        @RequestBody request: SubDivisionRequest
    ): ResponseEntity<SubDivisionModel> {
        request.fieldId = id
        log.info("[registerSubDivision] init. [request=$request]")
        val subDivision = fieldFacade.registerSubDivision(request)
        log.info("[registerSubDivision] end. [response=$subDivision]")
        return ResponseEntity.ok(subDivision)
    }

    @PostMapping("/{id}/delete")
    fun enqueueDelete(
        @PathVariable id: Int
    ): ResponseEntity<Void> =
        id.let {
            log.info("[enqueueDelete] init. [id=$id]")
            fieldFacade.enqueueDelete(it)
            log.info("[enqueueDelete] end. [OK]")
            ResponseEntity.accepted().build()
        }

    @PutMapping
    fun update(
        @RequestBody request: FieldUpdateRequest
    ): ResponseEntity<FieldModel> {
        log.info("Method update in FieldController. [request=$request]")
        val page = fieldFacade.update(request)
        log.info("Method update in FieldController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @DeleteMapping("/{id}")
    fun delete(
        @PathVariable id: Int
    ): ResponseEntityNoContent =
        id.let {
            log.info("Method delete in FieldController. [id=$id]")
            fieldFacade.delete(it)
            log.info("Method delete in FieldController. [OK]")
            return ResponseEntityNoContent.build()
        }

}