SELECT c.prijmeni, k.nazev,
       DATE_ADD(v.pujceno, INTERVAL 30 DAY) AS vratit_do
FROM vypujcka v
JOIN ctenar c ON v.id_ctenar = c.id_ctenar
JOIN kniha k ON v.id_kniha = k.id_kniha
WHERE v.vraceno IS NULL
  AND DATE_ADD(v.pujceno, INTERVAL 30 DAY) < '2026-12-01'
ORDER BY vratit_do;
