-- chybové hlášky citované v kapitole; číslo chyby je stejné v MySQL i MariaDB, znění se podle verze liší
DELIMITER //
CREATE PROCEDURE zkus(q TEXT)
BEGIN
  DECLARE EXIT HANDLER FOR SQLEXCEPTION
  BEGIN
    GET DIAGNOSTICS CONDITION 1 @c = MYSQL_ERRNO, @m = REPLACE(MESSAGE_TEXT, DATABASE(), 'db');
    SELECT @c AS cislo, LEFT(@m, 150) AS hlaska;
  END;
  EXECUTE IMMEDIATE q;
END//
DELIMITER ;
CALL zkus('DELETE FROM autor WHERE id_autor = 1');
CALL zkus('INSERT INTO kniha (nazev, cena, id_autor) VALUES (''X'', 1, 99)');
CALL zkus('DROP TABLE autor');
CALL zkus('TRUNCATE TABLE autor');
CALL zkus('SELECT nazev FROM kniha WHERE COUNT(*) > 1');
CALL zkus('SELECT nazev, cena * 1.1 AS nova FROM kniha WHERE nova > 200');
CALL zkus('SELECT id_autor FROM kniha JOIN autor ON kniha.id_autor = autor.id_autor');
CALL zkus('SELECT * FROM kniha WHERE nazev = Babička');
CALL zkus('SELECT * FROM knihy');
CALL zkus('SELECT nazev FROM kniha WHERE cena = (SELECT cena FROM kniha)');
CALL zkus('INSERT INTO ctenar (jmeno, prijmeni, email) VALUES (''A'', ''B'', ''adam@example.cz'')');
CALL zkus('INSERT INTO ctenar (jmeno) VALUES (''Jan'')');
CALL zkus('INSERT INTO kniha (nazev, rok, cena) VALUES (''X'', 2000)');
CALL zkus('INSERT INTO vypujcka (id_kniha, id_ctenar, pujceno) VALUES (1, 1, ''10. 12. 2026'')');
CALL zkus('UPDATE kniha SET cena = cena * 1,1');
CALL zkus('SELECT nazev, cena, FROM kniha');
CALL zkus('SELECT nazev FROM kniha GROUP BY id_autor WHERE cena > 100');
CALL zkus('SELECT nazev FROM kniha UNION SELECT jmeno, prijmeni FROM autor');
CALL zkus('SELECT * FROM kniha FULL OUTER JOIN autor ON kniha.id_autor = autor.id_autor');
CALL zkus('CREATE TABLE a1 (id INT PRIMARY KEY, id_x INT, FOREIGN KEY (id_x) REFERENCES neni(id))');
CALL zkus('CREATE TABLE a2 (id INT PRIMARY KEY, id_kniha VARCHAR(5), FOREIGN KEY (id_kniha) REFERENCES kniha(id_kniha))');
CALL zkus('CREATE TABLE autor (id INT)');
CALL zkus('UPDATE ctenar SET mesto = ''Brno'' AND email = ''x@example.cz'' WHERE id_ctenar = 4');
CALL zkus('UPDATE kniha SET rok = 1950 AND cena = 100 WHERE id_kniha = 1');
SELECT nazev, rok, cena FROM kniha WHERE id_kniha = 1;
DROP PROCEDURE zkus;
SELECT 'Telč' + 0 AS text_jako_cislo;
