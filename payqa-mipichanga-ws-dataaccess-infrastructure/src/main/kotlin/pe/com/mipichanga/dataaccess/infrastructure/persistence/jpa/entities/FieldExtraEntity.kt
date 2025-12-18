package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import org.springframework.data.annotation.LastModifiedDate
import java.util.*
import javax.persistence.*

@NamedNativeQueries(
    NamedNativeQuery(
        name = "FieldExtra.DeleteByField",
        query = "Delete From FieldExtra Where IdFld = ?"
    )
)

@Entity(name = "fieldExtra")
@Table(name = "FieldExtra")
open class FieldExtraEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdExt")
    open var id: Int = 0,

    @Column(name = "IdFld")
    open var fieldId: Int = 0,

    @Column(name = "NamExt")
    open var name: String = "",

    @Column(name = "DescExt")
    open var description: String? = null,

    @Column(name = "ValExt")
    open var value: String? = null,

    @Column(name = "CntExt")
    open var quantity: Int? = null,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTCre", insertable = false, updatable = false)
    open var createDate: Date? = null,

    @LastModifiedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTUpd", insertable = false)
    open var updateDate: Date? = null

)