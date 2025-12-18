package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import java.io.Serializable
import java.math.BigDecimal
import java.math.BigInteger
import java.util.*
import javax.persistence.*

@NamedStoredProcedureQueries(
    NamedStoredProcedureQuery(
        name = "Location.Paginate",
        procedureName = "Sp_Sel_PaginateLocation",
        parameters = [
            StoredProcedureParameter(name = "_page", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_size", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortOrder", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortColumn", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_filter", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_total", type = Long::class, mode = ParameterMode.OUT)
        ],
        resultClasses = [LocationEntity::class]
    ),
    NamedStoredProcedureQuery(
        name = "Location.PaginateByCreateUser",
        procedureName = "Sp_Sel_PaginateLocationByCreateUser",
        parameters = [
            StoredProcedureParameter(name = "_page", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_size", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortOrder", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortColumn", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_filter", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_createUserId", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_total", type = Long::class, mode = ParameterMode.OUT)
        ],
        resultClasses = [LocationEntity::class]
    )
)

@Entity(name = "location")
@Table(name = "Location")
open class LocationEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdLct")
    open var id: Int = 0,

    @Column(name = "NamLct")
    open var name: String = "",

    @ManyToOne
    @JoinColumn(name = "IdDst")
    open var district: DistrictEntity? = null,

    @Column(name = "AddrsLct")
    open var address: String? = null,

    @Column(name = "LatLct")
    open var latitude: BigDecimal? = null,

    @Column(name = "LngLct")
    open var longitude: BigDecimal? = null,

    @Column(name = "Flds", insertable = false, updatable = false)
    open var fields: BigInteger? = null,

    @Column(name = "IndAct")
    open var active: Boolean = true,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTPub")
    open var publicationDate: Date? = null,

    @Column(name = "UsrCre", updatable = false)
    open var createUserId: Int? = null,

    @CreatedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTCre", insertable = false, updatable = false)
    open var createDate: Date? = null,

    @Column(name = "UsrUpd", insertable = false)
    open var updateUserId: Int? = null,

    @LastModifiedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTUpd", insertable = false)
    open var updateDate: Date? = null

) : Serializable