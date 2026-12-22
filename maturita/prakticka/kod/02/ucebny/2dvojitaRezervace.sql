-- stejná učebna a hodina podruhé: SŘBD to musí odmítnout
DELIMITER //
BEGIN NOT ATOMIC
  DECLARE EXIT HANDLER FOR SQLEXCEPTION BEGIN
    GET DIAGNOSTICS CONDITION 1 @cislo = MYSQL_ERRNO, @text = MESSAGE_TEXT;
    SELECT @cislo AS chyba, @text AS zprava;
  END;
  INSERT INTO rezervace (id_ucebna, id_uzivatel, hodina) VALUES (1, 2, 9);
END//
DELIMITER ;
