-- Ukázková databáze knihovna: společný příklad pro témata 02, 03, 05 a 10.
CREATE TABLE autor (
  id_autor   INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  jmeno      VARCHAR(30) NOT NULL,
  prijmeni   VARCHAR(30) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE kniha (
  id_kniha   INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nazev      VARCHAR(80) NOT NULL,
  rok        INT,
  cena       DECIMAL(7,2) NOT NULL,
  id_autor   INT NULL,
  FOREIGN KEY (id_autor) REFERENCES autor(id_autor)
) ENGINE=InnoDB;

CREATE TABLE ctenar (
  id_ctenar  INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  jmeno      VARCHAR(30) NOT NULL,
  prijmeni   VARCHAR(30) NOT NULL,
  mesto      VARCHAR(40),
  email      VARCHAR(60) UNIQUE
) ENGINE=InnoDB;

CREATE TABLE vypujcka (
  id_vypujcka INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  id_kniha    INT NOT NULL,
  id_ctenar   INT NOT NULL,
  pujceno     DATE NOT NULL,
  vraceno     DATE NULL,
  FOREIGN KEY (id_kniha)  REFERENCES kniha(id_kniha),
  FOREIGN KEY (id_ctenar) REFERENCES ctenar(id_ctenar)
) ENGINE=InnoDB;

INSERT INTO autor (id_autor, jmeno, prijmeni) VALUES
  (1, 'Karel', 'Čapek'), (2, 'Božena', 'Němcová'), (3, 'George', 'Orwell'), (4, 'Jaroslav', 'Hašek');

INSERT INTO kniha (id_kniha, nazev, rok, cena, id_autor) VALUES
  (1, 'R.U.R.', 1920, 149.00, 1), (2, 'Válka s mloky', 1936, 249.00, 1), (3, 'Babička', 1855, 199.00, 2),
  (4, '1984', 1949, 299.00, 3), (5, 'Farma zvířat', 1945, 189.00, 3), (6, 'Sborník povídek', 2001, 99.00, NULL);

INSERT INTO ctenar (id_ctenar, jmeno, prijmeni, mesto, email) VALUES
  (1, 'Adam', 'Dvořák', 'Jihlava', 'adam@example.cz'), (2, 'Eva', 'Malá', 'Třebíč', 'eva@example.cz'),
  (3, 'Petr', 'Novák', 'Jihlava', 'petr@example.cz'), (4, 'Jana', 'Nováková', 'Telč', NULL);

INSERT INTO vypujcka (id_vypujcka, id_kniha, id_ctenar, pujceno, vraceno) VALUES
  (1, 1, 1, '2026-09-10', '2026-09-24'), (2, 2, 1, '2026-10-01', NULL), (3, 3, 2, '2026-10-05', '2026-10-20'),
  (4, 4, 3, '2026-10-12', NULL), (5, 1, 3, '2026-11-02', '2026-11-15'), (6, 4, 1, '2026-11-20', NULL);
