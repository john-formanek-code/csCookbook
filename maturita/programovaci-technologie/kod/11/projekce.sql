SELECT nazev, cena, cena * 1.1 AS nova_cena
FROM kniha
WHERE id_autor = 3;
