SELECT id_autor, COUNT(*) AS knih, SUM(cena) AS celkem
FROM kniha
WHERE id_autor IS NOT NULL
GROUP BY id_autor
HAVING SUM(cena) > 300;
