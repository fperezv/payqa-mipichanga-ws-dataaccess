package pe.com.mipichanga.dataaccess.service.internal

import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.MaterialFieldModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.MaterialFieldModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.MaterialFieldJpaRepository
import pe.com.mipichanga.dataaccess.service.MaterialFieldService

@Service
open class DefaultMaterialFieldService(
    private val materialFieldRepository: MaterialFieldJpaRepository
) : MaterialFieldService {

    override fun paginate(request: PaginateRequest<MaterialFieldModel>): Page<MaterialFieldModel> {
        val page = materialFieldRepository.findAll(request.forRepository(MaterialFieldModel::class.java))
        return Page.of(
            page.totalElements,
            page.content.map { MaterialFieldModelMapper.inverseMap(it) }
        )
    }

    override fun listAll(): Data<MaterialFieldModel> =
        Data.of(
            MaterialFieldModelMapper.inverseMap(
                materialFieldRepository.findAll()
            )
        )

    override fun findById(id: Int): MaterialFieldModel =
        with(materialFieldRepository.findById(id)) {
            if (!isPresent)
                throw DataException(DataErrorEnum.NOT_FOUND, "Location with id $id cannot be found")
            MaterialFieldModelMapper.inverseMap(get())
        }

    override fun register(material: MaterialFieldModel): MaterialFieldModel =
        MaterialFieldModelMapper.inverseMap(
            materialFieldRepository.saveAndFlush(
                MaterialFieldModelMapper.map(material)
            )
        )

    override fun update(material: MaterialFieldModel): MaterialFieldModel {
        if (!materialFieldRepository.existsById(material.id))
            throw DataException(DataErrorEnum.NOT_FOUND, "Location with id ${material.id} cannot be found")
        return MaterialFieldModelMapper.inverseMap(
            materialFieldRepository.saveAndFlush(
                MaterialFieldModelMapper.map(material)
            )
        )
    }

    override fun delete(id: Int) {
        if (!materialFieldRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, "Location with id $id cannot be found")
        materialFieldRepository.deleteById(id)
    }

}