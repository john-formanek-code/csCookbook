CREATE TABLE uzivatel (
  id_uzivatel  INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  login        VARCHAR(50) NOT NULL UNIQUE,
  heslo        VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE prispevek (
  id_prispevek  INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nazev         VARCHAR(100) NOT NULL,
  obsah         TEXT NOT NULL,
  id_uzivatel   INT NOT NULL,
  FOREIGN KEY (id_uzivatel) REFERENCES uzivatel(id_uzivatel)
) ENGINE=InnoDB;

CREATE TABLE odpoved (
  id_odpoved    INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nazev         VARCHAR(100) NOT NULL,
  obsah         TEXT NOT NULL,
  id_prispevek  INT NOT NULL,
  id_uzivatel   INT NOT NULL,
  FOREIGN KEY (id_prispevek) REFERENCES prispevek(id_prispevek) ON DELETE CASCADE,
  FOREIGN KEY (id_uzivatel)  REFERENCES uzivatel(id_uzivatel)
) ENGINE=InnoDB;

INSERT INTO uzivatel VALUES (1, 'uziv1', 'hash1'), (2, 'uziv2', 'hash2');
INSERT INTO prispevek VALUES (1, 'Prispevek 1', 'Text prispevku 1', 1), (2, 'Prispevek 2', 'Text prispevku 2', 2);
INSERT INTO odpoved (nazev, obsah, id_prispevek, id_uzivatel) VALUES
  ('Odpoved 1', 'Odpoved 1 na prispevek 1', 1, 1), ('Odpoved 2', 'Odpoved 2 na prispevek 1', 1, 2),
  ('Odpoved 3', 'Odpoved 3 na prispevek 2', 2, 1);
