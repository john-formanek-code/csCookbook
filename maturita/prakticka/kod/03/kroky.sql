SELECT ctenar.prijmeni, COUNT(*) AS pocet
FROM ctenar
JOIN vypujcka ON ctenar.id_ctenar = vypujcka.id_ctenar
WHERE vypujcka.pujceno >= '2026-10-01'
GROUP BY ctenar.id_ctenar, ctenar.prijmeni
HAVING COUNT(*) >= 2
ORDER BY ctenar.prijmeni DESC;
