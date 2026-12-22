CREATE TABLE krouzky (
  id INT NOT NULL PRIMARY KEY,
  jmeno_krouzku VARCHAR(40) NOT NULL,
  pocet_studentu INT NOT NULL
);

INSERT INTO krouzky (id, jmeno_krouzku, pocet_studentu)
VALUES (5, 'keramika', 3), (1, 'pečení', 2), (2, 'vaření', 6);

UPDATE krouzky SET pocet_studentu = 14 WHERE jmeno_krouzku = 'keramika';
SELECT * FROM krouzky;

TRUNCATE TABLE krouzky;
SELECT COUNT(*) AS radku FROM krouzky;

DROP TABLE krouzky;
