package pe.com.mipichanga.dataaccess.domain.rr.request.information.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.InformationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.information.InformationUpdateRequest

object InformationUpdateRequestAssembler {

    @JvmStatic
    fun toModel(request: InformationUpdateRequest): InformationModel {
        ValidationException.checkNotEmpty(request.code, InformationUpdateRequest.Fields.code)
        ValidationException.checkNotEmpty(request.name, InformationUpdateRequest.Fields.name)
        ValidationException.checkNotEmpty(request.description, InformationUpdateRequest.Fields.description)
        return InformationModel(
            code = request.code!!,
            name = request.name!!,
            description = request.description!!
        )
    }

}