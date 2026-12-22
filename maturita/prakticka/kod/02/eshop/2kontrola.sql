SELECT z.nazev, k.pocet, z.cena * k.pocet AS cena
FROM kosik k JOIN zbozi z ON z.id_zbozi = k.id_zbozi
WHERE k.id_uzivatel = 1;

SELECT SUM(z.cena * k.pocet) AS celkem
FROM kosik k JOIN zbozi z ON z.id_zbozi = k.id_zbozi
WHERE k.id_uzivatel = 1;
