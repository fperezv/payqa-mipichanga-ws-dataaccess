package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.InformationModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.InformationEntity

object InformationModelMapper : ModelMapper<InformationModel, InformationEntity>() {

    override fun map(input: InformationModel): InformationEntity =
        with(input) {
            InformationEntity(
                code = code,
                name = name,
                description = description,
                createDate = createDate
            )
        }

    override fun inverseMap(input: InformationEntity): InformationModel =
        with(input) {
            InformationModel(
                code = code,
                name = name,
                description = description,
                createDate = createDate
            )
        }

}