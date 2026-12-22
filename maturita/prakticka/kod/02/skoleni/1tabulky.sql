CREATE TABLE aprobace (
  zkratka  CHAR(3) NOT NULL PRIMARY KEY,
  nazev    VARCHAR(40) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE ucitele (
  id_ucitele  INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  jmeno       VARCHAR(30) NOT NULL,
  prijmeni    VARCHAR(30) NOT NULL,
  aprobace    CHAR(3) NOT NULL,
  FOREIGN KEY (aprobace) REFERENCES aprobace(zkratka)
) ENGINE=InnoDB;

CREATE TABLE kurzy (
  zkratka     VARCHAR(5) NOT NULL PRIMARY KEY,
  cena_kurzu  DECIMAL(8,2) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE vzdelavani (
  id_ucitele  INT NOT NULL,
  kurz        VARCHAR(5) NOT NULL,
  datum       DATE NOT NULL,
  PRIMARY KEY (id_ucitele, kurz),
  FOREIGN KEY (id_ucitele) REFERENCES ucitele(id_ucitele),
  FOREIGN KEY (kurz)       REFERENCES kurzy(zkratka)
) ENGINE=InnoDB;

INSERT INTO aprobace VALUES ('EKO', 'ekonomika'), ('AGJ', 'anglický jazyk');
INSERT INTO ucitele VALUES (1, 'Pavel', 'Sova', 'EKO'), (5, 'Jana', 'Vychitilová', 'AGJ'), (7, 'Pavla', 'Novotná', 'AGJ');
INSERT INTO kurzy VALUES ('Z', 2000), ('P', 1500);
INSERT INTO vzdelavani VALUES (1, 'Z', '2010-03-15'), (1, 'P', '2010-04-20'), (5, 'Z', '2010-03-15'), (7, 'P', '2010-04-20');
