Stored Procedures and Native Queries discovered in payqa-mipichanga-ws-dataaccess

Scanned files:
- payqa-mipichanga-ws-dataaccess-infrastructure/src/main/kotlin/pe/com/mipichanga/dataaccess/infrastructure/persistence/jpa/entities/LocationEntity.kt
- payqa-mipichanga-ws-dataaccess-infrastructure/src/main/kotlin/pe/com/mipichanga/dataaccess/infrastructure/persistence/jpa/entities/FieldEntity.kt
- payqa-mipichanga-ws-dataaccess-infrastructure/src/main/kotlin/pe/com/mipichanga/dataaccess/infrastructure/persistence/jpa/entities/ScheduleEntity.kt

Generated SQL scripts (path => JPA logical name -> DB procedure/name):
- Sp_Sel_PaginateLocation.sql => Location.Paginate -> Sp_Sel_PaginateLocation
- Sp_Sel_PaginateLocationByCreateUser.sql => Location.PaginateByCreateUser -> Sp_Sel_PaginateLocationByCreateUser
- Field.UpdatePhoto.sql => NamedNativeQuery Field.UpdatePhoto (UPDATE `Field` SET PhtFld = ? WHERE IdFld = ?)
- Field.UpdateFlag.sql => NamedNativeQuery Field.UpdateFlag (UPDATE `Field` SET IndUpd = ? WHERE IdFld = ?)
- Field.IsFavorite.sql => NamedNativeQuery Field.IsFavorite (SELECT Count(*) > 0 ...)
- Field.IsAvailable.sql => NamedNativeQuery Field.IsAvailable (SELECT Count(*) > 0 ...)
- Sp_Sel_PaginateField.sql => Field.Paginate -> Sp_Sel_PaginateField
- Sp_Sel_PaginateFieldByDistrict.sql => Field.PaginateByDistrict -> Sp_Sel_PaginateFieldByDistrict
- Sp_Sel_PaginateFieldByCreateUser.sql => Field.PaginateByCreateUser -> Sp_Sel_PaginateFieldByCreateUser
- Sp_Sel_ListAvailableField.sql => Field.ListAvailable -> Sp_Sel_ListAvailableField
- Sp_Sel_ListFavoriteFieldByCustomer.sql => Field.ListFavoriteByCustomer -> Sp_Sel_ListFavoriteFieldByCustomer
- Schedule.ToggleNative.sql => NamedNativeQuery Schedule.ToggleNative (UPDATE Schedule SET IndLck = CASE ...)
- Schedule.DeleteByField.sql => NamedNativeQuery Schedule.DeleteByField (DELETE FROM Schedule WHERE IdFld = ?)
- Sp_Sel_ListAvailableHours.sql => Schedule.ListAvailableHours -> Sp_Sel_ListAvailableHours
- Sp_Sel_ListAvailableHoursByField.sql => Schedule.ListAvailableHoursByField -> Sp_Sel_ListAvailableHoursByField
- Sp_Upd_ToggleSchedule.sql => Schedule.Toggle -> Sp_Upd_ToggleSchedule

Assumptions and notes:
- Database dialect inferred as MySQL (usage of IfNull(), Hour()).
- Java/Kotlin -> MySQL type mappings used:
  - Int -> INT
  - Long/BigInteger -> BIGINT
  - String -> VARCHAR(255) or VARCHAR(50) for time/date as string
  - BigDecimal -> DECIMAL(10,2)
  - Date with TemporalType.TIMESTAMP -> DATETIME
  - Date with TemporalType.TIME -> TIME
  - Boolean -> TINYINT(1)
- For procedures with a _filter parameter, the generated SQL applies simple "LIKE '%filter%'" over probable textual columns (e.g., NamFld, AddrsLct). You should adapt the WHERE clause to the real filtering logic in your application.
- Some generated procedures use dynamic SQL and prepared statements to allow flexible ORDER BY and optional filter parameters. Review for SQL injection risks if any filter or sort inputs are uncontrolled. Prefer validating/whitelisting sort columns and orders in application code.
- Relationship joins (e.g., Field -> Location -> District) are included conservatively when the stored procedure name implied filtering by district. Columns from joined tables were limited to necessary filters; expand as needed.
- Some NativeQueries returned boolean expressions (Count(*) > 0). In MySQL these are expressed as SELECT (COUNT(*) > 0) AS flag (0/1).

Next steps you might want:
- Review and refine filter columns, sort column whitelists and string/date parameter types.
- Run the generated SQL in a test DB to validate syntax and adjust types/lengths.
- Optionally add CREATE INDEX statements if pagination queries require it.

If you want, I can:
- Run a quick SQL syntax check using the mysql client (if you provide DB access or a dump), or
- Adjust VARCHAR lengths and DECIMAL precision per your DB schema, or
- Generate corresponding Flyway/Liquibase migration files.


