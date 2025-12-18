-- Source: FieldEntity.kt
-- JPA name: Field.ListAvailable (Sp_Sel_ListAvailableField)
-- Parameters: IN _date DATETIME, IN _startHour DATETIME
-- This returns fields that have available schedules (no reservation) for the given date/time window.

DELIMITER $$
CREATE PROCEDURE Sp_Sel_ListAvailableField(
  IN _date DATETIME,
  IN _startHour DATETIME
)
BEGIN
  SELECT DISTINCT f.IdFld, f.IdLct, f.IdDvs, f.NamFld, f.PrcxHr, f.PhtFld, f.NghtStHr, f.NghtPrcxHr
  FROM `Field` f
  JOIN `Schedule` s ON f.IdFld = s.IdFld
  WHERE s.DtSch = DATE(_date)
    AND ( _startHour IS NULL OR TIME(s.StHrSch) >= TIME(_startHour) )
    AND s.IdRsv IS NULL
    AND s.IndLck = 0;
END$$
DELIMITER ;

