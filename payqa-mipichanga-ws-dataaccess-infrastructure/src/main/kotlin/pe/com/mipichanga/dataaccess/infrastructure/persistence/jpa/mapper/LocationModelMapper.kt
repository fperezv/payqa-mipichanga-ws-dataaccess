package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.LocationModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.LocationEntity

object LocationModelMapper : ModelMapper<LocationModel, LocationEntity>() {

    override fun inverseMap(input: LocationEntity): LocationModel =
        with(input) {
            LocationModel(
                id = id,
                name = name,
                district = if (district == null) null else DistrictModelMapper.inverseMap(district!!),
                address = address,
                latitude = latitude,
                longitude = longitude,
                fields = fields,
                active = active,
                publicationDate = publicationDate,
                createUserId = createUserId,
                createDate = createDate,
                updateUserId = updateUserId,
                updateDate = updateDate
            )
        }

    override fun map(input: LocationModel): LocationEntity =
        with(input) {
            LocationEntity(
                id = id,
                name = name,
                district = if (district == null) null else DistrictModelMapper.map(district!!),
                address = address,
                latitude = latitude,
                longitude = longitude,
                fields = fields,
                active = active,
                publicationDate = publicationDate,
                createUserId = createUserId,
                createDate = createDate,
                updateUserId = updateUserId,
                updateDate = updateDate
            )
        }

}