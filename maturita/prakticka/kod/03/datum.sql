SELECT id_vypujcka, pujceno FROM vypujcka
WHERE pujceno BETWEEN '2026-10-01' AND '2026-10-31';

SELECT MONTH(pujceno) AS mesic, COUNT(*) AS pocet
FROM vypujcka
WHERE YEAR(pujceno) = 2026
GROUP BY MONTH(pujceno)
ORDER BY mesic;
