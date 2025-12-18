-- Source: FieldEntity.kt
-- JPA name: Field.PaginateByCreateUser (Sp_Sel_PaginateFieldByCreateUser)
-- Parameters: IN _page INT, IN _size INT, IN _sortOrder VARCHAR(10), IN _sortColumn VARCHAR(100), IN _filter VARCHAR(255), IN _createUserId INT, OUT _total BIGINT

DELIMITER $$
CREATE PROCEDURE Sp_Sel_PaginateFieldByCreateUser(
  IN _page INT,
  IN _size INT,
  IN _sortOrder VARCHAR(10),
  IN _sortColumn VARCHAR(100),
  IN _filter VARCHAR(255),
  IN _createUserId INT,
  OUT _total BIGINT
)
BEGIN
  DECLARE offset_val INT DEFAULT ((_page - 1) * _size);

  IF (_filter IS NULL OR _filter = '') THEN
    SELECT COUNT(*) INTO _total FROM `Field` f WHERE (f.UsrCre = _createUserId OR _createUserId IS NULL);
  ELSE
    SELECT COUNT(*) INTO _total FROM `Field` f
    WHERE (f.UsrCre = _createUserId OR _createUserId IS NULL)
      AND f.NamFld LIKE CONCAT('%', _filter, '%');
  END IF;

  SET @order_clause = CONCAT(IF(_sortColumn = 'NamFld', 'NamFld', 'IdFld'), ' ', IF(_sortOrder = 'DESC', 'DESC', 'ASC'));
  SET @sql = CONCAT('SELECT IdFld, IdLct, IdDvs, IdMtFld, NmbFld, NamFld, PrcxHr, PhtFld, NghtStHr, NghtPrcxHr, RtFld, IdMainFld, IndAct, IndUpd, DaTPub, UsrCre, DaTCre, UsrUpd, DaTUpd FROM `Field`',
    ' WHERE (UsrCre = ', IF(_createUserId IS NULL, 'UsrCre', CAST(_createUserId AS CHAR)), ' OR ', IF(_createUserId IS NULL, '1=1', '1=1'), ')',
    IF(_filter IS NULL OR _filter = '', '', ' AND NamFld LIKE ?'), ' ORDER BY ', @order_clause, ' LIMIT ? OFFSET ?');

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

