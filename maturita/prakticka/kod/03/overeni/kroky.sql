-- mezivýsledky k řešenému příkladu „jak server vyhodnotí dotaz“
SELECT ctenar.id_ctenar, ctenar.prijmeni, vypujcka.id_vypujcka, vypujcka.pujceno,
       vypujcka.pujceno >= '2026-10-01' AS zustane
FROM ctenar JOIN vypujcka ON ctenar.id_ctenar = vypujcka.id_ctenar ORDER BY id_ctenar, id_vypujcka;
SELECT ctenar.id_ctenar, ctenar.prijmeni, COUNT(*), GROUP_CONCAT(id_vypujcka ORDER BY id_vypujcka) AS vypujcky
FROM ctenar JOIN vypujcka ON ctenar.id_ctenar = vypujcka.id_ctenar
WHERE vypujcka.pujceno >= '2026-10-01' GROUP BY ctenar.id_ctenar, ctenar.prijmeni;
-- řádek po řádku k WHERE proti ON u LEFT JOIN
SELECT a.prijmeni, k.nazev, k.rok, k.rok > 1940 FROM autor a LEFT JOIN kniha k ON a.id_autor = k.id_autor;
-- COUNT(*) proti COUNT(sloupec) u LEFT JOIN
SELECT k.nazev, COUNT(*) AS radku, COUNT(v.id_vypujcka) AS vypujcek
FROM kniha k LEFT JOIN vypujcka v ON k.id_kniha = v.id_kniha GROUP BY k.id_kniha, k.nazev;
-- tříhodnotová logika
SELECT NULL = NULL, NULL <> 1, NULL AND 0, NULL OR 1, NOT NULL, 5 NOT IN (1, 2, NULL), 1 NOT IN (1, NULL);
SELECT AVG(cena), (149+249+199+299+189+99)/6 FROM kniha;
SELECT 10/3, 10 DIV 3, 10 % 3, 5/0, 'a' || 'b' AS nebo, CONCAT('a', NULL), LENGTH('Čapek'), CHAR_LENGTH('Čapek');
SELECT DAYOFWEEK('2026-12-22'), DATEDIFF('2026-12-24', '2026-12-22'), DATE_FORMAT('2026-12-22', '%d.%m.%Y'), LAST_DAY('2026-02-10'), TIMESTAMPDIFF(YEAR, '2008-12-23', '2026-12-22');
SELECT 'Novák' = 'Novak' COLLATE utf8mb4_czech_ci AS a, 'Čapek' = 'Capek' COLLATE utf8mb4_czech_ci AS b, 'Čapek' = 'Capek' COLLATE utf8mb4_general_ci AS c, 'Čapek' = 'Capek' COLLATE utf8mb4_unicode_ci AS d;
SELECT prijmeni FROM ctenar WHERE email <> 'adam@example.cz';
SELECT prijmeni FROM ctenar WHERE mesto IN ('Jihlava', 'Telč');
SELECT nazev FROM kniha WHERE rok BETWEEN 1936 AND 1949;
SELECT mesto, COUNT(*) FROM ctenar WHERE prijmeni LIKE 'Z%' GROUP BY mesto;
SELECT COUNT(*), SUM(cena) FROM kniha WHERE cena > 1000;
SELECT EXISTS (SELECT * FROM vypujcka WHERE id_ctenar = 4) AS ma_vypujcku;
