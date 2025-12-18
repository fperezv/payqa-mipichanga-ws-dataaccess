package pe.com.mipichanga.dataaccess.domain.rr.request.field.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.models.FieldModel
import pe.com.mipichanga.dataaccess.domain.models.SubDivisionModel
import pe.com.mipichanga.dataaccess.domain.rr.request.field.SubDivisionRequest

object SubDivisionRequestAssembler {

    fun toFieldId(request: SubDivisionRequest): Int {
        ValidationException.checkNotNull(request.fieldId, SubDivisionRequest.Fields.fieldId)
        return request.fieldId!!
    }

    fun toDivisionIds(request: SubDivisionRequest): List<Int> {
        ValidationException.checkNotNull(request.divisionIds, SubDivisionRequest.Fields.divisionIds)
        ValidationException.checkTrue(
            request.divisionIds!!.isNotEmpty(),
            "No puede registrar una sub división sin detalle."
        )
        return request.divisionIds!!
    }

    fun toModel(request: SubDivisionRequest): SubDivisionModel {
        ValidationException.checkNotEmpty(request.code, SubDivisionRequest.Fields.code)
        ValidationException.checkNotNull(request.fieldId, SubDivisionRequest.Fields.fieldId)
        ValidationException.checkNotNull(request.divisionIds, SubDivisionRequest.Fields.divisionIds)
        return SubDivisionModel(
            code = request.code,
            fieldId = request.fieldId!!
        )
    }

}