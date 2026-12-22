DELIMITER //
CREATE PROCEDURE zkus(q TEXT)
BEGIN
  DECLARE EXIT HANDLER FOR SQLEXCEPTION, 1265
  BEGIN
    GET DIAGNOSTICS CONDITION 1 @c = MYSQL_ERRNO, @m = MESSAGE_TEXT;
    SELECT q, @c AS cislo, LEFT(@m, 90) AS hlaska;
  END;
  EXECUTE IMMEDIATE q;
  SELECT q, 'OK' AS cislo;
END//
DELIMITER ;
CREATE TABLE test (Id INT NOT NULL AUTO_INCREMENT PRIMARY KEY, Login VARCHAR(50) NOT NULL UNIQUE, Sex ENUM('male','female') NOT NULL) ENGINE=InnoDB;
CALL zkus('INSERT INTO test (Login, Sex) VALUES (''adam'', ''male'')');
CALL zkus('INSERT INTO test (Login, Sex) VALUES (''adam'', ''male'')');
CALL zkus('INSERT INTO test (Login, Sex) VALUES (''eva'', ''xyz'')');
CALL zkus('INSERT INTO test (Sex) VALUES (''male'')');
CALL zkus('INSERT INTO test (Login, Sex) VALUES (''velmi_dlouhy_login_pres_dvacet'', ''male'')');
CALL zkus('ALTER TABLE test CHANGE Login User VARCHAR(20) NOT NULL');
CALL zkus('INSERT INTO kniha (nazev, cena, id_autor) VALUES (''X'', 1, 99)');
CALL zkus('DELETE FROM autor WHERE id_autor = 1');
CALL zkus('DROP TABLE autor');
CALL zkus('TRUNCATE TABLE autor');
CALL zkus('CREATE TABLE a1 (id INT PRIMARY KEY, id_x INT, FOREIGN KEY (id_x) REFERENCES neni(id))');
CALL zkus('SELECT nazev FROM kniha WHERE COUNT(*) > 1');
CALL zkus('SELECT nazev, cena * 1.1 AS nova FROM kniha WHERE nova > 200');
CALL zkus('SELECT nazev, cena * 1.1 AS nova FROM kniha HAVING nova > 200');
CALL zkus('SELECT * FROM kniha WHERE nazev = Babička');
CALL zkus('SELECT nazev FROM kniha WHERE cena = (SELECT cena FROM kniha)');
CALL zkus('INSERT INTO autor (jmeno, prijmeni) VALUES (''Eva'')');
CALL zkus('INSERT INTO vypujcka (id_kniha, id_ctenar, pujceno) VALUES (1, 1, ''10. 12. 2026'')');
CALL zkus('UPDATE kniha SET cena = cena * 1,1');
CALL zkus('SELECT nazev, cena, FROM kniha');
CALL zkus('SELECT nazev FROM kniha ORDER BY cena WHERE cena > 100');
CALL zkus('SELECT nazev FROM kniha UNION SELECT jmeno, prijmeni FROM autor');
CALL zkus('SELECT * FROM kniha FULL OUTER JOIN autor ON kniha.id_autor = autor.id_autor');
CALL zkus('SELECT id_autor FROM kniha JOIN autor ON kniha.id_autor = autor.id_autor');
CALL zkus('DROP DATABASE ''knihovna''');
CALL zkus('CREATE TABLE cislo (t INT)');
CALL zkus('INSERT INTO cislo VALUES (420777123456)');
CALL zkus('INSERT INTO cislo VALUES (''0012'')');
SELECT * FROM cislo;
DROP PROCEDURE zkus;
CREATE TABLE zboziM (id INT PRIMARY KEY, id_k INT, FOREIGN KEY (id_k) REFERENCES kniha(id_kniha)) ENGINE = MyISAM;
INSERT INTO zboziM VALUES (1, 99);
SELECT * FROM zboziM;
