INSERT INTO autor (jmeno, prijmeni) VALUES ('Karel', 'Poláček');
INSERT INTO kniha (nazev, rok, cena, id_autor)
VALUES ('Bylo nás pět', 1946, 229.00, LAST_INSERT_ID());

SELECT k.id_kniha, k.nazev, k.id_autor, a.prijmeni
FROM kniha k JOIN autor a ON k.id_autor = a.id_autor
WHERE k.nazev = 'Bylo nás pět';
