SELECT a.prijmeni, k.nazev, k.cena
FROM autor a
JOIN kniha k ON k.id_autor = a.id_autor
WHERE k.cena = (SELECT MAX(cena) FROM kniha
                WHERE id_autor = a.id_autor)
ORDER BY a.prijmeni;
