package pe.com.mipichanga.dataaccess.api.facade.internal

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.FieldExtraModel
import pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.FieldExtraRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.FieldExtraUpdateRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.assembler.FieldExtraRegisterRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.assembler.FieldExtraUpdateRequestAssembler
import pe.com.mipichanga.dataaccess.api.facade.FieldExtraFacade
import pe.com.mipichanga.dataaccess.service.FieldExtraService

@Service
open class DefaultFieldExtraFacade(
    private val fieldExtraService: FieldExtraService
) : FieldExtraFacade {

    companion object {
        private val log = LoggerFactory.getLogger(FieldExtraFacade::class.java.simpleName)
    }

    override fun paginate(request: PaginateRequest<FieldExtraModel>): Page<FieldExtraModel> {
        log.info("Method paginate in FieldExtraFacade. [request=$request]")
        val page = fieldExtraService.paginate(request)
        log.info("Method paginate in FieldExtraFacade. [page=$page]")
        return page
    }

    override fun findById(id: Int): FieldExtraModel {
        log.info("Method findById in FieldExtraFacade. [id=$id]")
        val field = fieldExtraService.findById(id)
        log.info("Method findById in FieldExtraFacade. [district=$field]")
        return field
    }

    override fun register(request: FieldExtraRegisterRequest): FieldExtraModel {
        log.info("Method paginate in FieldExtraFacade. [request=$request]")
        val district = fieldExtraService.register(
            FieldExtraRegisterRequestAssembler.toModel(request)
        )
        log.info("Method paginate in FieldExtraFacade. [district=$district]")
        return district
    }

    override fun update(request: FieldExtraUpdateRequest): FieldExtraModel {
        log.info("Method update in FieldExtraFacade. [request=$request]")
        val district = fieldExtraService.update(
            FieldExtraUpdateRequestAssembler.toModel(request)
        )
        log.info("Method update in FieldExtraFacade. [district=$district]")
        return district
    }

    override fun delete(id: Int) {
        log.info("Method delete in FieldExtraFacade. [id=$id]")
        fieldExtraService.delete(id)
    }

}