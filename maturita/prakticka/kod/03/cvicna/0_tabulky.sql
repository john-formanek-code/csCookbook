-- malá náhrada cvičné databáze: stejné názvy tabulek a sloupců jako v H6, vlastní data
CREATE TABLE osoba (osoba_id INT PRIMARY KEY, osoba_jmeno VARCHAR(40), osoba_prijmeni VARCHAR(40),
  osoba_email VARCHAR(60), osoba_datumNarozeni DATE);
CREATE TABLE auto (auto_id INT PRIMARY KEY, auto_spz VARCHAR(25), auto_znacka VARCHAR(25), auto_rokVyroby INT);
CREATE TABLE je_ridicem (jeRidicem_id INT PRIMARY KEY, jeRidicem_osoba_id INT, jeRidicem_auto_id INT);
CREATE TABLE kniha (kniha_id INT PRIMARY KEY, kniha_nazev VARCHAR(70), kniha_autor VARCHAR(70));
CREATE TABLE ma_vypujcenu (maVypujcenu_id INT PRIMARY KEY, maVypujcenu_osoba_id INT, maVypujcenu_kniha_id INT);
INSERT INTO osoba VALUES (1, 'Jan', 'Cermak', 'jan@centrum.cz', '1998-05-01'), (2, 'Eva', 'Cermak', 'eva@centrum.cz', '1999-07-12'),
  (3, 'Ota', 'Baloun', 'ota@centrum.cz', '1997-02-20'), (4, 'Iva', 'Zemanova', 'iva@seznam.cz', '2003-01-31');
INSERT INTO auto VALUES (1, '1J1 11-11', 'Skoda', 2008), (2, '2B2 22-22', 'Skoda', 2010), (3, '3A3 33-33', 'Audi', 2011), (4, '4C4 44-44', 'Skoda', 2013);
INSERT INTO je_ridicem VALUES (1, 1, 1), (2, 1, 2), (3, 3, 3), (4, 4, 4);
INSERT INTO kniha VALUES (1, 'Vinnetou', 'May Karel'), (2, 'Babicka', 'Nemcova Bozena'), (3, 'Krakatit', 'Capek Karel'),
  (4, 'Old Surehand', 'May Karel'), (5, 'Matka', 'Capek Karel');
INSERT INTO ma_vypujcenu VALUES (1, 1, 1), (2, 1, 3), (3, 4, 2);
