package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.ContentModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.ContentEntity

object ContentModelMapper : ModelMapper<ContentModel, ContentEntity>() {

    override fun inverseMap(input: ContentEntity): ContentModel =
        with(input) {
            ContentModel(
                id = id,
                path = path,
                active = active,
                createDate = createDate
            )
        }

    override fun map(input: ContentModel): ContentEntity =
        with(input) {
            ContentEntity(
                id = id,
                path = path,
                active = active,
                createDate = createDate
            )
        }

}