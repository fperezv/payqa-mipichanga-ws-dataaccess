package pe.com.mipichanga.dataaccess.domain.rr.request.field.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.utils.common.DateUtils
import dev.payqa.scaffolding.utils.common.enums.DateFormat
import pe.com.mipichanga.dataaccess.domain.rr.request.field.FieldAvailableRequest
import java.text.SimpleDateFormat
import java.util.*

object FieldAvailableRequestAssembler {

    @JvmStatic
    fun toDate(request: FieldAvailableRequest): Date {
        ValidationException.checkNotEmpty(request.date, FieldAvailableRequest.Fields.date)
        return SimpleDateFormat("yyyyMMdd").parse(request.date!!)
    }

    @JvmStatic
    fun toHours(request: FieldAvailableRequest): List<String> {
        ValidationException.checkNotNull(request.hours, FieldAvailableRequest.Fields.hours)

        val hourRegex = Regex("[0-9][0-9]:[0-9][0-9] - [0-9][0-9]:[0-9][0-9]")
        request.hours!!.forEachIndexed { index, hour ->
            ValidationException.checkTrue(hourRegex.matches(hour), "Invalid hour $hour at position $index into hours")
        }

        return request.hours!!.map {
            val line = it.indexOf(" - ")
            it.substring(0, line)
        }
    }

}