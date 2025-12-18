package pe.com.mipichanga.dataaccess.domain.rr.request.district.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.DistrictModel
import pe.com.mipichanga.dataaccess.domain.rr.request.district.DistrictUpdateRequest

object DistrictUpdateRequestAssembler {

    @JvmStatic
    fun toModel(request: DistrictUpdateRequest): DistrictModel {
        ValidationException.checkNotNull(request.id, DistrictUpdateRequest.Fields.id)
        ValidationException.checkNotEmpty(request.name, DistrictUpdateRequest.Fields.name)
        return DistrictModel(
            id = request.id!!,
            name = request.name!!
        )
    }

}