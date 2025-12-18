-- Source: payqa-mipichanga-ws-dataaccess-infrastructure/src/main/kotlin/pe/com/mipichanga/dataaccess/infrastructure/persistence/jpa/entities/LocationEntity.kt
DELIMITER ;
END$$
  DEALLOCATE PREPARE stmt;
  END IF;
    EXECUTE stmt USING @p, @p, @lim, @off;
    SET @off = offset_val;
    SET @lim = _size;
    SET @p = CONCAT('%', _filter, '%');
  ELSE
    EXECUTE stmt USING @lim, @off;
    SET @off = offset_val;
    SET @lim = _size;
  IF (_filter IS NULL OR _filter = '') THEN
  PREPARE stmt FROM @sql;

    , ' LIMIT ? OFFSET ?');
    , ' ORDER BY ', @order_clause
    , ' WHERE ', IF(_filter IS NULL OR _filter = '', '1=1', ' (NamLct LIKE ? OR (AddrsLct IS NOT NULL AND AddrsLct LIKE ?))')
    , ' FROM `Location`'
  SET @sql = CONCAT('SELECT IdLct, NamLct, IdDst, AddrsLct, LatLct, LngLct, Flds, IndAct, DaTPub, UsrCre, DaTCre, UsrUpd, DaTUpd'

  END IF;
    SET @order_clause = CONCAT('IdLct ', IF(_sortOrder = 'DESC', 'DESC', 'ASC'));
  ELSE
    SET @order_clause = CONCAT('DaTCre ', IF(_sortOrder = 'DESC', 'DESC', 'ASC'));
  ELSEIF (_sortColumn = 'DaTCre') THEN
    SET @order_clause = CONCAT('NamLct ', IF(_sortOrder = 'DESC', 'DESC', 'ASC'));
  IF (_sortColumn = 'NamLct') THEN
  -- Return paged rows. For simplicity, apply sort only by IdLct or NamLct when explicitly requested.

  END IF;
    WHERE l.NamLct LIKE CONCAT('%', _filter, '%') OR (l.AddrsLct IS NOT NULL AND l.AddrsLct LIKE CONCAT('%', _filter, '%'));
    SELECT COUNT(*) INTO _total FROM `Location` l
  ELSE
    SELECT COUNT(*) INTO _total FROM `Location`;
  IF (_filter IS NULL OR _filter = '') THEN
  -- Compute total matching rows (basic name/address contains filter)

  DECLARE offset_val INT DEFAULT ((_page - 1) * _size);
BEGIN
)
  OUT _total BIGINT
  IN _filter VARCHAR(255),
  IN _sortColumn VARCHAR(100),
  IN _sortOrder VARCHAR(10),
  IN _size INT,
  IN _page INT,
CREATE PROCEDURE Sp_Sel_PaginateLocation(
DELIMITER $$

-- NOTE: This is a conservative MySQL implementation. It uses simple filtering on NamLct/AddrsLct and only honors _sortOrder (ASC/DESC) applied to IdLct when _sortColumn is not recognized.
-- Parameters: IN _page INT, IN _size INT, IN _sortOrder VARCHAR(10), IN _sortColumn VARCHAR(100), IN _filter VARCHAR(255), OUT _total BIGINT
-- JPA name: Location.Paginate (Sp_Sel_PaginateLocation)

