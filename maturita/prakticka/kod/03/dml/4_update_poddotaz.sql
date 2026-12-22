UPDATE kniha SET cena = cena + 20
WHERE id_autor = (SELECT id_autor FROM autor WHERE prijmeni = 'Orwell');
SELECT nazev, cena FROM kniha WHERE id_autor = 3;
