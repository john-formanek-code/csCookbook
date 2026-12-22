-- každý příkaz se spustí zvlášť a vypíše se chyba, kterou SŘBD ohlásí
DELIMITER //
CREATE PROCEDURE zkus(prikaz TEXT)
BEGIN
  DECLARE EXIT HANDLER FOR SQLEXCEPTION BEGIN
    GET DIAGNOSTICS CONDITION 1 @c = MYSQL_ERRNO, @m = MESSAGE_TEXT;
    SELECT prikaz, @c AS chyba, @m AS zprava;
  END;
  EXECUTE IMMEDIATE prikaz;
  SELECT prikaz, 'OK' AS chyba, '' AS zprava;
END//
DELIMITER ;
CALL zkus('INSERT INTO kniha (nazev, cena, id_autor) VALUES (''Neznámá'', 100, 99)');
CALL zkus('INSERT INTO kniha (nazev, cena, id_autor) VALUES (''Bez autora'', 100, NULL)');
CALL zkus('DELETE FROM autor WHERE id_autor = 1');
CALL zkus('DELETE FROM autor WHERE id_autor = 4');
CALL zkus('INSERT INTO ctenar (jmeno, prijmeni, email) VALUES (''Jan'', ''Dvořák'', ''adam@example.cz'')');
CALL zkus('INSERT INTO ctenar (jmeno, prijmeni, email) VALUES (''Jan'', ''Dvořák'', NULL)');
CALL zkus('INSERT INTO ctenar (id_ctenar, jmeno, prijmeni) VALUES (1, ''Jan'', ''Dvořák'')');
CALL zkus('INSERT INTO ctenar (jmeno, prijmeni) VALUES (NULL, ''Dvořák'')');
CALL zkus('INSERT INTO vypujcka (id_kniha, id_ctenar, pujceno) VALUES (1, 1, ''2026-13-45'')');
CALL zkus('DROP TABLE autor');
CALL zkus('CREATE TABLE opozdenec (id INT PRIMARY KEY, id_x INT, FOREIGN KEY (id_x) REFERENCES neexistuje(id)) ENGINE=InnoDB');
CALL zkus('CREATE TABLE spatny_typ (id INT PRIMARY KEY, id_autor BIGINT, FOREIGN KEY (id_autor) REFERENCES autor(id_autor)) ENGINE=InnoDB');
-- složený primární klíč (kniha, čtenář) nedovolí půjčit stejnou knihu podruhé
CREATE TABLE vyp2 (id_kniha INT, id_ctenar INT, pujceno DATE, PRIMARY KEY (id_kniha, id_ctenar)) ENGINE=InnoDB;
CALL zkus('INSERT INTO vyp2 VALUES (1, 1, ''2026-09-10'')');
CALL zkus('INSERT INTO vyp2 VALUES (1, 1, ''2026-12-01'')');
-- žákovské fórum: primární klíč odpovědi je číslo příspěvku
CREATE TABLE reply (idr INT NOT NULL PRIMARY KEY, id_uz VARCHAR(30), text TEXT) ENGINE=InnoDB;
CALL zkus('INSERT INTO reply VALUES (1, ''uziv1'', ''prvni'')');
CALL zkus('INSERT INTO reply VALUES (1, ''uziv2'', ''druha'')');
-- MyISAM cizí klíč přijme a nehlídá
CREATE TABLE rez_myisam (id INT PRIMARY KEY, id_autor INT, FOREIGN KEY (id_autor) REFERENCES autor(id_autor)) ENGINE=MyISAM;
CALL zkus('INSERT INTO rez_myisam VALUES (1, 99)');
-- VARCHAR(20) a dlouhý název
CREATE TABLE kratky (nazev VARCHAR(20)) ENGINE=InnoDB;
CALL zkus('INSERT INTO kratky VALUES (''Fujitsu 3.5" HDD 3000GB, SATA 6G'')');
CREATE TABLE cislo (t INT) ENGINE=InnoDB;
CALL zkus('INSERT INTO cislo VALUES (420567123456)');
-- SET NULL a CASCADE
CREATE TABLE k2 (id INT PRIMARY KEY, id_autor INT NULL, FOREIGN KEY (id_autor) REFERENCES autor(id_autor) ON DELETE SET NULL ON UPDATE CASCADE) ENGINE=InnoDB;
INSERT INTO autor VALUES (50, 'Test', 'Autor'); INSERT INTO k2 VALUES (1, 50);
UPDATE autor SET id_autor = 51 WHERE id_autor = 50; SELECT * FROM k2;
DELETE FROM autor WHERE id_autor = 51; SELECT * FROM k2;
CALL zkus('CREATE TABLE k3 (id INT PRIMARY KEY, id_autor INT NOT NULL, FOREIGN KEY (id_autor) REFERENCES autor(id_autor) ON DELETE SET NULL) ENGINE=InnoDB');
