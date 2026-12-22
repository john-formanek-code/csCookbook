SELECT ctenar.prijmeni, COUNT(*) AS pocet
FROM ctenar
JOIN vypujcka ON ctenar.id_ctenar = vypujcka.id_ctenar
WHERE ctenar.mesto = 'Jihlava'
GROUP BY ctenar.id_ctenar, ctenar.prijmeni
ORDER BY pocet DESC;
