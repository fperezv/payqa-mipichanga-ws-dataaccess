-- Source: ScheduleEntity.kt
-- JPA name: Schedule.ListAvailableHours (Sp_Sel_ListAvailableHours)
-- Parameters: IN _date VARCHAR(50), IN _hour VARCHAR(50)
-- Returns start hours available for the given date and (optionally) hour filter.

DELIMITER $$
CREATE PROCEDURE Sp_Sel_ListAvailableHours(
  IN _date VARCHAR(50),
  IN _hour VARCHAR(50)
)
BEGIN
  SELECT DISTINCT s.StHrSch
  FROM `Schedule` s
  WHERE s.DtSch = _date
    AND s.IdRsv IS NULL
    AND s.IndLck = 0
    AND (_hour IS NULL OR _hour = '' OR HOUR(s.StHrSch) = CAST(_hour AS UNSIGNED));
END$$
DELIMITER ;

