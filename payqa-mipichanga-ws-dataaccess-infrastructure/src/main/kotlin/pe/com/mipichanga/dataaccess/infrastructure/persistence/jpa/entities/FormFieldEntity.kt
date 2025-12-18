package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import java.io.Serializable
import javax.persistence.*

@Entity(name = "formField")
@Table(name = "FormField")
open class FormFieldEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdFrmFld")
    open var id: Int = 0,

    @Column(name = "TpFrmFld")
    open var type: Int = 0,

    @OneToMany(mappedBy = "field")
    open var options: MutableList<FormFieldOptionEntity>? = null

) : Serializable
