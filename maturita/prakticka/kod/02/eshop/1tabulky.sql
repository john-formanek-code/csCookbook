CREATE TABLE uzivatel (
  id_uzivatel  INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  login        VARCHAR(50) NOT NULL UNIQUE,
  heslo        VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE kategorie (
  id_kategorie  INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nazev         VARCHAR(30) NOT NULL UNIQUE
) ENGINE=InnoDB;

CREATE TABLE zbozi (
  id_zbozi      INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nazev         VARCHAR(100) NOT NULL,
  cena          DECIMAL(10,2) NOT NULL,
  id_kategorie  INT NOT NULL,
  FOREIGN KEY (id_kategorie) REFERENCES kategorie(id_kategorie)
) ENGINE=InnoDB;

CREATE TABLE kosik (
  id_uzivatel  INT NOT NULL,
  id_zbozi     INT NOT NULL,
  pocet        INT NOT NULL,
  PRIMARY KEY (id_uzivatel, id_zbozi),
  FOREIGN KEY (id_uzivatel) REFERENCES uzivatel(id_uzivatel),
  FOREIGN KEY (id_zbozi)    REFERENCES zbozi(id_zbozi)
) ENGINE=InnoDB;

INSERT INTO uzivatel VALUES (1, 'uziv1', 'hash1'), (2, 'uziv2', 'hash2');
INSERT INTO kategorie VALUES (1, 'HDD'), (2, 'HDD SSD'), (3, 'RAM'), (4, 'GK'), (5, 'CPU');
INSERT INTO zbozi VALUES
  (1, 'Fujitsu 3.5" HDD 3000GB, SATA 6G, 7200ot, hot plug', 14000, 1),
  (2, 'HP 3.5" HDD 2000GB SATA 7200 ot.', 13200, 1),
  (3, 'Corsair 64GB KIT DDR3 2400MHz CL10', 25500, 3);
INSERT INTO kosik VALUES (1, 1, 10), (1, 2, 15), (2, 1, 1);
