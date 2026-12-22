SELECT c.prijmeni, k.nazev, a.prijmeni AS autor, v.pujceno
FROM vypujcka v
JOIN ctenar c ON v.id_ctenar = c.id_ctenar
JOIN kniha k ON v.id_kniha = k.id_kniha
LEFT JOIN autor a ON k.id_autor = a.id_autor
WHERE v.vraceno IS NULL
ORDER BY v.pujceno;
