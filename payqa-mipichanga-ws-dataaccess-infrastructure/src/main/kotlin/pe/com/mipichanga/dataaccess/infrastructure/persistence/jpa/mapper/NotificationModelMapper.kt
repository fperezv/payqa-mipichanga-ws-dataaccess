package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.NotificationModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.NotificationEntity

object NotificationModelMapper : ModelMapper<NotificationModel, NotificationEntity>() {

    override fun map(input: NotificationModel): NotificationEntity =
        with(input) {
            NotificationEntity(
                id = id,
                description = description,
                active = active,
                publicationDate = publicationDate,
                createDate = createDate
            )
        }

    override fun inverseMap(input: NotificationEntity): NotificationModel =
        with(input) {
            NotificationModel(
                id = id,
                description = description,
                active = active,
                publicationDate = publicationDate,
                createDate = createDate
            )
        }

}