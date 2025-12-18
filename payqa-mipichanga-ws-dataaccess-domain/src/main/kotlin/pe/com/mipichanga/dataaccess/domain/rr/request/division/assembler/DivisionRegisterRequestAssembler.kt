package pe.com.mipichanga.dataaccess.domain.rr.request.division.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.DivisionModel
import pe.com.mipichanga.dataaccess.domain.rr.request.division.DivisionRegisterRequest

object DivisionRegisterRequestAssembler {

    @JvmStatic
    fun toModel(request: DivisionRegisterRequest): DivisionModel {
        ValidationException.checkNotNull(request.quantity, DivisionRegisterRequest.Fields.quantity)
        ValidationException.checkNotEmpty(request.name, DivisionRegisterRequest.Fields.name)
        return DivisionModel(
            quantity = request.quantity!!,
            name = request.name!!,
            description = request.description
        )
    }

}