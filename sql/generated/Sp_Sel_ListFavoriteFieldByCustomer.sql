-- Source: FieldEntity.kt
-- JPA name: Field.ListFavoriteByCustomer (Sp_Sel_ListFavoriteFieldByCustomer)
-- Parameters: IN _customerId INT
-- Returns favorite fields for a given customer using Rating table (assumed schema).

DELIMITER $$
CREATE PROCEDURE Sp_Sel_ListFavoriteFieldByCustomer(
  IN _customerId INT
)
BEGIN
  SELECT f.*
  FROM `Field` f
  INNER JOIN `Rating` r ON r.IdFld = f.IdFld
  WHERE r.IdCst = _customerId AND r.IndFv = 1;
END$$
DELIMITER ;

