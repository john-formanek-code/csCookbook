CREATE TABLE clanek (
  id_clanek INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nadpis    VARCHAR(80) NOT NULL,
  id_autor  INT NULL,
  FOREIGN KEY (id_autor) REFERENCES autor(id_autor)
    ON DELETE SET NULL
) ENGINE = InnoDB;

INSERT INTO clanek (nadpis, id_autor) VALUES ('Fejeton', 4), ('Esej', 3);
DELETE FROM autor WHERE id_autor = 4;
SELECT * FROM clanek;
