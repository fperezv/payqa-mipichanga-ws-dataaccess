package pe.com.mipichanga.dataaccess.domain.rr.response.schedule

import dev.payqa.scaffolding.apicrud.design.rest.rr.response.Response

data class Hours(
    val hours: List<String> = mutableListOf()
) : Response() {

    companion object {
        @JvmStatic
        fun of(hours: List<String>) = Hours(hours)
    }

}