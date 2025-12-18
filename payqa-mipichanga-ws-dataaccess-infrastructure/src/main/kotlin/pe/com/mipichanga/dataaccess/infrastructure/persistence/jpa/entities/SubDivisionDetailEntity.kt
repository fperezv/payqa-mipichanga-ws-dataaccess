package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import java.math.BigDecimal
import javax.persistence.*

@Entity(name = "subDivisionDetail")
@Table(name = "SubDivisionDetail")
open class SubDivisionDetailEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdSbDvsDt")
    open var id: Int = 0,

    @ManyToOne
    @JoinColumns(
        JoinColumn(name = "CdSbDvs"),
        JoinColumn(name = "IdFld")
    )
    open var subDivision: SubDivisionEntity? = null,

    @Column(name = "IdSbFld")
    open var fieldId: Int = 0,

    @ManyToOne
    @JoinColumn(name = "IdDvs")
    open var division: DivisionEntity? = null,

    @Column(name = "PrcDvs")
    open var percentage: BigDecimal? = null

)