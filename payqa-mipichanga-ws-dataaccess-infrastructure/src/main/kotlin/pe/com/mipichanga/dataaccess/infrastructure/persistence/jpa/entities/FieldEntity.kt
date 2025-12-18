package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import java.math.BigDecimal
import java.util.*
import javax.persistence.*

@NamedNativeQueries(
    NamedNativeQuery(
        name = "Field.UpdatePhoto",
        query = "Update Field Set PhtFld = ? Where IdFld = ?"
    ),
    NamedNativeQuery(
        name = "Field.UpdateFlag",
        query = "Update Field Set IndUpd = ? Where IdFld = ?"
    ),
    NamedNativeQuery(
        name = "Field.IsFavorite",
        query = "Select Count(*) > 0 " +
                "From Field fld Inner Join Rating rt On rt.IdFld = fld.IdFld " +
                "Where rt.IdCst = ? And rt.IdFld = ? And rt.IndFv = true"
    ),
    NamedNativeQuery(
        name = "Field.IsAvailable",
        query = "Select Count(*) > 0 " +
                "From Field fld Inner Join Schedule sch On fld.IdFld = sch.IdFld " +
                "Where fld.IdFld = ? And sch.DtSch Between (IfNull(?, sch.DtSch) And IfNull(?, sch.DtSch)) And Hour(sch.StHrSch) = ? And sch.IdRsv Is not null"
    )
)

@NamedStoredProcedureQueries(
    NamedStoredProcedureQuery(
        name = "Field.Paginate",
        procedureName = "Sp_Sel_PaginateField",
        parameters = [
            StoredProcedureParameter(name = "_page", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_size", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortOrder", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortColumn", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_filter", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_total", type = Long::class, mode = ParameterMode.OUT)
        ],
        resultClasses = [FieldEntity::class]
    ),
    NamedStoredProcedureQuery(
        name = "Field.PaginateByDistrict",
        procedureName = "Sp_Sel_PaginateFieldByDistrict",
        parameters = [
            StoredProcedureParameter(name = "_page", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_size", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortOrder", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortColumn", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_filter", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_districtId", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_total", type = Long::class, mode = ParameterMode.OUT)
        ],
        resultClasses = [FieldEntity::class]
    ),
    NamedStoredProcedureQuery(
        name = "Field.PaginateByCreateUser",
        procedureName = "Sp_Sel_PaginateFieldByCreateUser",
        parameters = [
            StoredProcedureParameter(name = "_page", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_size", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortOrder", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortColumn", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_filter", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_createUserId", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_total", type = Long::class, mode = ParameterMode.OUT)
        ],
        resultClasses = [FieldEntity::class]
    ),
    NamedStoredProcedureQuery(
        name = "Field.ListAvailable",
        procedureName = "Sp_Sel_ListAvailableField",
        parameters = [
            StoredProcedureParameter(name = "_date", type = Date::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_startHour", type = Date::class, mode = ParameterMode.IN)
        ],
        resultClasses = [FieldEntity::class]
    ),
    NamedStoredProcedureQuery(
        name = "Field.ListFavoriteByCustomer",
        procedureName = "Sp_Sel_ListFavoriteFieldByCustomer",
        parameters = [
            StoredProcedureParameter(name = "_customerId", type = Int::class, mode = ParameterMode.IN)
        ],
        resultClasses = [FieldEntity::class]
    )
)
@Entity(name = "field")
@Table(name = "Field")
open class FieldEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdFld")
    open var id: Int = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IdLct")
    open var location: LocationEntity? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IdDvs")
    open var division: DivisionEntity? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IdMtFld ")
    open var material: MaterialFieldEntity? = null,

    @Column(name = "NmbFld")
    open var number: Int? = null,

    @Column(name = "NamFld")
    open var name: String? = null,

    @Column(name = "PrcxHr")
    open var pricePerHour: BigDecimal? = null,

    @Column(name = "PhtFld", updatable = false)
    open var photo: String? = null,

    @Temporal(TemporalType.TIME)
    @Column(name = "NghtStHr")
    open var nightStartHour: Date? = null,

    @Column(name = "NghtPrcxHr")
    open var nightPricePerHour: BigDecimal? = null,

    @Column(name = "RtFld", insertable = false, updatable = false)
    open var rating: BigDecimal = BigDecimal(0.0),

    @Column(name = "IdMainFld")
    open var mainFieldId: Int? = null,

    @Column(name = "IndAct")
    open var active: Boolean = true,

    @Column(name = "IndUpd", updatable = false)
    open var isUpdating: Boolean = false,

    @OneToMany(mappedBy = "fieldId", cascade = [CascadeType.REMOVE])
    open var extras: MutableList<FieldExtraEntity>? = null,

    @OneToMany(mappedBy = "field", cascade = [CascadeType.REMOVE])
    open var schedule: MutableList<ScheduleEntity>? = null,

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

)