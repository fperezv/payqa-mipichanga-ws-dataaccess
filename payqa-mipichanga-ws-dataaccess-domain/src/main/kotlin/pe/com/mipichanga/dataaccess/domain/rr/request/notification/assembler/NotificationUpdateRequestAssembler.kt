package pe.com.mipichanga.dataaccess.domain.rr.request.notification.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.NotificationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.notification.NotificationRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.notification.NotificationUpdateRequest
import java.util.*

object NotificationUpdateRequestAssembler {

    @JvmStatic
    fun toModel(request: NotificationUpdateRequest): NotificationModel {
        ValidationException.checkNotNull(request.id, NotificationUpdateRequest.Fields.id)
        ValidationException.checkNotEmpty(request.description, NotificationUpdateRequest.Fields.description)
        ValidationException.checkNotNull(request.active, NotificationUpdateRequest.Fields.active)

        if (!request.active!!) {
            ValidationException.checkNotNull(
                request.publicationDate,
                NotificationRegisterRequest.Fields.publicationDate
            )
        }

        request.publicationDate?.let {
            ValidationException.checkTrue(Date(it).after(Date()), "La fecha de publicación debe ser mayor a hoy")
        }

        return NotificationModel(
            id = request.id!!,
            description = request.description!!,
            active = request.active!!,
            publicationDate = if (request.publicationDate == null) null else Date(request.publicationDate!!)
        )
    }

}