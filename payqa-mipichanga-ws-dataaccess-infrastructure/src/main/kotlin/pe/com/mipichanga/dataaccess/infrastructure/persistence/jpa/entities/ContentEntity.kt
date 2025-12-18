package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import java.math.BigInteger
import java.util.*
import javax.persistence.*

@Entity(name = "content")
@Table(name = "Content")
open class ContentEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdCnt")
    open var id: BigInteger = BigInteger.ZERO,

    @Column(name = "PthCnt")
    open var path: String = "",

    @Column(name = "IndAct", insertable = false)
    open var active: Boolean = true,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTCre", insertable = false, updatable = false)
    open var createDate: Date? = null

)