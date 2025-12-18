package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import org.springframework.data.annotation.LastModifiedDate
import java.util.*
import javax.persistence.*

@Entity(name = "information")
@Table(name = "Information")
open class InformationEntity(

    @Id
    @Column(name = "CodInf")
    open var code: String = "",

    @Column(name = "NamInf")
    open var name: String = "",

    @Column(name = "DscInf")
    open var description: String? = null,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTCre", insertable = false, updatable = false)
    open var createDate: Date? = null,

    @LastModifiedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTUpd", insertable = false)
    open var updateDate: Date? = null

)