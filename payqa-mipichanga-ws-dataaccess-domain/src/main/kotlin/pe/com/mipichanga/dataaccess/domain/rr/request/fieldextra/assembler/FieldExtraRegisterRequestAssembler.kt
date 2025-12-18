package pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.FieldExtraModel
import pe.com.mipichanga.dataaccess.domain.models.FieldModel
import pe.com.mipichanga.dataaccess.domain.rr.request.fieldextra.FieldExtraRegisterRequest

object FieldExtraRegisterRequestAssembler {

    @JvmStatic
    fun toModel(request: FieldExtraRegisterRequest): FieldExtraModel {
        ValidationException.checkNotNull(request.fieldId, FieldExtraRegisterRequest.Fields.fieldId)
        ValidationException.checkNotNull(request.name, FieldExtraRegisterRequest.Fields.fieldId)
        ValidationException.checkFalse(request.value == null && request.quantity == null, "")
        return FieldExtraModel(
            fieldId = request.fieldId!!,
            name = request.name!!,
            description = request.description,
            value = request.value,
            quantity = request.quantity
        )
    }

}