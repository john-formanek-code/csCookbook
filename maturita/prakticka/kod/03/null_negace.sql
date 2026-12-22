SELECT nazev, id_autor FROM kniha WHERE NOT (id_autor = 1);
SELECT nazev, id_autor FROM kniha WHERE id_autor <> 1 OR id_autor IS NULL;
