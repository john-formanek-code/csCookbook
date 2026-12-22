SELECT COUNT(*) FROM vypujcka WHERE vraceno IS NULL;
SELECT COUNT(DISTINCT mesto) FROM ctenar;
SELECT id_autor, COUNT(*) FROM kniha GROUP BY id_autor;
SELECT autor.prijmeni FROM autor LEFT JOIN kniha ON autor.id_autor = kniha.id_autor;
SELECT nazev FROM kniha WHERE id_autor = NULL;
