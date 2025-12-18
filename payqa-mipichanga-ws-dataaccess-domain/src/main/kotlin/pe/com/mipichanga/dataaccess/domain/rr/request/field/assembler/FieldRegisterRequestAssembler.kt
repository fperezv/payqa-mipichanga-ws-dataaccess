package pe.com.mipichanga.dataaccess.domain.rr.request.field.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.utils.common.DateUtils
import pe.com.mipichanga.dataaccess.domain.models.DivisionModel
import pe.com.mipichanga.dataaccess.domain.models.FieldModel
import pe.com.mipichanga.dataaccess.domain.models.LocationModel
import pe.com.mipichanga.dataaccess.domain.models.MaterialFieldModel
import pe.com.mipichanga.dataaccess.domain.rr.request.field.ExtraItemRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.field.FieldRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.field.ScheduleItemRequest
import java.util.*

object FieldRegisterRequestAssembler {

    @JvmStatic
    fun toModel(request: FieldRegisterRequest): FieldModel {
        ValidationException.checkNotNull(request.locationId, FieldRegisterRequest.Fields.locationId)
        ValidationException.checkNotNull(request.divisionId, FieldRegisterRequest.Fields.divisionId)
        ValidationException.checkNotNull(request.materialId, FieldRegisterRequest.Fields.materialId)
        ValidationException.checkNotNull(request.createUserId, FieldRegisterRequest.Fields.createUserId)
        ValidationException.checkFalse(
            request.number == null && request.name == null,
            "Must enter [number] or [name]"
        )

        request.schedule?.forEach {
            ValidationException.checkNotNull(it.startHour, ScheduleItemRequest.Fields.startHour)
            ValidationException.checkNotNull(it.endHour, ScheduleItemRequest.Fields.endHour)
            ValidationException.checkTrue(it.startHour in 0..23, "[startHour] must be between 0 and 23")
            ValidationException.checkTrue(it.endHour in 0..23, "[endHour] must be between 0 and 23")
        }

        request.extras?.forEach {
            ValidationException.checkNotNull(it.name, ExtraItemRequest.Fields.name)
            ValidationException.checkFalse(
                it.value == null && it.quantity == null,
                "Must enter [value] or [quantity]"
            )
        }

        request.publicationDate?.let {
            ValidationException.checkTrue(Date(it).after(Date()), "[publicationDate] must be after today")
        }

        return FieldModel(
            location = LocationModel(id = request.locationId!!),
            division = DivisionModel(id = request.divisionId!!),
            material = MaterialFieldModel(id = request.materialId!!),
            number = request.number,
            name = request.name,
            pricePerHour = request.pricePerHour,
            nightPricePerHour = request.nightPricePerHour,
            nightStartHour = request.nightStartHour?.let { DateUtils.createFrom(Calendar.HOUR_OF_DAY, it) },
            active = request.active,
            publicationDate = if (request.publicationDate != null && !request.active) Date(request.publicationDate!!) else null,
            createUserId = request.createUserId!!
        )
    }

}