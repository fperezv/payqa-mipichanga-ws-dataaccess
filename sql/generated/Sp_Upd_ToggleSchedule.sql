-- Source: ScheduleEntity.kt
-- JPA name: Schedule.Toggle (Sp_Upd_ToggleSchedule)
-- Parameters: IN _fieldId INT, IN _date VARCHAR(50), IN _startHour VARCHAR(50), IN _endHour VARCHAR(50)
-- This procedure toggles IndLck for a schedule record matching the provided keys.

DELIMITER $$
CREATE PROCEDURE Sp_Upd_ToggleSchedule(
  IN _fieldId INT,
  IN _date VARCHAR(50),
  IN _startHour VARCHAR(50),
  IN _endHour VARCHAR(50)
)
BEGIN
  UPDATE `Schedule` SET IndLck = CASE WHEN IndLck = 1 THEN 0 ELSE 1 END
  WHERE IdFld = _fieldId AND DtSch = _date AND StHrSch = _startHour AND EdHrSch = _endHour;
  SELECT ROW_COUNT() AS affected_rows;
END$$
DELIMITER ;

