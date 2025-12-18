package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.constraints

import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FormFieldEntity
import java.io.Serializable

open class FormRelationshipId(

    open var type: Int = 0,

    open var formField: FormFieldEntity? = null

) : Serializable