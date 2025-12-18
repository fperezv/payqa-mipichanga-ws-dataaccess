package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.constraints.SubDivisionId
import java.io.Serializable
import javax.persistence.*

@Entity(name = "subDivision")
@Table(name = "SubDivision")
open class SubDivisionEntity(

    @EmbeddedId
    open var id: SubDivisionId? = null,

    @Column(name = "CdSbDvs", insertable = false, updatable = false)
    open var code: String = "",

    @Column(name = "IdFld", insertable = false, updatable = false)
    open var fieldId: Int = 0,

    @OneToMany(
        mappedBy = "subDivision",
        fetch = FetchType.LAZY,
        cascade = [CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE]
    )
    open var detail: MutableList<SubDivisionDetailEntity> = mutableListOf()

) : Serializable