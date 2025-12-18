package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.FieldModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FieldEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FieldExtraEntity
import java.math.BigDecimal

object FieldModelMapper : ModelMapper<FieldModel, FieldEntity>() {

    override fun inverseMap(input: FieldEntity): FieldModel =
        with(input) {
            FieldModel(
                id = id,
                location = if (location == null) null else LocationModelMapper.inverseMap(location!!),
                division = if (division == null) null else DivisionModelMapper.inverseMap(division!!),
                material = if (material == null) null else MaterialFieldModelMapper.inverseMap(material!!),
                number = number,
                name = name,
                pricePerHour = pricePerHour,
                photo = photo,
                nightStartHour = nightStartHour,
                nightPricePerHour = nightPricePerHour,
                rating = rating.toDouble(),
                mainFieldId = mainFieldId,
                active = active,
                isUpdating = isUpdating,
                publicationDate = publicationDate,
                createUserId = createUserId,
                createDate = createDate,
                updateUserId = updateUserId,
                updateDate = updateDate
            )
        }

    override fun map(input: FieldModel): FieldEntity =
        with(input) {
            FieldEntity(
                id = id,
                location = if (location == null) null else LocationModelMapper.map(location!!),
                division = if (division == null) null else DivisionModelMapper.map(division!!),
                material = if (material == null) null else MaterialFieldModelMapper.map(material!!),
                number = number,
                name = name,
                pricePerHour = pricePerHour,
                photo = photo,
                nightStartHour = nightStartHour,
                nightPricePerHour = nightPricePerHour,
                rating = BigDecimal(rating),
                mainFieldId = mainFieldId,
                active = active,
                isUpdating = isUpdating,
                publicationDate = publicationDate,
                createUserId = createUserId,
                createDate = createDate,
                updateUserId = updateUserId,
                updateDate = updateDate
            )
        }

    // For simple views as main search into mobile application
    fun simpleInverseMap(input: FieldEntity): FieldModel =
        with(input) {
            FieldModel(
                id = id,
                location = if (location == null) null else LocationModelMapper.inverseMap(location!!),
                division = if (division == null) null else DivisionModelMapper.inverseMap(division!!),
                //material = if (material == null) null else MaterialFieldModelMapper.inverseMap(material!!),
                number = number,
                name = name,
                pricePerHour = pricePerHour,
                photo = photo,
                nightStartHour = nightStartHour,
                nightPricePerHour = nightPricePerHour,
                rating = rating.toDouble(),
                mainFieldId = mainFieldId,
                active = active,
                isUpdating = isUpdating,
                publicationDate = publicationDate,
                createUserId = createUserId,
                createDate = createDate,
                updateUserId = updateUserId,
                updateDate = updateDate
            )
        }

    fun inverseMap(
        input: FieldEntity,
        extras: List<FieldExtraEntity>
    ): FieldModel =
        with(input) {
            FieldModel(
                id = id,
                location = if (location == null) null else LocationModelMapper.inverseMap(location!!),
                division = if (division == null) null else DivisionModelMapper.inverseMap(division!!),
                material = if (material == null) null else MaterialFieldModelMapper.inverseMap(material!!),
                number = number,
                name = name,
                pricePerHour = pricePerHour,
                photo = photo,
                nightStartHour = nightStartHour,
                nightPricePerHour = nightPricePerHour,
                rating = rating.toDouble(),
                mainFieldId = mainFieldId,
                active = active,
                isUpdating = isUpdating,
                publicationDate = publicationDate,
                createUserId = createUserId,
                createDate = createDate,
                updateUserId = updateUserId,
                updateDate = updateDate,
                extras = FieldExtraModelMapper.inverseMap(extras)
            )
        }

}