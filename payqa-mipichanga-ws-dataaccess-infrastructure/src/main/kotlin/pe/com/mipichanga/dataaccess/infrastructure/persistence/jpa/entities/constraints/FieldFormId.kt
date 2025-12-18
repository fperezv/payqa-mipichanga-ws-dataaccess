package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.constraints

import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FieldEntity
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FormFieldEntity
import java.io.Serializable

open class FieldFormId(

    open var field: FieldEntity? = null,

    open var formField: FormFieldEntity? = null

) : Serializable