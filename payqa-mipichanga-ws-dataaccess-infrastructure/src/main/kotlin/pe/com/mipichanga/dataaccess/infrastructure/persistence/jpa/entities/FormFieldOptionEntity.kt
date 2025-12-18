package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import java.io.Serializable
import javax.persistence.*

@Entity(name = "formFieldOption")
@Table(name = "FormFieldOption")
open class FormFieldOptionEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdFrmFldOpt")
    open var id: Int? = null,

    @ManyToOne
    @JoinColumn(name = "IdFrmFld")
    open var field: FormFieldEntity? = null,

    @Column(name = "ValFrmFldOpt")
    open var value: String = "",

    @Column(name = "DscFrmFldOpt")
    open var description: String = ""

) : Serializable