package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import java.io.Serializable
import java.util.*
import javax.persistence.*

@NamedNativeQueries(
    NamedNativeQuery(
        name = "Notification.ListByCustomer",
        query = "Select ntf.IdNtf, ntf.DscNtf, ntf.IndAct, ntf.DaTPub, ntf.DaTCre From Notification ntf " +
                "Where ntf.IndAct = 1 And IfNull(DaTPub, DaTCre) > (Select DatLstNtf From Customer Where IdCst = ?)",
        resultClass = NotificationEntity::class
    ),
    NamedNativeQuery(
        name = "Notification.Enable",
        query = "Update Notification Set IndAct = 1 Where IdNt = ?"
    ),
    NamedNativeQuery(
        name = "Notification.Disable",
        query = "Update Notification Set IndAct = 0 Where IdNt = ?"
    )
)

@Entity(name = "notification")
@Table(name = "Notification")
open class NotificationEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdNtf")
    open var id: Int = 0,

    @Column(name = "DscNtf")
    open var description: String = "",

    @Column(name = "IndAct")
    open var active: Boolean = false,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTPub")
    open var publicationDate: Date? = null,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTCre", insertable = false, updatable = false)
    open var createDate: Date? = null

) : Serializable