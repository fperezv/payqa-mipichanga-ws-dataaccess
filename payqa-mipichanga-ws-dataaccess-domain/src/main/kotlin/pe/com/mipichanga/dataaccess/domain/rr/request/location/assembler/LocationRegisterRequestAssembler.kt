package pe.com.mipichanga.dataaccess.domain.rr.request.location.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.DistrictModel
import pe.com.mipichanga.dataaccess.domain.models.LocationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.location.LocationRegisterRequest
import java.util.*

object LocationRegisterRequestAssembler {

    @JvmStatic
    fun toModel(request: LocationRegisterRequest): LocationModel {
        ValidationException.checkNotEmpty(request.name, LocationRegisterRequest.Fields.name)
        ValidationException.checkNotNull(request.districtId, LocationRegisterRequest.Fields.districtId)
        ValidationException.checkNotEmpty(request.address, LocationRegisterRequest.Fields.address)
        ValidationException.checkNotNull(request.createUserId, LocationRegisterRequest.Fields.createUserId)
        //ValidationException.checkNotNull(request.latitude, LocationRegisterRequest.Fields.latitude)
        //ValidationException.checkNotNull(request.longitude, LocationRegisterRequest.Fields.longitude)

        request.publicationDate?.let {
            ValidationException.checkTrue(Date(it).after(Date()), "[publicationDate] must be after today")
        }

        return LocationModel(
            name = request.name!!,
            district = DistrictModel(id = request.districtId!!),
            address = request.address!!,
            latitude = request.latitude,
            longitude = request.longitude,
            active = request.active,
            publicationDate = if (request.publicationDate != null && !request.active) Date(request.publicationDate!!) else null,
            createUserId = request.createUserId!!
        )
    }

}