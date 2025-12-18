package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.DistrictModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.DistrictEntity

object DistrictModelMapper : ModelMapper<DistrictModel, DistrictEntity>() {

    override fun inverseMap(input: DistrictEntity): DistrictModel =
        with(input) {
            DistrictModel(
                id = id,
                name = name,
                active = active,
                createDate = createDate,
                updateDate = updateDate
            )
        }

    override fun map(input: DistrictModel): DistrictEntity =
        with(input) {
            DistrictEntity(
                id = id,
                name = name,
                active = active,
                createDate = createDate,
                updateDate = updateDate
            )
        }

}