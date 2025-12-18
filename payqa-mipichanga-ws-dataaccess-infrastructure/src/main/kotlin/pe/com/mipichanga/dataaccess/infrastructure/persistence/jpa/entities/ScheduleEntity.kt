package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import org.springframework.data.annotation.CreatedDate
import java.math.BigInteger
import java.util.*
import javax.persistence.*

@NamedNativeQueries(
    NamedNativeQuery(
        name = "Schedule.ToggleNative",
        query = "Update Schedule Set IndLck = Case When IndLck = 1 Then 0 Else 1 End Where IdFld = ? And DtSch = ? And StHrSch = ? And EdHrSch = ?"
    ),
    NamedNativeQuery(
        name = "Schedule.DeleteByField",
        query = "Delete From Schedule Where IdFld = ?"
    )
)

@NamedStoredProcedureQueries(
    NamedStoredProcedureQuery(
        name = "Schedule.ListAvailableHours",
        procedureName = "Sp_Sel_ListAvailableHours",
        parameters = [
            StoredProcedureParameter(name = "_date", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_hour", type = String::class, mode = ParameterMode.IN)
        ]
    ),
    NamedStoredProcedureQuery(
        name = "Schedule.ListAvailableHoursByField",
        procedureName = "Sp_Sel_ListAvailableHoursByField",
        parameters = [
            StoredProcedureParameter(name = "_date", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_hour", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_fieldId", type = Int::class, mode = ParameterMode.IN)
        ]
    ),
    NamedStoredProcedureQuery(
        name = "Schedule.Toggle",
        procedureName = "Sp_Upd_ToggleSchedule",
        parameters = [
            StoredProcedureParameter(name = "_fieldId", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_date", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_startHour", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_endHour", type = String::class, mode = ParameterMode.IN)
        ]
    )
)

@Entity(name = "schedule")
@Table(name = "Schedule")
open class ScheduleEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdSch")
    open var id: BigInteger = BigInteger.ZERO,

    @ManyToOne
    @JoinColumn(name = "IdFld")
    open var field: FieldEntity? = null,

    @Column(name = "DtSch")
    open var date: String? = null,

    @Column(name = "StHrSch")
    open var startHour: String? = null,

    @Column(name = "EdHrSch")
    open var endHour: String? = null,

    @Column(name = "IdRsv")
    open var reserveId: BigInteger? = null,

    @Column(name = "IndLck")
    open var locked: Boolean = false,

    @Column(name = "DvsAvlb")
    open var divisionsAvailable: Boolean = false,

    @CreatedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTCre")
    open var createDate: Date? = null

)