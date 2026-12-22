SELECT SUM(k.cena) AS celkem
FROM kniha k
JOIN vypujcka v ON v.id_kniha = k.id_kniha;

SELECT SUM(cena) AS celkem FROM kniha
WHERE id_kniha IN (SELECT id_kniha FROM vypujcka);
