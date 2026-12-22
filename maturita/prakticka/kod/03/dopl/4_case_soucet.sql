SELECT ctenar.prijmeni,
       SUM(CASE WHEN vypujcka.vraceno IS NULL THEN 1 ELSE 0 END) AS drzi,
       SUM(CASE WHEN vypujcka.vraceno IS NULL THEN 0 ELSE 1 END) AS vratil
FROM vypujcka
JOIN ctenar ON vypujcka.id_ctenar = ctenar.id_ctenar
GROUP BY ctenar.id_ctenar, ctenar.prijmeni;
