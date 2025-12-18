-- Source: LocationEntity.kt
-- JPA name: Location.PaginateByCreateUser (Sp_Sel_PaginateLocationByCreateUser)
-- Parameters: IN _page INT, IN _size INT, IN _sortOrder VARCHAR(10), IN _sortColumn VARCHAR(100), IN _filter VARCHAR(255), IN _createUserId INT, OUT _total BIGINT

DELIMITER $$
CREATE PROCEDURE Sp_Sel_PaginateLocationByCreateUser(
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
    SELECT COUNT(*) INTO _total FROM `Location` l WHERE (l.UsrCre = _createUserId OR _createUserId IS NULL);
  ELSE
    SELECT COUNT(*) INTO _total FROM `Location` l
    WHERE (l.UsrCre = _createUserId OR _createUserId IS NULL)
      AND (l.NamLct LIKE CONCAT('%', _filter, '%') OR (l.AddrsLct IS NOT NULL AND l.AddrsLct LIKE CONCAT('%', _filter, '%')));
  END IF;

  IF (_sortColumn = 'NamLct') THEN
    SET @order_clause = CONCAT('NamLct ', IF(_sortOrder = 'DESC', 'DESC', 'ASC'));
  ELSE
    SET @order_clause = CONCAT('IdLct ', IF(_sortOrder = 'DESC', 'DESC', 'ASC'));
  END IF;

  SET @sql = CONCAT('SELECT IdLct, NamLct, IdDst, AddrsLct, LatLct, LngLct, Flds, IndAct, DaTPub, UsrCre, DaTCre, UsrUpd, DaTUpd'
    , ' FROM `Location` l'
    , ' WHERE (l.UsrCre = ', IF(_createUserId IS NULL, 'l.UsrCre', CAST(_createUserId AS CHAR)), ' OR ', IF(_createUserId IS NULL, '1=1', CONCAT(_createUserId, ' IS NULL')) , ')'
    , IF(_filter IS NULL OR _filter = '', '', ' AND (NamLct LIKE ? OR (AddrsLct IS NOT NULL AND AddrsLct LIKE ?))')
    , ' ORDER BY ', @order_clause, ' LIMIT ? OFFSET ?');

  -- Use prepared statement if filter present
  PREPARE stmt FROM @sql;
  IF (_filter IS NULL OR _filter = '') THEN
    SET @lim = _size;
    SET @off = offset_val;
    EXECUTE stmt USING @lim, @off;
  ELSE
    SET @p = CONCAT('%', _filter, '%');
    SET @lim = _size;
    SET @off = offset_val;
    EXECUTE stmt USING @p, @p, @lim, @off;
  END IF;
  DEALLOCATE PREPARE stmt;
END$$
DELIMITER ;

