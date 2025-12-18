package pe.com.mipichanga.dataaccess.service.internal

import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.design.models.Data
import org.springframework.stereotype.Service
import pe.com.mipichanga.dataaccess.domain.models.SubDivisionDetailModel
import pe.com.mipichanga.dataaccess.domain.models.SubDivisionModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FieldEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.constraints.SubDivisionId
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.SubDivisionDetailModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.SubDivisionModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.SubDivisionDetailJpaRepository
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.SubDivisionJpaRepository
import pe.com.mipichanga.dataaccess.service.SubDivisionService

@Service
open class DefaultSubDivisionService(
    private val subDivisionRepository: SubDivisionJpaRepository,
    private val subDivisionDetailRepository: SubDivisionDetailJpaRepository
) : SubDivisionService {

    override fun listByField(fieldId: Int): Data<SubDivisionModel> =
        Data.of(
            SubDivisionModelMapper.inverseMap(
                subDivisionRepository.findAllByFieldId(fieldId)
            )
        )

    override fun findById(fieldId: Int, code: String): SubDivisionModel =
        with(
            subDivisionRepository.findById(
                SubDivisionId(
                    code = code,
                    fieldId = fieldId
                )
            )
        ) {
            if (!isPresent) {
                throw DataException(DataErrorEnum.NOT_FOUND, "No se ha encontrado la sub división solicitada.")
            }
            SubDivisionModelMapper.inverseMap(get())
        }

    override fun register(subDivision: SubDivisionModel): SubDivisionModel =
        if (subDivisionRepository.existsById(
                SubDivisionId(
                    fieldId = subDivision.fieldId,
                    code = subDivision.code
                )
            )
        ) {
            throw DataException(DataErrorEnum.INVALID_DATA, "Ya existe una sub división con el código ingresado.")
        } else {
            SubDivisionModelMapper.inverseMap(
                subDivisionRepository.save(
                    SubDivisionModelMapper.map(
                        subDivision
                    )
                )
            )
        }

    override fun registerDetail(subDivisionDetail: SubDivisionDetailModel): SubDivisionDetailModel =
        SubDivisionDetailModelMapper.inverseMap(
            subDivisionDetailRepository.save(
                SubDivisionDetailModelMapper.map(subDivisionDetail)
            )
        )

    override fun deleteDetail(detailId: Int) =
        with(subDivisionDetailRepository.findById(detailId)) {
            if (!isPresent) {
                throw DataException(
                    DataErrorEnum.INVALID_DATA,
                    "No se ha encontrado el detalle de sub división a eliminar."
                )
            }
            subDivisionDetailRepository.deleteById(detailId)
        }

    override fun deleteByField(fieldId: Int) = subDivisionRepository.deleteAllByFieldId(fieldId)


}