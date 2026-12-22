SELECT ctenar.prijmeni, kniha.nazev, vypujcka.pujceno
FROM kniha INNER JOIN (ctenar INNER JOIN vypujcka
     ON ctenar.id_ctenar = vypujcka.id_ctenar)
     ON kniha.id_kniha = vypujcka.id_kniha
WHERE vypujcka.vraceno Is Null
ORDER BY ctenar.prijmeni, vypujcka.pujceno;
