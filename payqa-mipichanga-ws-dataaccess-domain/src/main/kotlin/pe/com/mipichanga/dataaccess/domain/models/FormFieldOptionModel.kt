package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model

data class FormFieldOptionModel(

    var field: FormFieldModel? = null,
    var value: String = "",
    var description: String = ""

) : Model()