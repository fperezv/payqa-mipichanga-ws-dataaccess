package pe.com.mipichanga.dataaccess.service.internal

import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.utils.common.DateUtils
import dev.payqa.scaffolding.utils.common.FunctionUtils
import dev.payqa.scaffolding.utils.common.enums.DateFormat
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import pe.com.mipichanga.dataaccess.domain.models.FieldModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FieldEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.FieldModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.FieldExtraJpaRepository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.FieldJpaRepository
import pe.com.mipichanga.dataaccess.service.FieldService
import java.util.*

@Service
open class DefaultFieldService(
    private val fieldRepository: FieldJpaRepository,
    private val fieldExtraRepository: FieldExtraJpaRepository
) : FieldService {

    companion object {
        private val log = LoggerFactory.getLogger(FieldService::class.java.simpleName)
    }

    override fun paginate(request: PaginateRequest<FieldModel>): Page<FieldModel> {
        val keys = request.params.keys.toList()
        if (keys.isNotEmpty()) {
            if (FunctionUtils.areIn("districtId", keys)) {
                return fieldRepository.paginateByDistrict(
                    request.forRepository(FieldModel::class.java),
                    request.sortDirection,
                    request.sortColumn,
                    request.filter,
                    request.params["districtId"] as Int
                ).toModel(FieldModelMapper)
            } else if (FunctionUtils.areIn("createUserId", keys)) {
                return fieldRepository.paginateByCreateUser(
                    request.forRepository(FieldModel::class.java),
                    request.sortDirection,
                    request.sortColumn,
                    request.filter,
                    request.params["createUserId"] as Int
                ).toModel(FieldModelMapper)
            } else {
                throw ValidationException("Invalid params to paginate fields")
            }
        } else {
            return fieldRepository.paginate(
                request.forRepository(FieldModel::class.java),
                request.sortDirection,
                request.sortColumn,
                request.filter
            ).toModel(FieldModelMapper)
        }
    }

    override fun listAvailable(date: Date, hour: Int): Data<FieldModel> {
        val convertedDate = DateUtils.format(date, DateFormat.ENGLISH_DATE)
        val convertedTime = DateUtils.format(DateUtils.createFrom(Calendar.HOUR_OF_DAY, hour), DateFormat.TIME)

        log.info(
            "Method listAvailable in FieldService. [date=$convertedDate, hour=$convertedTime]"
        )

        return Data.of(
            fieldRepository.findAllByDateAndStartHourAndMainFieldIdIsNull(convertedDate, convertedTime)
                .map { FieldModelMapper.simpleInverseMap(it) }
        )
    }

    override fun listAvailable(date: Date, startHour: Date): Data<FieldModel> =
        Data.of(
            FieldModelMapper.inverseMap(
                fieldRepository.listAvailable(date, startHour)
            )
        )

    override fun listByLocation(locationId: Int, onlyActive: Boolean): Data<FieldModel> =
        Data.of(
            FieldModelMapper.inverseMap(
                when (onlyActive) {
                    true -> fieldRepository.findAllByLocationIdAndActive(locationId)
                    false -> fieldRepository.findAllByLocationId(locationId)
                }
            )
        )

    override fun listSubDivisionAvailable(id: Int, date: Date, hour: Int): Data<FieldModel> {
        val convertedDate = DateUtils.format(date, DateFormat.ENGLISH_DATE)
        val convertedTime = DateUtils.format(DateUtils.createFrom(Calendar.HOUR_OF_DAY, hour), DateFormat.TIME)

        log.info(
            "[listSubDivisionAvailable] init. [date=$convertedDate, hour=$convertedTime]"
        )

        return Data.of(
            fieldRepository.findAllByDateAndStartHourAndMainFieldId(convertedDate, convertedTime, id)
                .map { FieldModelMapper.simpleInverseMap(it) }
        )
    }

    override fun listFavoriteByCustomer(customerId: Int): Data<FieldModel> =
        Data.of(
            FieldModelMapper.inverseMap(
                fieldRepository.listFavoriteByCustomer(customerId)
            )
        )

    override fun existsByLocation(locationId: Int): Boolean = fieldRepository.existsByLocationId(locationId)

    override fun isFavorite(id: Int, customerId: Int): Boolean = fieldRepository.isFavorite(id, customerId)

    override fun isAvailable(id: Int, startDate: Date?, endDate: Date?, hours: Array<Int>): Boolean =
        hours.any { fieldRepository.isAvailable(id, startDate, endDate, it) }

    override fun findById(id: Int): FieldModel =
        with(fieldRepository.findById(id)) {
            if (!isPresent)
                throw DataException(DataErrorEnum.NOT_FOUND, "Field with id $id cannot be found")
            val field: FieldEntity = get()
            FieldModelMapper.inverseMap(
                field,
                fieldExtraRepository.findAllByFieldId(field.id)
            )
        }

    override fun register(field: FieldModel): FieldModel =
        FieldModelMapper.inverseMap(
            fieldRepository.saveAndFlush(
                FieldModelMapper.map(field)
            )
        )

    override fun update(field: FieldModel): FieldModel {
        if (!fieldRepository.existsById(field.id))
            throw DataException(DataErrorEnum.NOT_FOUND, "Field with id ${field.id} cannot be found")
        return FieldModelMapper.inverseMap(
            fieldRepository.saveAndFlush(
                FieldModelMapper.map(field)
            )
        )
    }

    override fun updatePhoto(id: Int, photo: String) {
        if (!fieldRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, "Field with id $id cannot be found")
        if (fieldRepository.updatePhoto(id, photo) != 1)
            throw DataException(
                DataErrorEnum.INVALID_OPERATION,
                "An error has occurred while update photo, please check log"
            )
    }

    override fun updateFlag(id: Int, updating: Boolean) {
        if (!fieldRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, "Field with id $id cannot be found")
        if (fieldRepository.updateFlag(id, updating) != 1)
            throw DataException(
                DataErrorEnum.INVALID_OPERATION,
                "An error has occurred while update flag, please check log"
            )
    }

    override fun delete(id: Int) {
        if (!fieldRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, "Field with id $id cannot be found")
        fieldRepository.deleteById(id)
    }

}