-- Source: FieldEntity.kt
-- NamedNativeQuery name: Field.UpdatePhoto
-- Original query: Update Field Set PhtFld = ? Where IdFld = ?
-- This file provides both a parameterized UPDATE statement and an optional wrapper procedure.

-- Simple parametrized UPDATE (use with your DB client or from application code):
-- Parameters: @photo (VARCHAR), @fieldId (INT)
UPDATE `Field` SET PhtFld = @photo WHERE IdFld = @fieldId;

-- Optional stored procedure wrapper
DELIMITER $$
CREATE PROCEDURE Sp_Upd_FieldPhoto(
  IN _photo VARCHAR(1024),
  IN _fieldId INT
)
BEGIN
  UPDATE `Field` SET PhtFld = _photo WHERE IdFld = _fieldId;
  SELECT ROW_COUNT() AS affected_rows;
END$$
DELIMITER ;

