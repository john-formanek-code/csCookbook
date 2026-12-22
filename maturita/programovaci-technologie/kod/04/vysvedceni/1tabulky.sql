CREATE TABLE trida (
  zkratka  VARCHAR(4) NOT NULL PRIMARY KEY,
  tridni   VARCHAR(30) NOT NULL
) ENGINE = InnoDB;

CREATE TABLE zak (
  id_zak    INT NOT NULL PRIMARY KEY,
  prijmeni  VARCHAR(30) NOT NULL,
  trida     VARCHAR(4) NOT NULL,
  FOREIGN KEY (trida) REFERENCES trida(zkratka)
) ENGINE = InnoDB;

CREATE TABLE predmet (
  zkratka  VARCHAR(4) NOT NULL PRIMARY KEY,
  nazev    VARCHAR(30) NOT NULL
) ENGINE = InnoDB;

CREATE TABLE znamka (
  id_zak   INT NOT NULL,
  predmet  VARCHAR(4) NOT NULL,
  znamka   INT NOT NULL,
  PRIMARY KEY (id_zak, predmet),
  FOREIGN KEY (id_zak) REFERENCES zak(id_zak),
  FOREIGN KEY (predmet) REFERENCES predmet(zkratka)
) ENGINE = InnoDB;

INSERT INTO trida VALUES ('3.A', 'Veselá'), ('3.B', 'Král');
INSERT INTO zak VALUES (1, 'Dvořák', '3.A'), (2, 'Malá', '3.A'), (3, 'Novák', '3.B');
INSERT INTO predmet VALUES ('MAT', 'matematika'), ('FYZ', 'fyzika');
INSERT INTO znamka VALUES (1, 'MAT', 2), (1, 'FYZ', 3), (2, 'MAT', 1), (3, 'MAT', 4), (3, 'FYZ', 2);
