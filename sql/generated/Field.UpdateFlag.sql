-- Source: FieldEntity.kt
-- NamedNativeQuery name: Field.UpdateFlag
-- Original query: Update Field Set IndUpd = ? Where IdFld = ?

-- Parametrized UPDATE:
UPDATE `Field` SET IndUpd = @flag WHERE IdFld = @fieldId;

DELIMITER $$
CREATE PROCEDURE Sp_Upd_FieldFlag(
  IN _flag TINYINT(1),
  IN _fieldId INT
)
BEGIN
  UPDATE `Field` SET IndUpd = _flag WHERE IdFld = _fieldId;
  SELECT ROW_COUNT() AS affected_rows;
END$$
DELIMITER ;

