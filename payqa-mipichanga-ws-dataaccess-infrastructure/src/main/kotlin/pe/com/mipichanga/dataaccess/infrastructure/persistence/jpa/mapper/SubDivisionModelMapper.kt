package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.SubDivisionDetailModel
import pe.com.mipichanga.dataaccess.domain.models.SubDivisionModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.SubDivisionDetailEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.SubDivisionEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.constraints.SubDivisionId

object SubDivisionModelMapper : ModelMapper<SubDivisionModel, SubDivisionEntity>() {

    override fun inverseMap(input: SubDivisionEntity): SubDivisionModel =
        with(input) {
            SubDivisionModel(
                code = code,
                fieldId = fieldId,
                detail = SubDivisionDetailModelMapper.inverseMap(detail).toMutableList()
            )
        }

    override fun map(input: SubDivisionModel): SubDivisionEntity =
        with(input) {
            SubDivisionEntity(
                id = SubDivisionId(
                    code = code,
                    fieldId = fieldId
                ),
                code = code,
                fieldId = fieldId,
                detail = SubDivisionDetailModelMapper.map(detail).toMutableList()
            )
        }

}

object SubDivisionDetailModelMapper : ModelMapper<SubDivisionDetailModel, SubDivisionDetailEntity>() {

    override fun inverseMap(input: SubDivisionDetailEntity): SubDivisionDetailModel =
        with(input) {
            SubDivisionDetailModel(
                id = id,
                fieldId = fieldId,
                division = if (division == null) null else DivisionModelMapper.inverseMap(division!!),
                percentage = percentage
            )
        }

    override fun map(input: SubDivisionDetailModel): SubDivisionDetailEntity =
        with(input) {
            SubDivisionDetailEntity(
                id = id,
                fieldId = fieldId,
                division = if (division == null) null else DivisionModelMapper.map(division!!),
                subDivision = if (subDivision == null) null else SubDivisionModelMapper.map(subDivision!!),
                percentage = percentage
            )
        }

}