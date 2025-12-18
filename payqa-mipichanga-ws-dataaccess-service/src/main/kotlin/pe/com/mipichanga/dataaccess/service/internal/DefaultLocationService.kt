package pe.com.mipichanga.dataaccess.service.internal

import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.utils.common.FunctionUtils
import pe.com.mipichanga.dataaccess.domain.models.FieldModel
import pe.com.mipichanga.dataaccess.domain.models.LocationModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.FieldModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.LocationModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.LocationJpaRepository
import pe.com.mipichanga.dataaccess.service.LocationService

@Service
open class DefaultLocationService(
    private val locationRepository: LocationJpaRepository
) : LocationService {

    override fun paginate(request: PaginateRequest<LocationModel>): Page<LocationModel> {
        val keys = request.params.keys.toList()
        if (keys.isNotEmpty()) {
            if (FunctionUtils.areIn("createUserId", keys)) {
                return locationRepository.paginateByCreateUser(
                    request.forRepository(LocationModel::class.java),
                    request.sortDirection,
                    request.sortColumn,
                    request.filter,
                    request.params["createUserId"] as Int
                ).toModel(LocationModelMapper)
            } else {
                throw ValidationException("Invalid params to paginate fields")
            }
        } else {
            return locationRepository.paginate(
                request.forRepository(LocationModel::class.java),
                request.sortDirection,
                request.sortColumn,
                request.filter
            ).toModel(LocationModelMapper)
        }
    }

    override fun listAll(showEmpty: Boolean, createUserId: Int?): Data<LocationModel> =
        Data.of(
            LocationModelMapper.inverseMap(
                if (createUserId == null) {
                    if (showEmpty) locationRepository.findAll() else locationRepository.findAllByFieldsIsGreaterThan()
                } else {
                    if (showEmpty) locationRepository.findAllByCreateUserId(createUserId)
                    else locationRepository.findAllByCreateUserIdAndFieldsIsGreaterThan(createUserId)
                }

            )
        )

    override fun findById(id: Int): LocationModel =
        with(locationRepository.findById(id)) {
            if (!isPresent)
                throw DataException(DataErrorEnum.NOT_FOUND, "Location with id $id cannot be found")
            LocationModelMapper.inverseMap(get())
        }

    override fun register(location: LocationModel): LocationModel =
        LocationModelMapper.inverseMap(
            locationRepository.saveAndFlush(
                LocationModelMapper.map(location)
            )
        )

    override fun update(location: LocationModel): LocationModel {
        if (!locationRepository.existsById(location.id))
            throw DataException(DataErrorEnum.NOT_FOUND, "Location with id ${location.id} cannot be found")
        return LocationModelMapper.inverseMap(
            locationRepository.saveAndFlush(
                LocationModelMapper.map(location)
            )
        )
    }

    override fun delete(id: Int) {
        if (!locationRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, "Location with id $id cannot be found")
        locationRepository.deleteById(id)
    }

}