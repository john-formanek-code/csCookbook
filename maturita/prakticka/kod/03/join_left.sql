SELECT autor.prijmeni, kniha.nazev
FROM autor
LEFT JOIN kniha ON autor.id_autor = kniha.id_autor;
