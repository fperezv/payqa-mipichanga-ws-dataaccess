package pe.com.mipichanga.dataaccess.domain.rr.request.information.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.InformationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.information.InformationRegisterRequest

object InformationRegisterRequestAssembler {

    @JvmStatic
    fun toModel(request: InformationRegisterRequest): InformationModel {
        ValidationException.checkNotEmpty(request.name, InformationRegisterRequest.Fields.name)
        ValidationException.checkNotEmpty(request.description, InformationRegisterRequest.Fields.description)
        return InformationModel(
            name = request.name!!,
            description = request.description!!
        )
    }

}