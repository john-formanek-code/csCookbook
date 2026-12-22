-- Rozšíření knihovny pro téma 10: účty, počet kusů, košík s objednávkou a místa ve studovně
CREATE TABLE uziv (
  uziv_id    INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  uziv_login VARCHAR(50)  NOT NULL UNIQUE,
  uziv_heslo VARCHAR(255) NOT NULL,
  uziv_role  VARCHAR(10)  NOT NULL DEFAULT 'ctenar'
) ENGINE=InnoDB;

ALTER TABLE kniha ADD kusu INT NOT NULL DEFAULT 1;

CREATE TABLE studovna (
  id_studovna INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nazev       VARCHAR(40) NOT NULL,
  mist        INT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE rezervace (
  id_rezervace INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  id_studovna  INT NOT NULL,
  misto        INT NOT NULL,
  uziv_id      INT NOT NULL,
  UNIQUE (id_studovna, misto),
  FOREIGN KEY (id_studovna) REFERENCES studovna(id_studovna),
  FOREIGN KEY (uziv_id) REFERENCES uziv(uziv_id)
) ENGINE=InnoDB;

CREATE TABLE kosik (
  uziv_id  INT NOT NULL,
  id_kniha INT NOT NULL,
  pocet    INT NOT NULL,
  PRIMARY KEY (uziv_id, id_kniha),
  FOREIGN KEY (uziv_id) REFERENCES uziv(uziv_id),
  FOREIGN KEY (id_kniha) REFERENCES kniha(id_kniha)
) ENGINE=InnoDB;

CREATE TABLE objednavka (
  id_objednavka INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  uziv_id       INT NOT NULL,
  vytvoreno     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (uziv_id) REFERENCES uziv(uziv_id)
) ENGINE=InnoDB;

CREATE TABLE polozka (
  id_objednavka INT NOT NULL,
  id_kniha      INT NOT NULL,
  pocet         INT NOT NULL,
  cena          DECIMAL(7,2) NOT NULL,
  PRIMARY KEY (id_objednavka, id_kniha),
  FOREIGN KEY (id_objednavka) REFERENCES objednavka(id_objednavka),
  FOREIGN KEY (id_kniha) REFERENCES kniha(id_kniha)
) ENGINE=InnoDB;

INSERT INTO studovna (nazev, mist) VALUES ('Tichá', 5), ('Skupinová', 4);
