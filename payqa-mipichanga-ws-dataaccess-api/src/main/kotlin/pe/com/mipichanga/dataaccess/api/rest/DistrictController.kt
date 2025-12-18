package pe.com.mipichanga.dataaccess.api.rest

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityNoContent
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import pe.com.mipichanga.dataaccess.api.facade.DistrictFacade
import pe.com.mipichanga.dataaccess.domain.models.DistrictModel
import pe.com.mipichanga.dataaccess.domain.rr.request.district.DistrictRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.district.DistrictUpdateRequest

@RestController
@RequestMapping("/api-district")
open class DistrictController(
    private val districtFacade: DistrictFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(DistrictController::class.java.simpleName)
    }

    @PostMapping("/paginate")
    fun paginate(
        @RequestBody request: PaginateRequest<DistrictModel>
    ): ResponseEntity<Page<DistrictModel>> {
        log.info("Method paginate in DistrictController. [request=$request]")
        val page = districtFacade.paginate(request)
        log.info("Method paginate in DistrictController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @GetMapping("/all")
    fun listAll(): ResponseEntity<Data<DistrictModel>> {
        log.info("Method listAll in DistrictController.")
        val data = districtFacade.listAll()
        log.info("Method listAll in DistrictController. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/{id}")
    fun findById(
        @PathVariable id: Int
    ): ResponseEntity<DistrictModel> {
        log.info("Method findById in DistrictController. [id=$id]")
        val district = districtFacade.findById(id)
        log.info("Method findById in DistrictController. [response=$district]")
        return ResponseEntity.ok(district)
    }

    @PostMapping
    fun register(
        @RequestBody request: DistrictRegisterRequest
    ): ResponseEntity<DistrictModel> {
        log.info("Method register in DistrictController. [request=$request]")
        val page = districtFacade.register(request)
        log.info("Method register in DistrictController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @PutMapping
    fun update(
        @RequestBody request: DistrictUpdateRequest
    ): ResponseEntity<DistrictModel> {
        log.info("Method update in DistrictController. [request=$request]")
        val page = districtFacade.update(request)
        log.info("Method update in DistrictController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @DeleteMapping("/{id}")
    fun delete(
        @PathVariable id: Int
    ): ResponseEntityNoContent {
        log.info("Method delete in DistrictController. [id=$id]")
        districtFacade.delete(id)
        log.info("Method delete in DistrictController. [OK]")
        return ResponseEntityNoContent.build();
    }

}
