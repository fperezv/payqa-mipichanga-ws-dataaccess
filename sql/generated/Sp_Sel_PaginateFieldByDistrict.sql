-- Source: FieldEntity.kt
-- JPA name: Field.PaginateByDistrict (Sp_Sel_PaginateFieldByDistrict)
-- Parameters: IN _page INT, IN _size INT, IN _sortOrder VARCHAR(10), IN _sortColumn VARCHAR(100), IN _filter VARCHAR(255), IN _districtId INT, OUT _total BIGINT
-- This procedure joins Field -> Location to filter by Location.IdDst (district id).

DELIMITER $$
CREATE PROCEDURE Sp_Sel_PaginateFieldByDistrict(
  IN _page INT,
  IN _size INT,
  IN _sortOrder VARCHAR(10),
  IN _sortColumn VARCHAR(100),
  IN _filter VARCHAR(255),
  IN _districtId INT,
  OUT _total BIGINT
)
BEGIN
  DECLARE offset_val INT DEFAULT ((_page - 1) * _size);

  IF (_filter IS NULL OR _filter = '') THEN
    SELECT COUNT(*) INTO _total FROM `Field` f
    JOIN `Location` l ON f.IdLct = l.IdLct
    WHERE (l.IdDst = _districtId OR _districtId IS NULL);
  ELSE
    SELECT COUNT(*) INTO _total FROM `Field` f
    JOIN `Location` l ON f.IdLct = l.IdLct
    WHERE (l.IdDst = _districtId OR _districtId IS NULL)
      AND f.NamFld LIKE CONCAT('%', _filter, '%');
  END IF;

  SET @order_clause = CONCAT(IF(_sortColumn = 'NamFld', 'f.NamFld', 'f.IdFld'), ' ', IF(_sortOrder = 'DESC', 'DESC', 'ASC'));
  SET @sql = CONCAT('SELECT f.IdFld, f.IdLct, f.IdDvs, f.IdMtFld, f.NmbFld, f.NamFld, f.PrcxHr, f.PhtFld, f.NghtStHr, f.NghtPrcxHr, f.RtFld, f.IdMainFld, f.IndAct, f.IndUpd, f.DaTPub, f.UsrCre, f.DaTCre, f.UsrUpd, f.DaTUpd',
    ' FROM `Field` f JOIN `Location` l ON f.IdLct = l.IdLct',
    ' WHERE (l.IdDst = ', IF(_districtId IS NULL, 'l.IdDst', CAST(_districtId AS CHAR)), ' OR ', IF(_districtId IS NULL, '1=1', '1=1'), ')',
    IF(_filter IS NULL OR _filter = '', '', ' AND f.NamFld LIKE ?'),
    ' ORDER BY ', @order_clause, ' LIMIT ? OFFSET ?');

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

