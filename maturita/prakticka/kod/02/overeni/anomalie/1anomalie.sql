CREATE TABLE jedna_tabulka (
  kurz VARCHAR(20), lektor VARCHAR(30), telefon VARCHAR(12), cena INT) ENGINE=InnoDB;
INSERT INTO jedna_tabulka VALUES
  ('Word', 'Sova', '111 111 111', 1500), ('Excel', 'Sova', '111 111 111', 2000), ('Access', 'Malá', '222 222 222', 2500);

UPDATE jedna_tabulka SET telefon = '999 999 999' WHERE kurz = 'Word';
SELECT DISTINCT lektor, telefon FROM jedna_tabulka WHERE lektor = 'Sova';

DELETE FROM jedna_tabulka WHERE kurz = 'Access';
SELECT COUNT(*) AS radku_s_lektorkou_Malou FROM jedna_tabulka WHERE lektor = 'Malá';
