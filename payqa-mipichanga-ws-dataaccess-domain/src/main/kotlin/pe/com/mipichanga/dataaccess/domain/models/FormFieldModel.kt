package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model

data class FormFieldModel(

    var id: Int = 0,
    var type: Int = 0,
    var options: List<FormFieldOptionModel>? = null

) : Model()