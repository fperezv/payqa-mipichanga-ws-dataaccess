package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.FieldEntity

interface FieldJpaRepository : JpaRepository<FieldEntity, Int>, FieldRepository {

    //@Async
    @Query(
        "Select Distinct fld.IdFld, fld.IdLct, fld.IdDvs, fld.IdMtFld, fld.NmbFld, " +
                "fld.NamFld, fld.PrcxHr, fld.PhtFld, fld.NghtStHr, fld.NghtPrcxHr, " +
                "fld.RtFld, fld.IdMainFld, fld.IndAct, fld.IndUpd, fld.DaTPub, fld.UsrCre, " +
                "fld.DaTCre, fld.UsrUpd, fld.DaTUpd " +
                "From Schedule sch Inner Join AvailableField fld On sch.IdFld = fld.IdFld " +
                "Where sch.DtSch = :date And sch.StHrSch = :startHour And sch.IdRsv Is Null",
        nativeQuery = true
    )
    fun findAllByDateAndStartHourAndMainFieldIdIsNull(
        @Param("date") date: String,
        @Param("startHour") startHour: String
    ): List<FieldEntity>

    @Query(
        "Select Distinct fld.IdFld, fld.IdLct, fld.IdDvs, fld.IdMtFld, fld.NmbFld, " +
                "fld.NamFld, fld.PrcxHr, fld.PhtFld, fld.NghtStHr, fld.NghtPrcxHr, " +
                "fld.RtFld, fld.IdMainFld, fld.IndAct, fld.IndUpd, fld.DaTPub, fld.UsrCre, " +
                "fld.DaTCre, fld.UsrUpd, fld.DaTUpd " +
                "From Schedule sch Inner Join AvailableSubField fld On sch.IdFld = fld.IdFld " +
                "Where sch.DtSch = :date And sch.StHrSch = :startHour And sch.IdRsv Is Null And fld.IdMainFld = :mainFieldId",
        nativeQuery = true
    )
    fun findAllByDateAndStartHourAndMainFieldId(
        @Param("date") date: String,
        @Param("startHour") startHour: String,
        @Param("mainFieldId") mainFieldId: Int
    ): List<FieldEntity>

    fun findAllByLocationId(locationId: Int): List<FieldEntity>

    fun findAllByLocationIdAndActive(locationId: Int, active: Boolean = true): List<FieldEntity>

    fun existsByLocationId(locationId: Int): Boolean

}