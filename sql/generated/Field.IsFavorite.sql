-- Source: FieldEntity.kt
-- NamedNativeQuery name: Field.IsFavorite
-- Original query intent:
-- Select Count(*) > 0 From Field fld Inner Join Rating rt On rt.IdFld = fld.IdFld Where rt.IdCst = ? And rt.IdFld = ? And rt.IndFv = true

-- Parameters: @customerId INT, @fieldId INT
SELECT (COUNT(*) > 0) AS IsFavorite
FROM `Field` fld
INNER JOIN `Rating` rt ON rt.IdFld = fld.IdFld
WHERE rt.IdCst = @customerId AND rt.IdFld = @fieldId AND rt.IndFv = 1;

