-- CHECK pustí NULL, zápornou cenu ne (IGNORE změní chybu na varování a řádek vynechá)
CREATE TABLE zbozi (id INT PRIMARY KEY, cena DECIMAL(7,2) CHECK (cena >= 0));
INSERT INTO zbozi VALUES (1, 10), (2, NULL);
INSERT IGNORE INTO zbozi VALUES (3, -5);
SELECT * FROM zbozi;

-- INSERT IGNORE neplatnou hodnotu upraví a uloží
CREATE TABLE osoba (id INT PRIMARY KEY, jmeno VARCHAR(5) NOT NULL);
INSERT IGNORE INTO osoba VALUES (1, 'Adam'), (2, 'Bartoloměj'), (3, NULL), (1, 'Eva');
SELECT * FROM osoba;

-- TRUNCATE nejde vrátit, DELETE ano
START TRANSACTION;
DELETE FROM osoba;
ROLLBACK;
SELECT COUNT(*) AS po_delete FROM osoba;
START TRANSACTION;
TRUNCATE TABLE osoba;
ROLLBACK;
SELECT COUNT(*) AS po_truncate FROM osoba;

-- JOIN bez ON
SELECT COUNT(*) AS radku FROM autor JOIN kniha;
