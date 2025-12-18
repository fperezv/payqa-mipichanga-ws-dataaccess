package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.TutorialModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.TutorialEntity

object TutorialModelMapper : ModelMapper<TutorialModel, TutorialEntity>() {

    override fun map(input: TutorialModel): TutorialEntity =
        with(input) {
            TutorialEntity(
                id = id,
                content = if (content == null) null else ContentModelMapper.map(content!!),
                position = position,
                createDate = createDate
            )
        }

    override fun inverseMap(input: TutorialEntity): TutorialModel =
        with(input) {
            TutorialModel(
                content = if (content == null) null else ContentModelMapper.inverseMap(content!!),
                position = position,
                createDate = createDate
            )
        }

}