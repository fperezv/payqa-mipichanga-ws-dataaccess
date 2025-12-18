package pe.com.mipichanga.dataaccess.api.rest

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityNoContent
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import pe.com.mipichanga.dataaccess.api.facade.LocationFacade
import pe.com.mipichanga.dataaccess.domain.models.LocationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.location.LocationRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.location.LocationUpdateRequest
import java.math.BigDecimal

@RestController
@RequestMapping("/api-location")
open class LocationController(
    private val locationFacade: LocationFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(LocationController::class.java.simpleName)
    }

    @PostMapping("/paginate")
    fun paginate(
        @RequestBody request: PaginateRequest<LocationModel>
    ): ResponseEntity<Page<LocationModel>> {
        log.info("Method paginate in LocationController. [request=$request]")
        val page = locationFacade.paginate(request)
        log.info("Method paginate in LocationController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @GetMapping("/all")
    fun listAll(
        @RequestParam(name = "show-empty", required = false) showEmpty: Boolean?,
        @RequestParam(required = false) createUserId: Int?
    ): ResponseEntity<Data<LocationModel>> {
        log.info("[listAll] init. [showEmpty=$showEmpty, createUserId=$createUserId]")
        val data = locationFacade.listAll(showEmpty ?: true, createUserId)
        log.info("[listAll] end. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/map-location")
    fun listByLocation(
        @RequestParam latitude: BigDecimal,
        @RequestParam longitude: BigDecimal,
        @RequestParam(required = false) ratio: Int?
    ): ResponseEntity<Data<LocationModel>> {
        log.info("[listByLocation] init. [latitude=$latitude, longitude=$longitude, ratio=$ratio]")
        val data = locationFacade.listByLocation(latitude, longitude, ratio)
        log.info("[listByLocation] end. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/{id}")
    fun findById(
        @PathVariable id: Int
    ): ResponseEntity<LocationModel> {
        log.info("Method findById in LocationController. [id=$id]")
        val district = locationFacade.findById(id)
        log.info("Method findById in LocationController. [response=$district]")
        return ResponseEntity.ok(district)
    }

    @PostMapping
    fun register(
        @RequestBody request: LocationRegisterRequest
    ): ResponseEntity<LocationModel> {
        log.info("Method register in LocationController. [request=$request]")
        val page = locationFacade.register(request)
        log.info("Method register in LocationController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @PutMapping
    fun update(
        @RequestBody request: LocationUpdateRequest
    ): ResponseEntity<LocationModel> {
        log.info("Method update in LocationController. [request=$request]")
        val page = locationFacade.update(request)
        log.info("Method update in LocationController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @DeleteMapping("/{id}")
    fun delete(
        @PathVariable id: Int
    ): ResponseEntityNoContent {
        log.info("Method delete in LocationController. [id=$id]")
        locationFacade.delete(id)
        log.info("Method delete in LocationController. [OK]")
        return ResponseEntityNoContent.build();
    }

}