SELECT prijmeni FROM autor
WHERE id_autor NOT IN (SELECT id_autor FROM kniha);

SELECT prijmeni FROM autor
WHERE id_autor NOT IN (SELECT id_autor FROM kniha
                       WHERE id_autor IS NOT NULL);
