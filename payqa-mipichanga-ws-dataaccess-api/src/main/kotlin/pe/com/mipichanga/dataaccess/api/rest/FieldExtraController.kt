package pe.com.mipichanga.dataaccess.api.rest

import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityNoContent
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import pe.com.mipichanga.dataaccess.api.facade.FieldExtraFacade
import pe.com.mipichanga.dataaccess.domain.models.FieldExtraModel
import pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.FieldExtraRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.FieldExtraUpdateRequest

@RestController
@RequestMapping("/api-field/extra")
open class FieldExtraController(
    private val fieldExtraFacade: FieldExtraFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(FieldExtraController::class.java.simpleName)
    }

    @PostMapping("/paginate")
    fun paginate(
        @RequestBody request: PaginateRequest<FieldExtraModel>
    ): ResponseEntity<Page<FieldExtraModel>> {
        log.info("Method paginate in FieldExtraController. [request=$request]")
        val page = fieldExtraFacade.paginate(request)
        log.info("Method paginate in FieldExtraController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @GetMapping("/{id}")
    fun findById(
        @PathVariable id: Int
    ): ResponseEntity<FieldExtraModel> {
        log.info("Method findById in FieldExtraController. [id=$id]")
        val district = fieldExtraFacade.findById(id)
        log.info("Method findById in FieldExtraController. [response=$district]")
        return ResponseEntity.ok(district)
    }

    @PostMapping
    fun register(
        @RequestBody request: FieldExtraRegisterRequest
    ): ResponseEntity<FieldExtraModel> {
        log.info("Method register in FieldExtraController. [request=$request]")
        val page = fieldExtraFacade.register(request)
        log.info("Method register in FieldExtraController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @PutMapping
    fun update(
        @RequestBody request: FieldExtraUpdateRequest
    ): ResponseEntity<FieldExtraModel> {
        log.info("Method update in FieldExtraController. [request=$request]")
        val page = fieldExtraFacade.update(request)
        log.info("Method update in FieldExtraController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @DeleteMapping("/{id}")
    fun delete(
        @PathVariable id: Int
    ): ResponseEntityNoContent {
        log.info("Method delete in FieldExtraController. [id=$id]")
        fieldExtraFacade.delete(id)
        log.info("Method delete in FieldExtraController. [OK]")
        return ResponseEntityNoContent.build();
    }

}