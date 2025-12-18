-- Source: FieldEntity.kt
-- JPA name: Field.Paginate (Sp_Sel_PaginateField)
-- Parameters: IN _page INT, IN _size INT, IN _sortOrder VARCHAR(10), IN _sortColumn VARCHAR(100), IN _filter VARCHAR(255), OUT _total BIGINT
-- This procedure returns rows from `Field` table with basic filtering on NamFld and supports a simple sort order.

DELIMITER $$
CREATE PROCEDURE Sp_Sel_PaginateField(
  IN _page INT,
  IN _size INT,
  IN _sortOrder VARCHAR(10),
  IN _sortColumn VARCHAR(100),
  IN _filter VARCHAR(255),
  OUT _total BIGINT
)
BEGIN
  DECLARE offset_val INT DEFAULT ((_page - 1) * _size);

  IF (_filter IS NULL OR _filter = '') THEN
    SELECT COUNT(*) INTO _total FROM `Field`;
  ELSE
    SELECT COUNT(*) INTO _total FROM `Field` f
    WHERE f.NamFld LIKE CONCAT('%', _filter, '%');
  END IF;

  SET @order_clause = CONCAT(IF(_sortColumn = 'NamFld', 'NamFld', 'IdFld'), ' ', IF(_sortOrder = 'DESC', 'DESC', 'ASC'));
  SET @sql = CONCAT('SELECT IdFld, IdLct, IdDvs, IdMtFld, NmbFld, NamFld, PrcxHr, PhtFld, NghtStHr, NghtPrcxHr, RtFld, IdMainFld, IndAct, IndUpd, DaTPub, UsrCre, DaTCre, UsrUpd, DaTUpd FROM `Field`',
    ' WHERE ', IF(_filter IS NULL OR _filter = '', '1=1', 'NamFld LIKE ?'), ' ORDER BY ', @order_clause, ' LIMIT ? OFFSET ?');

  PREPARE stmt FROM @sql;
  IF (_filter IS NULL OR _filter = '') THEN
    SET @lim = _size;
    SET @off = offset_val;
    EXECUTE stmt USING @lim, @off;
  ELSE
    SET @p = CONCAT('%', _filter, '%');
    SET @lim = _size;
    SET @off = offset_val;
    EXECUTE stmt USING @p, @lim, @off;
  END IF;
  DEALLOCATE PREPARE stmt;
END$$
DELIMITER ;

