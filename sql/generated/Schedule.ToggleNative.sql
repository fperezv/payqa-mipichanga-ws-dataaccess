-- Source: ScheduleEntity.kt
-- NamedNativeQuery name: Schedule.ToggleNative
-- Original query: Update Schedule Set IndLck = Case When IndLck = 1 Then 0 Else 1 End Where IdFld = ? And DtSch = ? And StHrSch = ? And EdHrSch = ?

-- Parametrized UPDATE (use variables @fieldId, @date, @stHour, @edHour):
UPDATE `Schedule` SET IndLck = CASE WHEN IndLck = 1 THEN 0 ELSE 1 END
WHERE IdFld = @fieldId AND DtSch = @date AND StHrSch = @stHour AND EdHrSch = @edHour;

-- Optional stored procedure wrapper
DELIMITER $$
CREATE PROCEDURE Sp_Upd_ToggleSchedule_Native(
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

