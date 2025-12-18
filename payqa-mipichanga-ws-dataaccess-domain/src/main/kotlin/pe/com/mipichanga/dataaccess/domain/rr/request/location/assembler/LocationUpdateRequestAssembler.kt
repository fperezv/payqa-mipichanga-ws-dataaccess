package pe.com.mipichanga.dataaccess.domain.rr.request.location.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.DistrictModel
import pe.com.mipichanga.dataaccess.domain.models.LocationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.location.LocationUpdateRequest
import java.util.*

object LocationUpdateRequestAssembler {

    @JvmStatic
    fun toModel(request: LocationUpdateRequest): LocationModel {
        ValidationException.checkNotNull(request.id, LocationUpdateRequest.Fields.id)
        ValidationException.checkNotEmpty(request.name, LocationUpdateRequest.Fields.name)
        ValidationException.checkNotNull(request.districtId, LocationUpdateRequest.Fields.districtId)
        ValidationException.checkNotEmpty(request.address, LocationUpdateRequest.Fields.address)
        ValidationException.checkNotNull(request.active, LocationUpdateRequest.Fields.active)
        ValidationException.checkNotNull(request.updateUserId, LocationUpdateRequest.Fields.updateUserId)
        //ValidationException.checkNotNull(request.latitude, LocationUpdateRequest.Fields.latitude)
        //ValidationException.checkNotNull(request.longitude, LocationUpdateRequest.Fields.longitude)

        request.publicationDate?.let {
            ValidationException.checkTrue(Date(it).after(Date()), "[publicationDate] must be after today")
        }

        return LocationModel(
            id = request.id!!,
            name = request.name!!,
            district = DistrictModel(id = request.districtId!!),
            address = request.address!!,
            latitude = request.latitude,
            longitude = request.longitude,
            active = request.active!!,
            publicationDate = if (request.publicationDate != null && !request.active!!) Date(request.publicationDate!!) else null,
            updateUserId = request.updateUserId!!
        )
    }


}