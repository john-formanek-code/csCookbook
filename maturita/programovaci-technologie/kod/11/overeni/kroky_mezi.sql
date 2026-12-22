SELECT ctenar.prijmeni, vypujcka.id_vypujcka, vypujcka.pujceno, vypujcka.pujceno >= '2026-10-01' AS zustane
FROM ctenar JOIN vypujcka ON ctenar.id_ctenar = vypujcka.id_ctenar ORDER BY vypujcka.id_vypujcka;
SELECT ctenar.prijmeni, COUNT(*), GROUP_CONCAT(id_vypujcka ORDER BY id_vypujcka) AS vypujcky
FROM ctenar JOIN vypujcka ON ctenar.id_ctenar = vypujcka.id_ctenar
WHERE vypujcka.pujceno >= '2026-10-01' GROUP BY ctenar.id_ctenar, ctenar.prijmeni;
SELECT 1 AND NULL, 0 AND NULL, 1 OR NULL, 0 OR NULL, NOT NULL;
SELECT AVG(cena), SUM(cena), COUNT(id_autor) FROM kniha;
SELECT COUNT(*), SUM(cena) FROM kniha WHERE cena > 1000;
SELECT 'Novák' = 'novák' COLLATE utf8mb4_czech_ci AS velikost, 'Novák' = 'Novak' COLLATE utf8mb4_czech_ci AS carka, 'Čapek' = 'Capek' COLLATE utf8mb4_czech_ci AS hacek, 'Čapek' = 'Capek' COLLATE utf8mb4_unicode_ci AS hacek_unicode;
SELECT COUNT(DISTINCT id_ctenar) FROM vypujcka;
SELECT jmeno, prijmeni FROM ctenar WHERE id_ctenar IN (SELECT id_ctenar FROM vypujcka);
SELECT ctenar.prijmeni FROM ctenar JOIN vypujcka ON ctenar.id_ctenar = vypujcka.id_ctenar;
SELECT prijmeni FROM autor UNION ALL SELECT prijmeni FROM ctenar;
SELECT mesto FROM ctenar ORDER BY mesto;
SELECT nazev FROM kniha WHERE cena > 100 ORDER BY 'cena' DESC;
SELECT NOW() IS NOT NULL AS bez_from;
