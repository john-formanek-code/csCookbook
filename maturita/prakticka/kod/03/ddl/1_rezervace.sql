CREATE TABLE rezervace (
  id_rezervace INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  id_kniha     INT NOT NULL,
  id_ctenar    INT NOT NULL,
  datum        DATE NOT NULL,
  stav         ENUM('čeká', 'vyřízeno') NOT NULL DEFAULT 'čeká',
  FOREIGN KEY (id_kniha)  REFERENCES kniha(id_kniha),
  FOREIGN KEY (id_ctenar) REFERENCES ctenar(id_ctenar) ON DELETE CASCADE
) ENGINE = InnoDB;

INSERT INTO rezervace (id_kniha, id_ctenar, datum)
VALUES (4, 2, '2026-12-01'), (5, 4, '2026-12-03');
SELECT * FROM rezervace;

DELETE FROM ctenar WHERE id_ctenar = 4;
SELECT * FROM rezervace;
