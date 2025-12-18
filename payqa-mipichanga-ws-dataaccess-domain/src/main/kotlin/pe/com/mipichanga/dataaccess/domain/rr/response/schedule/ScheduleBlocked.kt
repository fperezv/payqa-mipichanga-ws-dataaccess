package pe.com.mipichanga.dataaccess.domain.rr.response.schedule

import dev.payqa.scaffolding.apicrud.design.rest.rr.response.Response
import java.math.BigInteger

data class ScheduleBlocked(

    val reserveId: BigInteger = BigInteger.ZERO,
    val date: String = "",
    val startHour: String = "",
    val endHour: String = "",
    var customerName: String = ""

) : Response()
