-- Source: ScheduleEntity.kt
-- NamedNativeQuery name: Schedule.DeleteByField
-- Original query: Delete From Schedule Where IdFld = ?

-- Parametrized DELETE:
DELETE FROM `Schedule` WHERE IdFld = @fieldId;

DELIMITER $$
CREATE PROCEDURE Sp_Del_ScheduleByField(
  IN _fieldId INT
)
BEGIN
  DELETE FROM `Schedule` WHERE IdFld = _fieldId;
  SELECT ROW_COUNT() AS affected_rows;
END$$
DELIMITER ;

