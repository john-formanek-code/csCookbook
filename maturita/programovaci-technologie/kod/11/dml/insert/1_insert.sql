INSERT INTO kniha (nazev, rok, cena, id_autor)
VALUES ('Matka', 1938, 159.00, 1),
       ('Krakatit', 1924, 259.00, 1);

SELECT id_kniha, nazev, rok, cena, id_autor FROM kniha WHERE id_kniha > 6;
