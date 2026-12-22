SELECT nazev, MAX(cena) FROM kniha;
SELECT nazev, cena FROM kniha
WHERE cena = (SELECT MAX(cena) FROM kniha);
