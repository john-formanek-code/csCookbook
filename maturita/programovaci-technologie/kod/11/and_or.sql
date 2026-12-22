SELECT nazev, rok, cena FROM kniha
WHERE rok < 1900 OR rok > 1940 AND cena < 190;

SELECT nazev, rok, cena FROM kniha
WHERE (rok < 1900 OR rok > 1940) AND cena < 190;
