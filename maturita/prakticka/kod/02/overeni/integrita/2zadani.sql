-- struktury z dochovaných dumpů: co chybějící pravidla dovolí
CREATE TABLE uziv (uziv_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY, uziv_login VARCHAR(50) NOT NULL UNIQUE) ENGINE=InnoDB;
INSERT INTO uziv VALUES (1, 'uziv1'), (2, 'uziv2'), (3, 'uziv3');
CREATE TABLE kino_rezervace (id INT NOT NULL AUTO_INCREMENT PRIMARY KEY, idUzivatel INT NOT NULL, idSal INT NOT NULL, kreslo INT NOT NULL) ENGINE=InnoDB;
INSERT INTO kino_rezervace (idUzivatel, idSal, kreslo) VALUES (1, 1, 3), (1, 1, 4), (1, 3, 8), (2, 2, 1);
-- osiřelá rezervace projde
INSERT INTO kino_rezervace (idUzivatel, idSal, kreslo) VALUES (4, 1, 5);
SELECT r.id AS rezervace_bez_uzivatele, r.idUzivatel FROM kino_rezervace r LEFT JOIN uziv u ON u.uziv_id = r.idUzivatel WHERE u.uziv_id IS NULL;
-- dodatečné omezení: nejdřív je nutné uklidit data
DELETE FROM kino_rezervace WHERE idUzivatel = 4;
ALTER TABLE kino_rezervace ADD FOREIGN KEY (idUzivatel) REFERENCES uziv(uziv_id), ADD UNIQUE (idSal, kreslo);
SELECT COUNT(*) AS rezervaci FROM kino_rezervace;
-- volná místa se dají spočítat: kapacita minus počet přihlášek
CREATE TABLE zkouska (id_zkouska INT PRIMARY KEY, predmet VARCHAR(30), kapacita INT) ENGINE=InnoDB;
CREATE TABLE prihlaska (id_zkouska INT, id_uzivatel INT, PRIMARY KEY (id_zkouska, id_uzivatel)) ENGINE=InnoDB;
INSERT INTO zkouska VALUES (1, 'Predmet 1', 10), (2, 'Predmet 2', 2);
INSERT INTO prihlaska VALUES (1, 1), (1, 2), (2, 1), (2, 3);
SELECT z.predmet, z.kapacita - COUNT(p.id_uzivatel) AS volna_mista
FROM zkouska z LEFT JOIN prihlaska p ON p.id_zkouska = z.id_zkouska GROUP BY z.id_zkouska;
-- opakované NULL v UNIQUE sloupci projde, dvě stejné hodnoty ne
SELECT COUNT(*) AS ctenaru_bez_emailu FROM ctenar WHERE email IS NULL;
INSERT INTO ctenar (jmeno, prijmeni) VALUES ('Ivo', 'Malý');
SELECT COUNT(*) AS ctenaru_bez_emailu FROM ctenar WHERE email IS NULL;
