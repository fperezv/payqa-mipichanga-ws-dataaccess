-- Source: ScheduleEntity.kt
-- JPA name: Schedule.ListAvailableHoursByField (Sp_Sel_ListAvailableHoursByField)
-- Parameters: IN _date VARCHAR(50), IN _hour VARCHAR(50), IN _fieldId INT

DELIMITER $$
CREATE PROCEDURE Sp_Sel_ListAvailableHoursByField(
  IN _date VARCHAR(50),
  IN _hour VARCHAR(50),
  IN _fieldId INT
)
BEGIN
  SELECT DISTINCT s.StHrSch
  FROM `Schedule` s
  WHERE s.DtSch = _date
    AND s.IdRsv IS NULL
    AND s.IndLck = 0
    AND s.IdFld = _fieldId
    AND (_hour IS NULL OR _hour = '' OR HOUR(s.StHrSch) = CAST(_hour AS UNSIGNED));
END$$
DELIMITER ;

