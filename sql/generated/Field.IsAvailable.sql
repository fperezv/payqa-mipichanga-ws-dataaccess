-- Source: FieldEntity.kt
-- NamedNativeQuery name: Field.IsAvailable
-- Original query intent (uses IfNull and Hour functions):
-- Select Count(*) > 0 From Field fld Inner Join Schedule sch On fld.IdFld = sch.IdFld Where fld.IdFld = ? And sch.DtSch Between (IfNull(?, sch.DtSch) And IfNull(?, sch.DtSch)) And Hour(sch.StHrSch) = ? And sch.IdRsv Is not null

-- Parameters: @fieldId INT, @startDate DATETIME (nullable), @endDate DATETIME (nullable), @hour INT
-- This returns whether there is at least one schedule (with a reservation id not null) for the provided hour and date range.
SELECT (COUNT(*) > 0) AS IsAvailable
FROM `Field` fld
INNER JOIN `Schedule` sch ON fld.IdFld = sch.IdFld
WHERE fld.IdFld = @fieldId
  AND sch.IdRsv IS NOT NULL
  AND ( ( @startDate IS NULL AND @endDate IS NULL ) OR (sch.DtSch BETWEEN IFNULL(@startDate, sch.DtSch) AND IFNULL(@endDate, sch.DtSch)) )
  AND HOUR(sch.StHrSch) = @hour;

