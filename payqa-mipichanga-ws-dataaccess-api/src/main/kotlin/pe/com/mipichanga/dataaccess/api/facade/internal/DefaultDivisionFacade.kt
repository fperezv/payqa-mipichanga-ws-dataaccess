package pe.com.mipichanga.dataaccess.api.facade.internal

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import pe.com.mipichanga.dataaccess.api.facade.DivisionFacade
import pe.com.mipichanga.dataaccess.domain.models.DivisionModel
import pe.com.mipichanga.dataaccess.domain.rr.request.division.DivisionRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.division.DivisionUpdateRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.division.assembler.DivisionRegisterRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.request.division.assembler.DivisionUpdateRequestAssembler
import pe.com.mipichanga.dataaccess.service.DivisionService

@Service
open class DefaultDivisionFacade(
    private val divisionService: DivisionService
) : DivisionFacade {

    companion object {
        private val log = LoggerFactory.getLogger(DivisionFacade::class.java.simpleName)
    }

    override fun paginate(request: PaginateRequest<DivisionModel>): Page<DivisionModel> {
        log.info("Method paginate in DivisionFacade. [request=$request]")
        val page = divisionService.paginate(request)
        log.info("Method paginate in DivisionFacade. [page=$page]")
        return page
    }

    override fun listAll(): Data<DivisionModel> {
        log.info("Method listAll in DivisionFacade")
        val data = divisionService.listAll()
        log.info("Method listAll in DivisionFacade. [data=$data]")
        return data
    }

    override fun findById(id: Int): DivisionModel {
        log.info("Method findById in DivisionFacade. [id=$id]")
        val field = divisionService.findById(id)
        log.info("Method findById in DivisionFacade. [district=$field]")
        return field
    }

    override fun register(request: DivisionRegisterRequest): DivisionModel {
        log.info("Method paginate in DivisionFacade. [request=$request]")
        val district = divisionService.register(
            DivisionRegisterRequestAssembler.toModel(request)
        )
        log.info("Method paginate in DivisionFacade. [district=$district]")
        return district
    }

    override fun update(request: DivisionUpdateRequest): DivisionModel {
        log.info("Method update in DivisionFacade. [request=$request]")
        val district = divisionService.update(
            DivisionUpdateRequestAssembler.toModel(request)
        )
        log.info("Method update in DivisionFacade. [district=$district]")
        return district
    }

    override fun delete(id: Int) {
        log.info("Method delete in DivisionFacade. [id=$id]")
        divisionService.delete(id)
    }

}