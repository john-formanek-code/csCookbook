SELECT id_vypujcka, DATE_FORMAT(pujceno, '%e. %c. %Y') AS od,
       DATEDIFF(vraceno, pujceno) AS dni
FROM vypujcka
WHERE vraceno IS NOT NULL
ORDER BY dni DESC;
