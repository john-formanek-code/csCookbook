-- struktura a data podle exportu databáze Telefonní seznam (H2)
CREATE TABLE telefony_domacnosti (
  telefony_domacnosti_id      INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  telefony_domacnosti_jmeno   VARCHAR(50) NOT NULL,
  telefony_domacnosti_mesto   VARCHAR(50) NOT NULL,
  telefony_domacnosti_telefon INT NOT NULL UNIQUE
) ENGINE = InnoDB;
CREATE TABLE telefony_firmy (
  telefony_firmy_id      INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  telefony_firmy_nazev   VARCHAR(50) NOT NULL,
  telefony_firmy_ico     INT NOT NULL,
  telefony_firmy_mesto   VARCHAR(50) NOT NULL,
  telefony_firmy_telefon INT NOT NULL UNIQUE
) ENGINE = InnoDB;
INSERT INTO telefony_domacnosti VALUES
  (1, 'Jmeno 1', 'Praha', 456987), (2, 'Jmeno 2', 'Brno', 222222222),
  (3, 'Jmeno 3', 'Praha', 333333333), (14, 'Pokus1', 'Ritka', 987456);
INSERT INTO telefony_firmy VALUES
  (2, 'Firma 2', 456, 'Jihlava', 666668), (3, 'Firma 3', 789, 'Brno', 777777777),
  (4, 'Firma 4', 147, 'Liberec', 888888888);
