package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.constraints.FormRelationshipId
import java.io.Serializable
import javax.persistence.*

@Entity(name = "formRelationship")
@Table(name = "FormRelationship")
@IdClass(FormRelationshipId::class)
open class FormRelationshipEntity(

    @Id
    @Column(name = "TpFrmRlt")
    open var type: Int = 0,

    @Id
    @ManyToOne
    @JoinColumn(name = "IdFrmFld")
    open var formField: FormFieldEntity? = null

) : Serializable