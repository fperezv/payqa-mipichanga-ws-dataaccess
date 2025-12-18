package pe.com.mipichanga.dataaccess.domain.rr.request.division.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.DivisionModel
import pe.com.mipichanga.dataaccess.domain.rr.request.division.DivisionRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.division.DivisionUpdateRequest

object DivisionUpdateRequestAssembler {

    @JvmStatic
    fun toModel(request: DivisionUpdateRequest): DivisionModel {
        ValidationException.checkNotNull(request.id, DivisionUpdateRequest.Fields.id)
        ValidationException.checkNotNull(request.quantity, DivisionUpdateRequest.Fields.quantity)
        ValidationException.checkNotEmpty(request.name, DivisionUpdateRequest.Fields.name)
        return DivisionModel(
            id = request.id!!,
            quantity = request.quantity!!,
            name = request.name!!,
            description = request.description
        )
    }

}