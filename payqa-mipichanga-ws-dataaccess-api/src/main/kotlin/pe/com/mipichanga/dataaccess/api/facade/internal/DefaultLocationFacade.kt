package pe.com.mipichanga.dataaccess.api.facade.internal

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.LocationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.location.LocationRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.location.LocationUpdateRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.location.assembler.LocationRegisterRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.request.location.assembler.LocationUpdateRequestAssembler
import pe.com.mipichanga.dataaccess.api.facade.LocationFacade
import pe.com.mipichanga.dataaccess.domain.models.DistrictModel
import pe.com.mipichanga.dataaccess.service.FieldService
import pe.com.mipichanga.dataaccess.service.LocationService
import java.math.BigDecimal

@Service
open class DefaultLocationFacade(
    private val locationService: LocationService,
    private val fieldService: FieldService
) : LocationFacade {

    companion object {
        private val log = LoggerFactory.getLogger(LocationFacade::class.java.simpleName)
    }

    override fun paginate(request: PaginateRequest<LocationModel>): Page<LocationModel> {
        log.info("Method paginate in LocationFacade. [request=$request]")
        val page = locationService.paginate(request)
        log.info("Method paginate in LocationFacade. [page=$page]")
        return page
    }

    override fun listAll(showEmpty: Boolean, createUserId: Int?): Data<LocationModel> {
        log.info("[listAll] init. [showEmpty=$showEmpty, createUserId=$createUserId]")
        val data = locationService.listAll(showEmpty, createUserId)
        log.info("[listAll] end. [data=$data]")
        return data
    }

    override fun listByLocation(latitude: BigDecimal, longitude: BigDecimal, ratio: Int?): Data<LocationModel> {
        log.info("[listByLocation] init. [latitude=$latitude, longitude=$longitude, ratio=$ratio]")
        val data = Data.of(
            listOf(
                LocationModel(
                    id = 1,
                    name = "Mocked 1",
                    address = "Address mocked 1",
                    district = DistrictModel(
                        name = "San Martín de Porres"
                    ),
                    latitude = BigDecimal(-11.97250427671352),
                    longitude = BigDecimal(-77.09913790225984)
                ),
                LocationModel(
                    id = 1,
                    name = "Mocked 2",
                    address = "Address mocked 1",
                    district = DistrictModel(
                        name = "Ventanilla"
                    ),
                    latitude = BigDecimal(-11.885204762813235),
                    longitude = BigDecimal(-77.12628722190858)
                ),
                LocationModel(
                    id = 1,
                    name = "Mocked 3",
                    address = "Address mocked 1",
                    district = DistrictModel(
                        name = "Miraflores"
                    ),
                    latitude = BigDecimal(-12.119526409217741),
                    longitude = BigDecimal(-77.02937364578247)
                ),
                LocationModel(
                    id = 1,
                    name = "Mocked 4",
                    address = "Address mocked 1",
                    district = DistrictModel(
                        name = "Santiago de Surco"
                    ),
                    latitude = BigDecimal(-12.129019426934072),
                    longitude = BigDecimal(-76.9835937023163)
                )
            )
        )
        log.info("[listByLocation] end. [data=$data]")
        return data
    }

    override fun findById(id: Int): LocationModel {
        log.info("Method findById in LocationFacade. [id=$id]")
        val field = locationService.findById(id)
        log.info("Method findById in LocationFacade. [district=$field]")
        return field
    }

    override fun register(request: LocationRegisterRequest): LocationModel {
        log.info("Method paginate in LocationFacade. [request=$request]")
        val district = locationService.register(
            LocationRegisterRequestAssembler.toModel(request)
        )
        log.info("Method paginate in LocationFacade. [district=$district]")
        return district
    }

    override fun update(request: LocationUpdateRequest): LocationModel {
        log.info("Method update in LocationFacade. [request=$request]")
        val district = locationService.update(
            LocationUpdateRequestAssembler.toModel(request)
        )
        log.info("Method update in LocationFacade. [district=$district]")
        return district
    }

    override fun delete(id: Int) {
        log.info("Method delete in LocationFacade. [id=$id]")
        if (!fieldService.existsByLocation(id))
            locationService.delete(id)
        throw DataException(DataErrorEnum.INVALID_OPERATION, "Cannot be delete this location because it has fields.")
    }

}