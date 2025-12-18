package pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.MaterialFieldModel
import pe.com.mipichanga.dataaccess.domain.rr.request.materialfield.MaterialFieldRegisterRequest

object MaterialFieldRegisterRequestAssembler {

    @JvmStatic
    fun toModel(request: MaterialFieldRegisterRequest): MaterialFieldModel {
        ValidationException.checkNotEmpty(request.name, MaterialFieldRegisterRequest.Fields.name)
        return MaterialFieldModel(
            name = request.name!!,
            description = request.description
        )
    }

}