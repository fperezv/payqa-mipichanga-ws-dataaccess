package pe.com.mipichanga.dataaccess.domain.rr.request.notification.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.NotificationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.notification.NotificationRegisterRequest
import java.util.*

object NotificationRegisterRequestAssembler {

    @JvmStatic
    fun toModel(request: NotificationRegisterRequest): NotificationModel {
        ValidationException.checkNotEmpty(request.description, NotificationRegisterRequest.Fields.description)
        ValidationException.checkNotNull(request.active, NotificationRegisterRequest.Fields.active)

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
            description = request.description!!,
            active = request.active!!,
            publicationDate = if (request.publicationDate == null) null else Date(request.publicationDate!!)
        )
    }

}