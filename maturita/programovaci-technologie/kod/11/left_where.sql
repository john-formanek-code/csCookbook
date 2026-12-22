SELECT a.prijmeni, k.nazev
FROM autor a
LEFT JOIN kniha k ON a.id_autor = k.id_autor
WHERE k.rok > 1940;

SELECT a.prijmeni, k.nazev
FROM autor a
LEFT JOIN kniha k ON a.id_autor = k.id_autor AND k.rok > 1940;
