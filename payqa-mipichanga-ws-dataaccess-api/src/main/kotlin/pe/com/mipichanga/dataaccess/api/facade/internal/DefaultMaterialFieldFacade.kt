package pe.com.mipichanga.dataaccess.api.facade.internal

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.MaterialFieldModel
import pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.MaterialFieldRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.MaterialFieldUpdateRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.assembler.MaterialFieldRegisterRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.assembler.MaterialFieldUpdateRequestAssembler
import pe.com.mipichanga.dataaccess.api.facade.MaterialFieldFacade
import pe.com.mipichanga.dataaccess.service.MaterialFieldService

@Service
open class DefaultMaterialFieldFacade(
    private val materialFieldService: MaterialFieldService
) : MaterialFieldFacade {

    companion object {
        private val log = LoggerFactory.getLogger(MaterialFieldFacade::class.java.simpleName)
    }

    override fun paginate(request: PaginateRequest<MaterialFieldModel>): Page<MaterialFieldModel> {
        log.info("Method paginate in MaterialFieldFacade. [request=$request]")
        val page = materialFieldService.paginate(request)
        log.info("Method paginate in MaterialFieldFacade. [page=$page]")
        return page
    }

    override fun listAll(): Data<MaterialFieldModel> {
        log.info("Method listAll in MaterialFieldFacade.")
        val data = materialFieldService.listAll()
        log.info("Method listAll in MaterialFieldFacade. [data=$data]")
        return data
    }

    override fun findById(id: Int): MaterialFieldModel {
        log.info("Method findById in MaterialFieldFacade. [id=$id]")
        val field = materialFieldService.findById(id)
        log.info("Method findById in MaterialFieldFacade. [district=$field]")
        return field
    }

    override fun register(request: MaterialFieldRegisterRequest): MaterialFieldModel {
        log.info("Method paginate in MaterialFieldFacade. [request=$request]")
        val district = materialFieldService.register(
            MaterialFieldRegisterRequestAssembler.toModel(request)
        )
        log.info("Method paginate in MaterialFieldFacade. [district=$district]")
        return district
    }

    override fun update(request: MaterialFieldUpdateRequest): MaterialFieldModel {
        log.info("Method update in MaterialFieldFacade. [request=$request]")
        val district = materialFieldService.update(
            MaterialFieldUpdateRequestAssembler.toModel(request)
        )
        log.info("Method update in MaterialFieldFacade. [district=$district]")
        return district
    }

    override fun delete(id: Int) {
        log.info("Method delete in MaterialFieldFacade. [id=$id]")
        materialFieldService.delete(id)
    }

}