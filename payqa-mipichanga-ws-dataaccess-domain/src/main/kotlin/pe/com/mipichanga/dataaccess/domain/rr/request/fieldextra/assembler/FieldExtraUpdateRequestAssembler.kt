package pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.FieldExtraModel
import pe.com.mipichanga.dataaccess.domain.models.FieldModel
import pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.FieldExtraRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.FieldExtraUpdateRequest

object FieldExtraUpdateRequestAssembler {

    @JvmStatic
    fun toModel(request: FieldExtraUpdateRequest): FieldExtraModel {
        ValidationException.checkNotNull(request.id, FieldExtraUpdateRequest.Fields.id)
        ValidationException.checkNotNull(request.fieldId, FieldExtraUpdateRequest.Fields.fieldId)
        ValidationException.checkNotNull(request.name, FieldExtraUpdateRequest.Fields.fieldId)
        ValidationException.checkFalse(request.value == null && request.quantity == null, "")
        return FieldExtraModel(
            id = request.id!!,
            fieldId = request.fieldId!!,
            name = request.name!!,
            description = request.description,
            value = request.value,
            quantity = request.quantity
        )
    }

}