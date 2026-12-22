SELECT a.prijmeni, k.nazev
FROM autor a LEFT JOIN kniha k ON a.id_autor = k.id_autor
UNION
SELECT a.prijmeni, k.nazev
FROM autor a RIGHT JOIN kniha k ON a.id_autor = k.id_autor;
