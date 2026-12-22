SELECT COUNT(*) AS pocet_autoru
FROM (SELECT kniha_autor FROM kniha
      GROUP BY kniha_autor
      HAVING COUNT(*) = 2) AS vybrani;
