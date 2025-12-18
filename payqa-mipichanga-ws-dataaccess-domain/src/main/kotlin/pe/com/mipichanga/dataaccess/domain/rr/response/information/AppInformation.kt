package pe.com.mipichanga.dataaccess.domain.rr.response.information

import dev.payqa.scaffolding.apicrud.design.rest.rr.response.Response

data class AppInformation(

    var terms: String,
    var politic: String,
    var cancel: String,
    var contact: String,
    var affiliate: String

) : Response()