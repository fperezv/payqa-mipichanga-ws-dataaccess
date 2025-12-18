package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.constraints

import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FieldEntity
import java.io.Serializable
import javax.persistence.Column
import javax.persistence.Embeddable

@Embeddable
open class SubDivisionId(

    @Column(name = "CdSbDvs")
    open var code: String? = null,

    @Column(name = "IdFld")
    open var fieldId: Int? = null

) : Serializable