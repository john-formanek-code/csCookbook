SELECT k.nazev, COUNT(v.id_vypujcka) AS pocet
FROM kniha k
LEFT JOIN vypujcka v ON k.id_kniha = v.id_kniha
GROUP BY k.id_kniha, k.nazev
ORDER BY pocet DESC, k.nazev;
