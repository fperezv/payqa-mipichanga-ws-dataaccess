package pe.com.mipichanga.dataaccess.service.internal

import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.FieldExtraModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.FieldExtraModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.FieldExtraJpaRepository
import pe.com.mipichanga.dataaccess.service.FieldExtraService

@Service
open class DefaultFieldExtraService(
    private val fieldExtraRepository: FieldExtraJpaRepository
) : FieldExtraService {

    override fun paginate(request: PaginateRequest<FieldExtraModel>): Page<FieldExtraModel> {
        val page = fieldExtraRepository.findAll(request.forRepository(FieldExtraModel::class.java))
        return Page.of(
            page.totalElements,
            page.content.map { FieldExtraModelMapper.inverseMap(it) }
        )
    }

    override fun findById(id: Int): FieldExtraModel =
        with(fieldExtraRepository.findById(id)) {
            if (!isPresent)
                throw DataException(DataErrorEnum.NOT_FOUND, "FieldExtra with id $id cannot be found")
            FieldExtraModelMapper.inverseMap(get())
        }

    override fun register(fieldExtra: FieldExtraModel): FieldExtraModel =
        FieldExtraModelMapper.inverseMap(
            fieldExtraRepository.saveAndFlush(
                FieldExtraModelMapper.map(fieldExtra)
            )
        )

    override fun update(fieldExtra: FieldExtraModel): FieldExtraModel {
        if (!fieldExtraRepository.existsById(fieldExtra.id))
            throw DataException(DataErrorEnum.NOT_FOUND, "FieldExtra with id ${fieldExtra.id} cannot be found")
        return FieldExtraModelMapper.inverseMap(
            fieldExtraRepository.saveAndFlush(
                FieldExtraModelMapper.map(fieldExtra)
            )
        )
    }

    override fun deleteByField(fieldId: Int) = fieldExtraRepository.deleteAllByFieldId(fieldId)

    override fun delete(id: Int) {
        if (!fieldExtraRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, "FieldExtra with id $id cannot be found")
        fieldExtraRepository.deleteById(id)
    }

}