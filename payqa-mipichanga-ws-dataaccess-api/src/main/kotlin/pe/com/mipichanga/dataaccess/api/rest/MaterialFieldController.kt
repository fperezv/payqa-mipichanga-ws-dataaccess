package pe.com.mipichanga.dataaccess.api.rest

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityNoContent
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import pe.com.mipichanga.dataaccess.api.facade.MaterialFieldFacade
import pe.com.mipichanga.dataaccess.domain.models.MaterialFieldModel
import pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.MaterialFieldRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.MaterialFieldUpdateRequest

@RestController
@RequestMapping("/api-field/material")
open class MaterialFieldController(
    private val materialFieldFacade: MaterialFieldFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(MaterialFieldController::class.java.simpleName)
    }

    @PostMapping("/paginate")
    fun paginate(
        @RequestBody request: PaginateRequest<MaterialFieldModel>
    ): ResponseEntity<Page<MaterialFieldModel>> {
        log.info("Method paginate in MaterialFieldController. [request=$request]")
        val page = materialFieldFacade.paginate(request)
        log.info("Method paginate in MaterialFieldController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @GetMapping("/all")
    fun listAll(): ResponseEntity<Data<MaterialFieldModel>> {
        log.info("Method listAll in MaterialFieldController.")
        val data = materialFieldFacade.listAll()
        log.info("Method listAll in MaterialFieldController. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/{id}")
    fun findById(
        @PathVariable id: Int
    ): ResponseEntity<MaterialFieldModel> {
        log.info("Method findById in MaterialFieldController. [id=$id]")
        val district = materialFieldFacade.findById(id)
        log.info("Method findById in MaterialFieldController. [response=$district]")
        return ResponseEntity.ok(district)
    }

    @PostMapping
    fun register(
        @RequestBody request: MaterialFieldRegisterRequest
    ): ResponseEntity<MaterialFieldModel> {
        log.info("Method register in MaterialFieldController. [request=$request]")
        val page = materialFieldFacade.register(request)
        log.info("Method register in MaterialFieldController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @PutMapping
    fun update(
        @RequestBody request: MaterialFieldUpdateRequest
    ): ResponseEntity<MaterialFieldModel> {
        log.info("Method update in MaterialFieldController. [request=$request]")
        val page = materialFieldFacade.update(request)
        log.info("Method update in MaterialFieldController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @DeleteMapping("/{id}")
    fun delete(
        @PathVariable id: Int
    ): ResponseEntityNoContent {
        log.info("Method delete in MaterialFieldController. [id=$id]")
        materialFieldFacade.delete(id)
        log.info("Method delete in MaterialFieldController. [OK]")
        return ResponseEntityNoContent.build();
    }

}