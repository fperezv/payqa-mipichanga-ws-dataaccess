package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.MaterialFieldModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.MaterialFieldEntity

object MaterialFieldModelMapper : ModelMapper<MaterialFieldModel, MaterialFieldEntity>() {

    override fun inverseMap(input: MaterialFieldEntity): MaterialFieldModel =
        with(input) {
            MaterialFieldModel(
                id = id,
                name = name,
                description = description,
                createDate = createDate,
                updateDate = updateDate
            )
        }

    override fun map(input: MaterialFieldModel): MaterialFieldEntity =
        with(input) {
            MaterialFieldEntity(
                id = id,
                name = name,
                description = description,
                createDate = createDate,
                updateDate = updateDate
            )
        }

}