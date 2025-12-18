package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.constraints.FieldFormId
import java.io.Serializable
import javax.persistence.*

@Entity(name = "fieldForm")
@Table(name = "FieldForm")
@IdClass(FieldFormId::class)
open class FieldFormEntity(

    @Id
    @ManyToOne
    @JoinColumn(name = "IdFld")
    open var field: FieldEntity? = null,

    @Id
    @ManyToOne
    @JoinColumn(name = "IdFrmFld")
    open var formField: FormFieldEntity? = null,

    @Column(name = "SlcVal")
    open var selectedValue: String? = null,

    @Column(name = "SlcDsc")
    open var selectedDescription: String? = null

) : Serializable