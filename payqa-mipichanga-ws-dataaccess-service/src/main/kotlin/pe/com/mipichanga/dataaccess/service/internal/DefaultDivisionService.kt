package pe.com.mipichanga.dataaccess.service.internal

import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import org.springframework.stereotype.Service
import pe.com.mipichanga.dataaccess.domain.models.DivisionModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.DivisionModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.DivisionJpaRepository
import pe.com.mipichanga.dataaccess.service.DivisionService

@Service
open class DefaultDivisionService(
    private val divisionRepository: DivisionJpaRepository
) : DivisionService {

    override fun paginate(request: PaginateRequest<DivisionModel>): Page<DivisionModel> {
        val page = divisionRepository.findAll(request.forRepository(DivisionModel::class.java))
        return Page.of(
            page.totalElements,
            page.content.map { DivisionModelMapper.inverseMap(it) }
        )
    }

    override fun listAll(): Data<DivisionModel> =
        Data.of(
            DivisionModelMapper.inverseMap(
                divisionRepository.findAll()
            )
        )

    override fun findById(id: Int): DivisionModel =
        with(divisionRepository.findById(id)) {
            if (!isPresent)
                throw DataException(DataErrorEnum.NOT_FOUND, "Division with id $id cannot be found")
            DivisionModelMapper.inverseMap(get())
        }

    override fun register(division: DivisionModel): DivisionModel =
        DivisionModelMapper.inverseMap(
            divisionRepository.saveAndFlush(
                DivisionModelMapper.map(division)
            )
        )

    override fun update(division: DivisionModel): DivisionModel {
        if (!divisionRepository.existsById(division.id))
            throw DataException(DataErrorEnum.NOT_FOUND, "Division with id ${division.id} cannot be found")
        return DivisionModelMapper.inverseMap(
            divisionRepository.saveAndFlush(
                DivisionModelMapper.map(division)
            )
        )
    }

    override fun delete(id: Int) {
        if (!divisionRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, "No se ha podido encontrar la división a eliminar.")
        divisionRepository.deleteById(id)
    }

}