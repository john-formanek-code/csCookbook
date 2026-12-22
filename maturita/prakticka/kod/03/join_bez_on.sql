SELECT COUNT(*) AS radku FROM autor, kniha;
SELECT COUNT(*) AS radku FROM autor, kniha
WHERE autor.id_autor = kniha.id_autor;
