package pe.com.mipichanga.dataaccess.api.facade.internal

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.DistrictModel
import pe.com.mipichanga.dataaccess.domain.rr.request.district.DistrictRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.district.DistrictUpdateRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.district.assembler.DistrictRegisterRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.request.district.assembler.DistrictUpdateRequestAssembler
import pe.com.mipichanga.dataaccess.api.facade.DistrictFacade
import pe.com.mipichanga.dataaccess.service.DistrictService

@Service
open class DefaultDistrictFacade(
    private val districtService: DistrictService
) : DistrictFacade {

    companion object {
        private val log = LoggerFactory.getLogger(DistrictFacade::class.java.simpleName)
    }

    override fun paginate(request: PaginateRequest<DistrictModel>): Page<DistrictModel> {
        log.info("Method paginate in DistrictFacade. [request=$request]")
        val page = districtService.paginate(request)
        log.info("Method paginate in DistrictFacade. [page=$page]")
        return page
    }

    override fun listAll(): Data<DistrictModel> {
        log.info("Method listAll in DistrictFacade.")
        val data = districtService.listAll()
        log.info("Method listAll in DistrictFacade. [data=$data]")
        return data
    }

    override fun findById(id: Int): DistrictModel {
        log.info("Method findById in DistrictFacade. [id=$id]")
        val district = districtService.findById(id)
        log.info("Method findById in DistrictFacade. [district=$district]")
        return district
    }

    override fun register(request: DistrictRegisterRequest): DistrictModel {
        log.info("Method paginate in DistrictFacade. [request=$request]")
        val district = districtService.register(
            DistrictRegisterRequestAssembler.toModel(request)
        )
        log.info("Method paginate in DistrictFacade. [district=$district]")
        return district
    }

    override fun update(request: DistrictUpdateRequest): DistrictModel {
        log.info("Method update in DistrictFacade. [request=$request]")
        val district = districtService.update(
            DistrictUpdateRequestAssembler.toModel(request)
        )
        log.info("Method update in DistrictFacade. [district=$district]")
        return district
    }

    override fun delete(id: Int) {
        log.info("Method delete in DistrictFacade. [id=$id]")
        districtService.delete(id)
    }

}