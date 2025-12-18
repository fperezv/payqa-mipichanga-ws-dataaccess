package pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.MaterialFieldModel
import pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.MaterialFieldUpdateRequest

object MaterialFieldUpdateRequestAssembler {

    @JvmStatic
    fun toModel(request: MaterialFieldUpdateRequest): MaterialFieldModel {
        ValidationException.checkNotNull(request.id, MaterialFieldUpdateRequest.Fields.id)
        ValidationException.checkNotEmpty(request.name, MaterialFieldUpdateRequest.Fields.name)
        return MaterialFieldModel(
            id = request.id!!,
            name = request.name!!,
            description = request.description
        )
    }

}