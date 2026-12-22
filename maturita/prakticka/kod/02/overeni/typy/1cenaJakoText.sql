CREATE TABLE cenik (nazev VARCHAR(20), cena_text VARCHAR(20), cena DECIMAL(10,2)) ENGINE=InnoDB;
INSERT INTO cenik VALUES ('AMD Opteron', '7500', 7500), ('Fujitsu HDD', '14000', 14000), ('Crucial RAM', '78500', 78500);

SELECT nazev, cena_text FROM cenik ORDER BY cena_text;
SELECT nazev, cena FROM cenik ORDER BY cena;
