package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.DivisionModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.DivisionEntity

object DivisionModelMapper : ModelMapper<DivisionModel, DivisionEntity>() {

    override fun inverseMap(input: DivisionEntity): DivisionModel =
        with(input) {
            DivisionModel(
                id = id,
                quantity = quantity,
                name = name,
                description = description,
                createDate = createDate,
                updateDate = updateDate
            )
        }

    override fun map(input: DivisionModel): DivisionEntity =
        with(input) {
            DivisionEntity(
                id = id,
                quantity = quantity,
                name = name,
                description = description,
                createDate = createDate,
                updateDate = updateDate
            )
        }

}