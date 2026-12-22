SELECT COUNT(*) AS knih, SUM(cena) AS celkem, MIN(cena) AS nejlevnejsi,
       MAX(cena) AS nejdrazsi, ROUND(AVG(cena), 2) AS prumer
FROM kniha;
