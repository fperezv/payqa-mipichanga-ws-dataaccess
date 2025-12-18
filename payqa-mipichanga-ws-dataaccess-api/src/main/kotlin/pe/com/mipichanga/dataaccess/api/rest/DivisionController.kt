package pe.com.mipichanga.dataaccess.api.rest

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityNoContent
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import pe.com.mipichanga.dataaccess.api.facade.DivisionFacade
import pe.com.mipichanga.dataaccess.domain.models.DivisionModel
import pe.com.mipichanga.dataaccess.domain.rr.request.division.DivisionRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.division.DivisionUpdateRequest

@RestController
@RequestMapping("/api-division")
open class DivisionController(
    private val divisionFacade: DivisionFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(DivisionController::class.java.simpleName)
    }

    @PostMapping("/paginate")
    fun paginate(
        @RequestBody request: PaginateRequest<DivisionModel>
    ): ResponseEntity<Page<DivisionModel>> {
        log.info("Method paginate in DivisionController. [request=$request]")
        val page = divisionFacade.paginate(request)
        log.info("Method paginate in DivisionController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @GetMapping("/all")
    fun listAll(): ResponseEntity<Data<DivisionModel>> {
        log.info("Method listAll in DivisionController.")
        val data = divisionFacade.listAll()
        log.info("Method listAll in DivisionController. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/{id}")
    fun findById(
        @PathVariable id: Int
    ): ResponseEntity<DivisionModel> {
        log.info("Method findById in DivisionController. [id=$id]")
        val division = divisionFacade.findById(id)
        log.info("Method findById in DivisionController. [response=$division]")
        return ResponseEntity.ok(division)
    }

    @PostMapping
    fun register(
        @RequestBody request: DivisionRegisterRequest
    ): ResponseEntity<DivisionModel> {
        log.info("Method register in DivisionController. [request=$request]")
        val division = divisionFacade.register(request)
        log.info("Method register in DivisionController. [response=$division]")
        return ResponseEntity.ok(division)
    }

    @PutMapping
    fun update(
        @RequestBody request: DivisionUpdateRequest
    ): ResponseEntity<DivisionModel> {
        log.info("Method update in DivisionController. [request=$request]")
        val division = divisionFacade.update(request)
        log.info("Method update in DivisionController. [response=$division]")
        return ResponseEntity.ok(division)
    }

    @DeleteMapping("/{id}")
    fun delete(
        @PathVariable id: Int
    ): ResponseEntityNoContent {
        log.info("Method delete in DivisionController. [id=$id]")
        divisionFacade.delete(id)
        log.info("Method delete in DivisionController. [OK]")
        return ResponseEntityNoContent.build();
    }

}