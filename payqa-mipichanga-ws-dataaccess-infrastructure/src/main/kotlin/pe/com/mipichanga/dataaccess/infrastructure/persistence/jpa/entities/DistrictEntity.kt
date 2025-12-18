package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import org.springframework.data.annotation.LastModifiedDate
import java.io.Serializable
import java.util.*
import javax.persistence.*

@Entity(name = "district")
@Table(name = "District")
open class DistrictEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdDst")
    open var id: Int = 0,

    @Column(name = "NamDst")
    open var name: String = "",

    @Column(name = "IndAct", insertable = false)
    open var active: Boolean = true,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTCre", insertable = false, updatable = false)
    open var createDate: Date? = null,

    @LastModifiedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTUpd", insertable = false)
    open var updateDate: Date? = null

) : Serializable