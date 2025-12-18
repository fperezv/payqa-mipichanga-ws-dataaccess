package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities

import java.io.Serializable
import java.util.*
import javax.persistence.*

@NamedNativeQueries(
    NamedNativeQuery(
        name = "Tutorial.Reset",
        query = "Delete From Tutorial Where 1 = 1"
    )
)

@Entity(name = "tutorial")
@Table(name = "Tutorial")
open class TutorialEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdTt")
    open var id: Int? = null,

    @ManyToOne
    @JoinColumn(name = "IdCnt")
    open var content: ContentEntity? = null,

    @Column(name = "PstTt")
    open var position: Int = 0,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTCre")
    open var createDate: Date? = null

) : Serializable