package pe.com.mipichanga.dataaccess.domain.rr.request.district.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.DistrictModel
import pe.com.mipichanga.dataaccess.domain.rr.request.district.DistrictRegisterRequest

object DistrictRegisterRequestAssembler {

    @JvmStatic
    fun toModel(request: DistrictRegisterRequest): DistrictModel {
        ValidationException.checkNotEmpty(request.name, DistrictRegisterRequest.Fields.name)
        return DistrictModel(
            name = request.name!!
        )
    }

}