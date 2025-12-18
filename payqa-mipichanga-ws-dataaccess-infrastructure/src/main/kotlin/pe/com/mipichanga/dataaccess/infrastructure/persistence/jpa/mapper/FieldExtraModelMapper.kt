package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.FieldExtraModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FieldExtraEntity

object FieldExtraModelMapper : ModelMapper<FieldExtraModel, FieldExtraEntity>() {

    override fun inverseMap(input: FieldExtraEntity): FieldExtraModel =
        with(input) {
            FieldExtraModel(
                id = id,
                fieldId = fieldId,
                name = name,
                description = description,
                value = value,
                quantity = quantity,
                createDate = createDate,
                updateDate = updateDate
            )
        }

    override fun map(input: FieldExtraModel): FieldExtraEntity =
        with(input) {
            FieldExtraEntity(
                id = id,
                fieldId = fieldId,
                name = name,
                description = description,
                value = value,
                quantity = quantity,
                createDate = createDate,
                updateDate = updateDate
            )
        }

}