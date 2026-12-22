CREATE TABLE uzivatel (
  id_uzivatel  INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  login        VARCHAR(50) NOT NULL UNIQUE,
  heslo        VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE ucebna (
  id_ucebna  INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  oznaceni   VARCHAR(10) NOT NULL UNIQUE,
  vybaveni   VARCHAR(100),
  kapacita   INT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE rezervace (
  id_rezervace  INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  id_ucebna     INT NOT NULL,
  id_uzivatel   INT NOT NULL,
  hodina        INT NOT NULL,
  UNIQUE (id_ucebna, hodina),
  FOREIGN KEY (id_ucebna)   REFERENCES ucebna(id_ucebna),
  FOREIGN KEY (id_uzivatel) REFERENCES uzivatel(id_uzivatel)
) ENGINE=InnoDB;

INSERT INTO uzivatel VALUES (1, 'uziv1', 'hash1'), (2, 'uziv2', 'hash2');
INSERT INTO ucebna VALUES (1, 'A315', 'Dataprojektor, 1xPC', 35), (2, 'A211', 'Dataprojektor, 16xPC', 16);
INSERT INTO rezervace (id_ucebna, id_uzivatel, hodina) VALUES (1, 1, 9), (1, 1, 10), (2, 2, 9);
